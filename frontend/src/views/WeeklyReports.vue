<template>
  <div class="space-y-6">
    <div class="flex justify-between items-center">
      <div>
        <h2 class="text-2xl font-bold text-gray-800">周报管理</h2>
        <p class="text-gray-500">总结本周进展，规划下周目标</p>
      </div>
      <el-button type="primary" size="large" @click="openDialog" class="!rounded-lg shadow-md">
        <el-icon class="mr-1"><Edit /></el-icon> 填写周报
      </el-button>
    </div>

    <div class="space-y-4">
      <el-card v-for="report in reports" :key="report.id" shadow="hover" class="!rounded-xl border-none shadow-sm relative overflow-hidden">
        <div class="absolute left-0 top-0 bottom-0 w-1 bg-blue-500"></div>
        <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
          <div class="flex items-center space-x-6">
            <div class="flex flex-col items-center justify-center p-3 bg-blue-50 text-blue-700 rounded-lg min-w-[100px]">
              <span class="text-xs uppercase font-bold opacity-70">Week of</span>
              <span class="text-lg font-black">{{ report.weekStart }}</span>
            </div>
            <div>
              <h3 class="font-bold text-gray-800">进展情况：{{ report.progress }}</h3>
              <p class="text-sm text-gray-400 mt-1">提交于 {{ new Date(report.createdAt).toLocaleString() }}</p>
            </div>
          </div>
          <div class="flex space-x-2">
            <el-button @click="viewDetail(report)">查看详情</el-button>
            <el-button type="danger" @click="handleDelete(report)">删除</el-button>
          </div>
        </div>
      </el-card>
    </div>

    <el-dialog v-model="dialogVisible" title="填写周报" width="800px">
      <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
        <div class="grid grid-cols-2 gap-4">
          <el-form-item label="周起始日" prop="weekStart">
            <el-date-picker v-model="form.weekStart" type="date" placeholder="起始日期" class="!w-full" />
          </el-form-item>
          <el-form-item label="周结束日" prop="weekEnd">
            <el-date-picker v-model="form.weekEnd" type="date" placeholder="结束日期" class="!w-full" />
          </el-form-item>
        </div>

        <div class="mb-4">
          <div class="flex justify-between items-center mb-2">
            <span class="text-sm font-bold text-gray-700">开展的功能内容 (按类别填写)</span>
            <el-button type="primary" link @click="addCategory"><el-icon><Plus /></el-icon> 添加类别</el-button>
          </div>
          <div v-for="(item, index) in featureItems" :key="index" class="flex gap-2 mb-2 p-3 bg-gray-50 rounded-lg">
            <el-input v-model="item.category" placeholder="项目/类别 (如: 科研, 软开)" style="width: 150px" />
            <el-input v-model="item.content" placeholder="具体开展的功能内容" class="flex-1" />
            <el-button type="danger" link @click="removeCategory(index)"><el-icon><Delete /></el-icon></el-button>
          </div>
        </div>

        <el-form-item label="当前进展情况" prop="progress">
          <el-input v-model="form.progress" type="textarea" :rows="3" placeholder="本周任务完成进度" />
        </el-form-item>
        
        <el-form-item label="下周计划安排">
          <el-input v-model="form.nextPlan" type="textarea" :rows="3" placeholder="目标与时间节点" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">提交周报</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Edit, Plus, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const reports = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)
const featureItems = ref([{ category: '科研阅读', content: '' }])

const form = reactive({
  id: null,
  weekStart: '',
  weekEnd: '',
  progress: '',
  nextPlan: ''
})

const rules = {
  weekStart: [{ required: true, message: '请选择周起始日', trigger: 'change' }],
  weekEnd: [{ required: true, message: '请选择周结束日', trigger: 'change' }],
  progress: [{ required: true, message: '请输入当前进展情况', trigger: 'blur' }]
}

const fetchReports = async () => {
  const res = await axios.get('/api/weekly-reports')
  reports.value = res.data.data || []
}

const openDialog = () => {
  Object.assign(form, { id: null, weekStart: new Date(), weekEnd: new Date(), progress: '', nextPlan: '' })
  featureItems.value = [{ category: '科研阅读', content: '' }]
  if (formRef.value) formRef.value.resetFields()
  dialogVisible.value = true
}

const addCategory = () => featureItems.value.push({ category: '', content: '' })
const removeCategory = (index) => featureItems.value.splice(index, 1)

const handleSave = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      const data = {
        ...form,
        featuresJson: JSON.stringify(featureItems.value)
      }
      try {
        const res = await axios.post('/api/weekly-reports', data)
        if (res.data.code === 200) {
          ElMessage.success('周报已提交')
          dialogVisible.value = false
          fetchReports()
        } else {
          ElMessage.error(res.data.message || '提交失败')
        }
      } catch (e) {
        ElMessage.error(e.response?.data?.message || '提交失败')
      }
    }
  })
}

const handleDelete = (report) => {
  ElMessageBox.confirm('确定删除该周报吗？').then(async () => {
    try {
      const res = await axios.delete(`/api/weekly-reports/${report.id}`)
      if (res.data.code === 200) {
        ElMessage.success('已删除')
        fetchReports()
      } else {
        ElMessage.error(res.data.message || '删除失败')
      }
    } catch (e) {
      ElMessage.error(e.response?.data?.message || '删除失败')
    }
  })
}

const viewDetail = (report) => {
  Object.assign(form, report)
  featureItems.value = JSON.parse(report.featuresJson || '[]')
  dialogVisible.value = true
}

onMounted(fetchReports)
</script>
