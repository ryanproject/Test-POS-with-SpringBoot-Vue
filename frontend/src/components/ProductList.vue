<template>
  <div class="grid">
    <button
      v-for="p in products"
      :key="p.productCode"
      class="product"
      @click="$emit('add', p)"
    >
      <h4>{{ p.productName }}</h4>
      <p>RM {{ p.productPrice.toFixed(2) }}</p>
    </button>
  </div>
</template>

<script setup>
defineProps({
  products: Array
});
</script>

<style scoped>
.grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, 180px); /* fixed width per box */
  gap: 15px;  /* fixed gap between boxes */
  justify-content: start; /* align items to the left if extra space */
}

.product {
  width: 180px;       /* fixed width */
  height: 120px;      /* fixed height */
  padding: 8px;
  border-radius: 8px;
  cursor: pointer;
  border: none;
  text-align: center;
  background: #6bc2f5; /* fixed color */
  color: #ffffff;
  display: flex;
  flex-direction: column;
  justify-content: center;
  transition: transform 0.15s ease, box-shadow 0.15s ease;
  word-wrap: break-word; /* wrap long product names */
}

/* Hover effect */
.product:hover {
  transform: translateY(-3px);
  box-shadow: 0 4px 10px rgba(0,0,0,0.2);
}

.product h4 {
  margin: 0 0 4px 0;
  font-size: 16px;
  font-weight: bold;
  color: #ffffff;
  overflow-wrap: break-word;
}

.product p {
  margin: 0;
  font-size: 14px;
  color: #ffffff;
}
</style>
