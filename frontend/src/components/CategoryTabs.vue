<template>
  <div class="categories">
    <button
      v-for="c in categories"
      :key="c"
      :class="{ active: c === selected }"
      @click="$emit('select', c)"
    >
      {{ c }}
    </button>
  </div>
</template>

<script setup>
defineProps({
  categories: Array,
  selected: String
});
</script>

<style scoped>
.categories {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}
button {
  padding: 10px 16px;
  border: none;
  cursor: pointer;
}
.active {
  background: #2c7be5;
  color: white;
}
</style>
