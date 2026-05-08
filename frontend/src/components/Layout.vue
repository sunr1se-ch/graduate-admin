<template>
  <el-container class="h-full">
    <el-aside width="240px" class="bg-[#001529] text-white shadow-xl transition-all duration-300">
      <div class="h-16 flex items-center justify-center border-b border-gray-700">
        <el-icon class="text-2xl mr-2 text-blue-400"><School /></el-icon>
        <span class="text-lg font-bold tracking-wider">科研管理系统</span>
      </div>
      
      <el-menu
        active-text-color="#ffd04b"
        background-color="#001529"
        class="el-menu-vertical border-none"
        :default-active="route.path"
        text-color="#fff"
        router
      >
        <el-menu-item index="/">
          <el-icon><DataBoard /></el-icon>
          <span>首页看板</span>
        </el-menu-item>
        
        <el-menu-item index="/papers">
          <el-icon><Reading /></el-icon>
          <span>论文阅读</span>
        </el-menu-item>
        
        <el-menu-item index="/achievements">
          <el-icon><Medal /></el-icon>
          <span>成果登记</span>
        </el-menu-item>
        
        <el-menu-item index="/weekly-reports">
          <el-icon><Calendar /></el-icon>
          <span>周报填写</span>
        </el-menu-item>
        
        <el-menu-item index="/users" v-if="userRole === 'ADMIN'">
          <el-icon><User /></el-icon>
          <span>用户管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    
    <el-container class="flex-col">
      <el-header class="bg-white border-b flex items-center justify-between px-6 shadow-sm">
        <div class="flex items-center">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPathName }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="flex items-center space-x-4">
          <el-dropdown>
            <div class="flex items-center cursor-pointer">
              <el-avatar :size="32" class="mr-2 bg-blue-500">
                {{ userName ? userName.substring(0, 1).toUpperCase() : 'U' }}
              </el-avatar>
              <span class="font-medium text-gray-700">{{ userName }} ({{ userRole }})</span>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      
      <el-main class="bg-slate-50 p-6 overflow-y-auto">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { School, DataBoard, Reading, Medal, Calendar, User } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()

const userName = localStorage.getItem('userName') || 'User'
const userRole = localStorage.getItem('userRole') || 'STUDENT'

const currentPathName = computed(() => {
  const map = {
    '/': '首页看板',
    '/papers': '论文阅读',
    '/achievements': '成果登记',
    '/weekly-reports': '周报管理',
    '/users': '用户管理'
  }
  return map[route.path] || ''
})

const handleLogout = () => {
  localStorage.clear()
  router.push('/login')
}
</script>

<style scoped>
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.2s ease;
}
.fade-enter-from, .fade-leave-to {
  opacity: 0;
}
</style>
