<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const API = 'http://localhost:8080/api/todos'
const todos = ref([])

async function load() {
  const res = await axios.get(API)
  todos.value = res.data
}

onMounted(load)
</script>

<template>
  <div class="box">
    <h2>待办清单</h2>
    <ul>
      <li v-for="t in todos" :key="t.id">{{ t.title }}</li>
    </ul>
  </div>
</template>

<style>
.box { width: 480px; margin: 60px auto; font-family: sans-serif; }
</style>