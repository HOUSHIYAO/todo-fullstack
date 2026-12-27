<script setup>
import { ref,onMounted } from 'vue';
import axios from 'axios';
const API='http://localhost:8080/api/todos'//把接口存常量
const todos=ref([])//响应式数组，后端数据装这里
const newTitle=ref('')
const newDate=ref('')
async function load() {
  const res=await axios.get(API)//定义一个res，向后端发送请求并接收数据
  //await是等请求回来再继续
  todos.value=res.data
} 
async function toggle(t) {
  await axios.put(API+"/"+t.id,{done:!t.done})
  await load()//刷新表
}
async function remove(id) {
  await axios.delete(API+'/'+id)
  await load()
}
async function add() {
    console.log('add 被调用了', newTitle.value, newDate.value)//增加功能
    if (!newTitle.value.trim()) {
      return;//当用户输入为空时，直接返回，trim是删掉空格，“”java为false
    }
    await axios.post(API,{//请求地址（后端接口的 URL）
      title:newTitle.value,//请求体
      dueDate:newDate.value||null
    })
    newTitle.value=''
    newDate.value=''
    await load()
  }
onMounted(load)//页面加载完执行load方法
</script>
<template>
  <div class="app">
    <h1>我的待办</h1>
    <!--标题-->
    <div class="composer">
      <!--输入区-->
      <input 
      v-model="newTitle" 
      class="title-input" 
      placeholder="要做什么" 
      @keyup.enter="add"/>
      <input type="date" v-model="newDate" class="date-input" />
      <button class="add-btn" @click="add">添加</button>
    </div>
    <ul class="list">
      <li v-for="t in todos" :key="t.id">
        <span>{{ t.title }}</span>
        <span class="date">{{ t.dueDate }}</span>
        <button class="del-btn" @click="remove(t.id)">x</button>
      </li>
    </ul>
  </div>
</template>
<style>
.app{
  max-width: 500px;
  margin: 40px auto;
  padding: 0 16px;
  font-family: 
  -apple-system, "Segoe UI", "PingFang SC", "Microsoft YaHei", sans-serif;
  color: #222;
}
/* 标题字号 */
h1 {
  font-size: 22px;
}

/* 去掉列表默认的小黑点和缩进 */
.list {
  list-style: none;
  padding: 0;
}
.composer {
  display: flex;       /* 三个控件横着排 */
  gap: 8px;            /* 控件之间留 8px 空隙 */
  margin-bottom: 20px;
}
.title-input {
  flex: 1;             /* 标题框占满剩余宽度 */
  padding: 8px 10px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
}
.date-input {
  padding: 7px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 13px;
}
.add-btn {
  padding: 0 16px;
  border: none;
  border-radius: 6px;
  background: #4a90e2;
  color: #fff;
  font-size: 14px;
  cursor: pointer;
}
.add-btn:hover { background: #3a7bc8; }
.done .title{
  text-decoration: line-through;
  color: #aaa;
}
.del-btn{
  border:none;
  background: none;
  color: #bbb;
  font-size: 18px;
  cursor: pointer;
  line-height: 1;
}
.del-btn:hover {
  color: #d33;
}
/* 每一行：左右两端对齐，下方一条浅灰分隔线 */
.list li {
  display: flex;
  justify-content: space-between;
  padding: 10px 4px;
  border-bottom: 1px solid #eee;
}

/* 日期用浅灰色、小一号字 */
.date {
  color: #999;
  font-size: 13px;
}
</style>