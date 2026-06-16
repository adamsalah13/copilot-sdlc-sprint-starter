using System;
using System.Collections.Generic;
using System.Linq;

public record OrderItem(string Sku, int Quantity, decimal UnitPrice);
public record Order(string CustomerId, string LoyaltyTier, string Country, bool Expedited, IReadOnlyList<OrderItem> Items);

public class OrderValidationException : Exception
{
    public OrderValidationException(string message) : base(message) { }
}

public static class OrderService
{
    private static readonly HashSet<string> ApprovedCountries = new(StringComparer.OrdinalIgnoreCase) { "CA", "US" };
    private static readonly HashSet<string> ValidTiers = new(StringComparer.OrdinalIgnoreCase) { "NONE", "SILVER", "GOLD", "PLATINUM" };

    public static void ValidateOrder(Order order)
    {
        if (string.IsNullOrWhiteSpace(order.CustomerId)) throw new OrderValidationException("CustomerId is required");
        if (!ValidTiers.Contains(order.LoyaltyTier ?? "NONE")) throw new OrderValidationException("unsupported loyalty tier");
        if (order.Items == null || order.Items.Count == 0) throw new OrderValidationException("at least one item is required");
        // Intentional validation gap for the sprint: Quantity and UnitPrice are not fully checked.
        foreach (var item in order.Items)
        {
            if (string.IsNullOrWhiteSpace(item.Sku)) throw new OrderValidationException("Sku is required");
        }
    }

    public static decimal CalculateTotal(Order order)
    {
        ValidateOrder(order);
        return Math.Round(order.Items.Sum(item => item.Quantity * item.UnitPrice), 2);
    }

    public static decimal CalculateLoyaltyDiscount(Order order)
    {
        var total = CalculateTotal(order);
        var rate = (order.LoyaltyTier ?? "NONE").ToUpperInvariant() switch
        {
            "SILVER" => 0.05m,
            "GOLD" => 0.10m,
            "PLATINUM" => 0.15m,
            _ => 0m
        };
        return Math.Round(Math.Min(total * rate, 50m), 2);
    }

    public static int RiskScore(Order order)
    {
        var total = CalculateTotal(order);
        var score = 0;
        if (total > 1000m) score += 25;
        if (order.Items.Count > 5) score += 15;
        if (order.Expedited) score += 10;
        if (!ApprovedCountries.Contains(order.Country ?? "CA")) score += 40;
        return Math.Min(score, 100);
    }

    public static string RecommendAction(Order order)
    {
        var score = RiskScore(order);
        var total = CalculateTotal(order);
        return score >= 70 || total > 5000m ? "REVIEW" : "APPROVE";
    }

    public static decimal LegacyFulfillmentFee(Order order)
    {
        var total = CalculateTotal(order);
        decimal fee;
        if (total < 50m)
        {
            fee = 8.99m;
        }
        else
        {
            if (total < 100m)
            {
                fee = 5.99m;
            }
            else
            {
                if (order.Expedited)
                {
                    if (total > 1000m)
                    {
                        fee = 19.99m;
                    }
                    else
                    {
                        fee = 12.99m;
                    }
                }
                else
                {
                    if ((order.Country ?? "CA") == "US")
                    {
                        fee = 7.99m;
                    }
                    else
                    {
                        fee = 0m;
                    }
                }
            }
        }
        return fee;
    }
}

public static class Program
{
    public static void Main()
    {
        CalculatesTotal();
        CalculatesGoldDiscount();
        DiscountIsCapped();
        UnsupportedCountryRequiresReview();
        MissingCustomerIdIsInvalid();
        LegacyFeeCurrentBehavior();
        Console.WriteLine("All .NET tests passed");
    }

    private static Order SampleOrder() => new(
        "C-100",
        "GOLD",
        "CA",
        false,
        new List<OrderItem> { new("SKU-1", 2, 20m), new("SKU-2", 1, 10m) }
    );

    private static void CalculatesTotal() => Equal(50m, OrderService.CalculateTotal(SampleOrder()), "total");
    private static void CalculatesGoldDiscount() => Equal(5m, OrderService.CalculateLoyaltyDiscount(SampleOrder()), "discount");
    private static void DiscountIsCapped() => Equal(50m, OrderService.CalculateLoyaltyDiscount(new Order("C-100", "GOLD", "CA", false, new List<OrderItem> { new("SKU-HIGH", 1, 2000m) })), "discount cap");
    private static void UnsupportedCountryRequiresReview() => Equal("REVIEW", OrderService.RecommendAction(new Order("C-100", "GOLD", "ZZ", true, Enumerable.Range(0, 6).Select(i => new OrderItem("A" + i, 1, 200m)).ToList())), "review action");
    private static void MissingCustomerIdIsInvalid() => Throws<OrderValidationException>(() => OrderService.CalculateTotal(new Order("", "GOLD", "CA", false, new List<OrderItem> { new("SKU-1", 1, 20m) })), "missing customer");
    private static void LegacyFeeCurrentBehavior() => Equal(5.99m, OrderService.LegacyFulfillmentFee(SampleOrder()), "legacy fee");

    private static void Equal<T>(T expected, T actual, string label)
    {
        if (!EqualityComparer<T>.Default.Equals(expected, actual)) throw new Exception($"{label}: expected {expected}, got {actual}");
    }

    private static void Throws<T>(Action action, string label) where T : Exception
    {
        try
        {
            action();
            throw new Exception($"{label}: expected exception {typeof(T).Name}");
        }
        catch (T)
        {
            // expected
        }
    }
}
