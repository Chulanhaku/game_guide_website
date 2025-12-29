<template>
  <div class="auth-card">
    <h2>注册</h2>
    <form @submit.prevent="onSubmit">
      <div class="form-item">
        <label>用户名</label>
        <input v-model="form.username" required />
      </div>
      <div class="form-item">
        <label>邮箱（可选）</label>
        <input v-model="form.email" type="email" />
      </div>
      <div class="form-item">
        <label>密码</label>
        <input v-model="form.password" type="password" required />
      </div>
      <button type="submit">注册</button>
    </form>

    <p v-if="error" class="error">{{ error }}</p>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { register } from '../api/auth'

const router = useRouter()

const form = reactive({
  username: '',
  email: '',
  password: '',
})

const error = ref('')

const onSubmit = async () => {
  error.value = ''
  try {
    const res = await register(form)
    const data = res.data
    localStorage.setItem('token', data.token)
    localStorage.setItem('userId', data.userId)
    localStorage.setItem('username', data.username)

    router.push('/guides')
  } catch (e) {
    error.value = e.response?.data?.message || '注册失败'
  }
}
</script>

<style scoped>
.auth-card {
  max-width: 400px;
  margin: 0 auto;
  border: 1px solid #ddd;
  padding: 24px;
  border-radius: 8px;
}
.form-item {
  margin-bottom: 16px;
  display: flex;
  flex-direction: column;
}
button {
  padding: 8px 16px;
  cursor: pointer;
}
.error {
  color: red;
  margin-top: 12px;
}
</style>
