<template>
  <div class="app">
    <header class="navbar">
      <h1 class="logo" @click="$router.push('/guides')">游戏攻略站</h1>
      <nav>
        <router-link to="/guides">攻略列表</router-link>
        <router-link to="/publish">发布攻略</router-link>
        <router-link to="/login">登录</router-link>
        <router-link to="/register">注册</router-link>
      </nav>
    </header>

    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<style scoped>
.app {
  font-family: system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
}
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 24px;
  border-bottom: 1px solid #ddd;
}
.logo {
  cursor: pointer;
}
.navbar a {
  margin-left: 16px;
  text-decoration: none;
  color: #333;
}
.navbar a.router-link-active {
  font-weight: bold;
}
.main {
  padding: 24px;
}
</style>
