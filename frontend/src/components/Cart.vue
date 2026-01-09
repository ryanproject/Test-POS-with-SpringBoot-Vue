<template>
  <div class="cart">
    <h3>Cart</h3>

    <div v-if="cart.length === 0" class="empty-cart">
      Cart is empty
    </div>

    <div v-else>
      <div v-for="item in cart" :key="item.productCode" class="item">
        <!-- Product name -->
        <span class="name">{{ item.productName }}</span>

        <!-- Quantity controls -->
        <div class="item-controls">
          <button @click="decrement(item)" :disabled="item.qty <= 1">−</button>
          <span class="qty">{{ item.qty }}</span>
          <button @click="increment(item)">+</button>
          <button class="remove" @click="remove(item)">✕</button>
        </div>

        <!-- Price -->
        <span class="price">RM {{ (item.productPrice * item.qty).toFixed(2) }}</span>
      </div>

      <hr />

      <!-- Summary -->
      <!-- <p class="summary-item">Subtotal: RM {{ subtotal.toFixed(2) }}</p>
      <p class="summary-item">Tax (10%): RM {{ tax.toFixed(2) }}</p>
      <p class="summary-item total">Total: RM {{ total.toFixed(2) }}</p>

      <button class="pay">PAY</button> -->

      <div class="summary">
        <div class="summary-item">
          <span class="label">Subtotal:</span>
          <span class="amount">RM {{ subtotal.toFixed(2) }}</span>
        </div>
        <div class="summary-item">
          <span class="label">Tax (10%):</span>
          <span class="amount">RM {{ tax.toFixed(2) }}</span>
        </div>
        <div class="summary-item total">
          <span class="label">Total:</span>
          <span class="amount">RM {{ total.toFixed(2) }}</span>
        </div>

        <button class="pay">PAY</button>
      </div>

    </div>
  </div>
</template>

<script setup>
import { computed } from "vue";

const props = defineProps({
  cart: {
    type: Array,
    required: true
  }
});

const subtotal = computed(() =>
  props.cart.reduce((sum, i) => sum + i.productPrice * i.qty, 0)
);

const tax = computed(() => subtotal.value * 0.1);
const total = computed(() => subtotal.value + tax.value);

function increment(item) {
  item.qty++;
}

function decrement(item) {
  if (item.qty > 1) item.qty--;
  else remove(item);
}

function remove(item) {
  const index = props.cart.indexOf(item);
  if (index > -1) props.cart.splice(index, 1);
}
</script>

<style scoped>
.cart {
  background: #222;
  color: white;
  padding: 16px;
  min-height: 100%;
  display: flex;
  flex-direction: column;
  font-family: Arial, sans-serif;
}

.empty-cart {
  color: #aaa;
  margin-top: 20px;
}

/* Fixed height, horizontal row */
.item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 50px;            /* fixed row height */
  line-height: 50px;
  gap: 10px;
  flex-wrap: nowrap;
  margin-bottom: 8px;
}

/* Product name – left aligned */
.name {
  flex: 2;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  text-align: left;
}

/* Quantity controls */
.item-controls {
  display: flex;
  align-items: center;
  gap: 5px;
  flex: 1;
  justify-content: center;
}

.item-controls .qty {
  min-width: 30px;
  text-align: center;
}

/* Buttons */
button {
  padding: 4px 8px;
  cursor: pointer;
}

/* Remove button */
button.remove {
  background: red;
  color: white;
  font-weight: bold;
  border: none;
}

/* Price – left aligned */
.price {
  flex: 0 0 80px;
  text-align: left;
}

/* Summary section – flexible width for amounts */
.summary {
  margin-top: 10px;
  display: flex;
  flex-direction: column;
  gap: 4px;
  font-family: Arial, sans-serif;
}

/* Each line: label left, amount right */
.summary-item {
  display: flex;
  justify-content: flex-end;
  gap: 12px; /* space between label and amount */
}

/* Label: fixed width, right aligned */
.summary-item .label {
  display: inline-block;
  width: 120px; /* adjust if you have very long labels */
  text-align: right;
  white-space: nowrap;
}

/* Amount: min-width + monospace font */
.summary-item .amount {
  display: inline-block;
  min-width: 100px; /* minimum width */
  text-align: right;
}

/* Total line bold */
.summary-item.total .label,
.summary-item.total .amount {
  font-weight: bold;
  font-size: 16px;
}

/* PAY button */
.pay {
  margin-top: 10px;
  padding: 12px 20px;
  font-size: 16px;
  background: green;
  color: white;
  border: none;
  cursor: pointer;
  border-radius: 6px;
  align-self: flex-end;
}

</style>
