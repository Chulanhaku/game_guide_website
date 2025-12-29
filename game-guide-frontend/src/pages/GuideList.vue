<template>
  <div>
    <h2>攻略列表</h2>

    <div class="toolbar">
      <input v-model="keyword" placeholder="搜索标题关键字" @keyup.enter="loadGuides" />
      <button @click="loadGuides">搜索</button>
    </div>

    <div v-if="guides.length === 0">暂无攻略</div>

    <ul class="guide-list">
      <li v-for="g in guides" :key="g.id" @click="goDetail(g.id)">
        <h3>{{ g.title }}</h3>
        <p class="meta">
          游戏：{{ g.game || '未知' }} |
          点赞：{{ g.likesCount }} |
          收藏：{{ g.favoritesCount }} |
          浏览：{{ g.viewsCount }}
        </p>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { fetchGuides } from '../api/guides'

const router = useRouter()
const keyword = ref('')
const guides = ref([])

const loadGuides = async () => {
  const res = await fetchGuides(keyword.value ? { keyword: keyword.value } : {})
  guides.value = res.data
}

const goDetail = (id) => {
  router.push(`/guides/${id}`)
}

onMounted(() => {
  loadGuides()
})
</script>

<style scoped>
.toolbar {
  margin-bottom: 16px;
}
.guide-list {
  list-style: none;
  padding: 0;
}
.guide-list li {
  border: 1px solid #ddd;
  padding: 12px;
  margin-bottom: 12px;
  cursor: pointer;
}
.guide-list li:hover {
  background-color: #f9f9f9;
}
.meta {
  font-size: 12px;
  color: #666;
}
</style>
