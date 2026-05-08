<template>
  <div class="space-y-6">
    <div class="flex items-center justify-between">
      <h2 class="text-2xl font-bold text-gray-800">欢迎回来，{{ userName }}</h2>
      <div class="text-gray-400">{{ currentTime }}</div>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
      <el-card shadow="never" class="!rounded-2xl bg-gradient-to-br from-blue-500 to-indigo-600 border-none text-white relative overflow-hidden">
        <div class="absolute right-0 top-0 opacity-10 -mr-6 -mt-6">
          <el-icon size="120"><Document /></el-icon>
        </div>
        <div class="relative z-10">
          <div class="text-blue-100 font-medium">文献阅读</div>
          <div class="text-4xl font-black mt-2">12 篇</div>
          <div class="text-sm text-blue-100 mt-4 flex items-center">
            <el-icon class="mr-1"><Top /></el-icon> 本月新增 3 篇
          </div>
        </div>
      </el-card>

      <el-card shadow="never" class="!rounded-2xl bg-gradient-to-br from-purple-500 to-pink-600 border-none text-white relative overflow-hidden">
        <div class="absolute right-0 top-0 opacity-10 -mr-6 -mt-6">
          <el-icon size="120"><Trophy /></el-icon>
        </div>
        <div class="relative z-10">
          <div class="text-purple-100 font-medium">科研成果</div>
          <div class="text-4xl font-black mt-2">5 项</div>
          <div class="text-sm text-purple-100 mt-4">涵盖论文、专利与软著</div>
        </div>
      </el-card>

      <el-card shadow="never" class="!rounded-2xl bg-gradient-to-br from-emerald-500 to-teal-600 border-none text-white relative overflow-hidden">
        <div class="absolute right-0 top-0 opacity-10 -mr-6 -mt-6">
          <el-icon size="120"><Calendar /></el-icon>
        </div>
        <div class="relative z-10">
          <div class="text-emerald-100 font-medium">周报记录</div>
          <div class="text-4xl font-black mt-2">8 份</div>
          <div class="text-sm text-emerald-100 mt-4">已完成本学期第 8 周汇报</div>
        </div>
      </el-card>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
      <el-card shadow="never" class="!rounded-2xl border-none shadow-sm h-96">
        <template #header>
          <div class="flex items-center justify-between">
            <span class="font-bold">近期阅读活跃度</span>
            <el-tag size="small">近30天</el-tag>
          </div>
        </template>
        <!-- Mock chart content -->
        <div class="h-full flex flex-col items-center justify-center text-gray-400 italic">
          <div class="flex items-end space-x-2 h-40 mb-4">
            <div class="w-8 bg-blue-100 rounded-t-md h-12"></div>
            <div class="w-8 bg-blue-200 rounded-t-md h-24"></div>
            <div class="w-8 bg-blue-400 rounded-t-md h-32"></div>
            <div class="w-8 bg-blue-100 rounded-t-md h-16"></div>
            <div class="w-8 bg-blue-600 rounded-t-md h-36"></div>
            <div class="w-8 bg-blue-300 rounded-t-md h-20"></div>
          </div>
          <p>阅读频率统计图表已准备就绪</p>
        </div>
      </el-card>

      <el-card shadow="never" class="!rounded-2xl border-none shadow-sm">
        <template #header>
          <div class="flex items-center justify-between">
            <span class="font-bold">最新动态</span>
            <el-button link type="primary">全部</el-button>
          </div>
        </template>
        <el-timeline>
          <el-timeline-item timestamp="2024-03-24" type="primary">
            登记了成果：一种基于Transformer的图神经网络模型
          </el-timeline-item>
          <el-timeline-item timestamp="2024-03-22" type="info">
            提交了第8周周报
          </el-timeline-item>
          <el-timeline-item timestamp="2024-03-21" type="success">
            完成了《Deep Learning in Graph Analysis》论文阅读
          </el-timeline-item>
          <el-timeline-item timestamp="2024-03-20" type="warning">
            系统管理员分配了新任务：完善中期报告
          </el-timeline-item>
        </el-timeline>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Document, Trophy, Calendar, Top } from '@element-plus/icons-vue'

const userName = localStorage.getItem('userName') || '同学'
const currentTime = ref(new Date().toLocaleDateString())

onMounted(() => {
  // Real stats can be fetched here
})
</script>
