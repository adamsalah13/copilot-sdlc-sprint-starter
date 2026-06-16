const assert = require('assert');
const {
  OrderValidationError,
  calculateTotal,
  calculateLoyaltyDiscount,
  recommendAction,
  legacyFulfillmentFee,
} = require('./orderService');

function sampleOrder(overrides = {}) {
  return {
    customerId: 'C-100',
    loyaltyTier: 'GOLD',
    country: 'CA',
    expedited: false,
    items: [
      { sku: 'SKU-1', quantity: 2, unitPrice: 20.0 },
      { sku: 'SKU-2', quantity: 1, unitPrice: 10.0 },
    ],
    ...overrides,
  };
}

function test(name, fn) {
  try {
    fn();
    console.log(`PASS ${name}`);
  } catch (error) {
    console.error(`FAIL ${name}`);
    throw error;
  }
}

test('calculates total', () => {
  assert.strictEqual(calculateTotal(sampleOrder()), 50.0);
});

test('calculates gold discount', () => {
  assert.strictEqual(calculateLoyaltyDiscount(sampleOrder()), 5.0);
});

test('discount is capped', () => {
  assert.strictEqual(calculateLoyaltyDiscount(sampleOrder({ items: [{ sku: 'SKU-HIGH', quantity: 1, unitPrice: 2000.0 }] })), 50.0);
});

test('unsupported country requires review', () => {
  const order = sampleOrder({ country: 'ZZ', expedited: true, items: Array.from({ length: 6 }, (_, i) => ({ sku: `A${i}`, quantity: 1, unitPrice: 200.0 })) });
  assert.strictEqual(recommendAction(order), 'REVIEW');
});

test('missing customer id is invalid', () => {
  assert.throws(() => calculateTotal(sampleOrder({ customerId: '' })), OrderValidationError);
});

test('legacy fee current behavior', () => {
  assert.strictEqual(legacyFulfillmentFee(sampleOrder()), 5.99);
});
