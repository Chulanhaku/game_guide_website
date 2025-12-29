<template>
  <div>
    <h2>发布攻略</h2>

    <div v-if="!isLoggedIn">请先登录再发布攻略。</div>

    <form v-else @submit.prevent="onSubmit" class="form">
      <div class="form-item">
        <label>标题</label>
        <input v-model="form.title" required />
      </div>
      <div class="form-item">
        <label>游戏名称</label>
        <input v-model="form.game" />
      </div>
      <div class="form-item">
        <label>标签（逗号分隔）</label>
        <input v-model="tagsInput" placeholder="例如：深渊, 队伍搭配" />
      </div>
      <div class="form-item">
        <label>内容</label>
        <textarea v-model="form.content" rows="10" required />
      </div>
      <button type="submit">发布</button>
    </form>

    <p v-if="message">{{ message }}</p>
  </div>
</template>

<script setup>
import { reactive, ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { createGuide } from '../api/guides'

const router = useRouter()

const form = reactive({
  title: '',
  game: '',
  tags: [],
  content: '',
})

const tagsInput = ref('')
const message = ref('')

const userId = computed(() => localStorage.getItem('userId'))
const isLoggedIn = computed(() => !!userId.value)

const onSubmit = async () => {
  form.tags = tagsInput.value
    .split(',')
    .map((t) => t.trim())
    .filter(Boolean)

  try {
    const res = await createGuide({
      title: form.title,
      game: form.game,
      tags: form.tags,
      content: form.content,
      authorId: userId.value,
    })
    message.value = '发布成功！'
    // 跳转到该攻略详情页
    router.push(`/guides/${res.data.id}`)
  } catch (e) {
    message.value = e.response?.data?.message || '发布失败'
  }
}
</script>

<style scoped>
.form {
  max-width: 600px;
}
.form-item {
  margin-bottom: 16px;
  display: flex;
  flex-direction: column;
}
textarea {
  width: 100%;
}
button {
  padding: 8px 16px;
}
</style>
