<template>
  <div class="pos">
    <div class="left">
      <CategoryTabs
        :categories="categories"
        :selected="selectedCategory"
        @select="selectCategory"
      />

      <ProductList
        v-if="selectedCategory"
        :products="products"
        @add="addToCart"
      />
      <div v-else class="select-category-msg">
        Please select a category
      </div>
    </div>

    <div class="right">
      <!-- Pass functions as event listeners -->
      <Cart 
        :cart="cart"
        @increment="incrementQty"
        @decrement="decrementQty"
        @remove="removeItem"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import CategoryTabs from "../components/CategoryTabs.vue";
import ProductList from "../components/ProductList.vue";
import Cart from "../components/Cart.vue";
import { getAllProducts, getProductsByCategory } from "../services/productService";

const products = ref([]);
const cart = ref([]);
const categories = ref([
  "Ice Cream",
  "Milk Tea",
  "Fruit Tea",
  "Coffee"
]);
const selectedCategory = ref("");

function addToCart(product) {
  const item = cart.value.find(i => i.productCode === product.productCode);
  if (item) {
    item.qty++;
  } else {
    cart.value.push({ ...product, qty: 1 });
  }
}

function incrementQty(item) {
  const cartItem = cart.value.find(i => i.productCode === item.productCode);
  if (cartItem) cartItem.qty++;
}

function decrementQty(item) {
  const cartItem = cart.value.find(i => i.productCode === item.productCode);
  if (cartItem) {
    if (cartItem.qty > 1) {
      cartItem.qty--;
    } else {
      removeItem(cartItem);
    }
  }
}

function removeItem(item) {
  cart.value = cart.value.filter(i => i.productCode !== item.productCode);
}

async function selectCategory(category) {
  selectedCategory.value = category;
  const res = await getProductsByCategory(category);
  products.value = res.data;
}

onMounted(async () => {
  const res = await getAllProducts();
  products.value = res.data;
});
</script>

<style scoped>
.pos {
  display: flex;
  height: 100vh;
}
.left {
  flex: 3;
  padding: 16px;
}
.right {
  flex: 1;
}
.select-category-msg {
  margin-top: 20px;
  font-size: 16px;
  color: #888;
}
</style>
