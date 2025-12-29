<template>
  <div v-if="guide">
    <h2>{{ guide.title }}</h2>
    <p class="meta">
      游戏：{{ guide.game || '未知' }} |
      点赞：{{ guide.likesCount }} |
      收藏：{{ guide.favoritesCount }} |
      浏览：{{ guide.viewsCount }}
    </p>

    <article class="content">
      {{ guide.content }}
    </article>

    <div class="actions">
      <button @click="onLike">点赞</button>
      <button @click="onFavorite">收藏</button>
    </div>

    <section class="comments">
      <h3>评论</h3>

      <div v-if="comments.length === 0">暂无评论</div>
      <ul>
        <li v-for="c in comments" :key="c.id">{{ c.content }}</li>
      </ul>

      <div class="comment-form" v-if="isLoggedIn">
        <textarea v-model="commentText" rows="3" placeholder="写下你的评论..." />
        <button @click="submitComment">发表评论</button>
      </div>
      <p v-else>请先登录后再评论。</p>
    </section>
  </div>

  <div v-else>加载中...</div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute } from 'vue-router'
import { fetchGuideDetail, likeGuide, favoriteGuide } from '../api/guides'
import { fetchCommentsByGuide, createComment } from '../api/comments'

const route = useRoute()
const guideId = route.params.id

const guide = ref(null)
const comments = ref([])
const commentText = ref('')

const userId = computed(() => localStorage.getItem('userId'))
const isLoggedIn = computed(() => !!userId.value)

const loadGuide = async () => {
  const res = await fetchGuideDetail(guideId)
  guide.value = res.data
}

const loadComments = async () => {
  const res = await fetchCommentsByGuide(guideId)
  comments.value = res.data
}

const onLike = async () => {
  if (!isLoggedIn.value) {
    alert('请先登录')
    return
  }
  const res = await likeGuide(guideId, userId.value)
  guide.value = res.data
}

const onFavorite = async () => {
  if (!isLoggedIn.value) {
    alert('请先登录')
    return
  }
  const res = await favoriteGuide(guideId, userId.value)
  guide.value = res.data
}

const submitComment = async () => {
  if (!commentText.value.trim()) return
  await createComment({
    guideId,
    authorId: userId.value,
    content: commentText.value.trim(),
  })
  commentText.value = ''
  loadComments()
}

onMounted(() => {
  loadGuide()
  loadComments()
})
</script>

<style scoped>
.meta {
  font-size: 13px;
  color: #666;
  margin-bottom: 12px;
}
.content {
  white-space: pre-wrap;
  border: 1px solid #eee;
  padding: 12px;
  margin-bottom: 16px;
}
.actions button {
  margin-right: 8px;
}
.comments {
  margin-top: 24px;
}
.comment-form {
  margin-top: 12px;
}
textarea {
  width: 100%;
  margin-bottom: 8px;
}
</style>
