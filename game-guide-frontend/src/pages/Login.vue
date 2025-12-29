<template>
  <div class="auth-card">
    <h2>登录</h2>
    <form @submit.prevent="onSubmit">
      <div class="form-item">
        <label>用户名</label>
        <input v-model="form.username" required />
      </div>
      <div class="form-item">
        <label>密码</label>
        <input v-model="form.password" type="password" required />
      </div>
      <button type="submit">登录</button>
    </form>

    <p v-if="error" class="error">{{ error }}</p>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { login } from '../api/auth'

const router = useRouter()

const form = reactive({
  username: '',
  password: '',
})

const error = ref('')

const onSubmit = async () => {
  error.value = ''
  try {
    const res = await login(form)
    const data = res.data
    // 保存用户信息和 token（后端现在返回 fake token，后面再换 JWT）
    localStorage.setItem('token', data.token)
    localStorage.setItem('userId', data.userId)
    localStorage.setItem('username', data.username)

    router.push('/guides')
  } catch (e) {
    error.value = e.response?.data?.message || '登录失败'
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
