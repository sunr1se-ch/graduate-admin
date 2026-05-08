<template>
  <div class="space-y-6">
    <div class="flex justify-between items-center">
      <div>
        <h2 class="text-2xl font-bold text-gray-800">成果登记</h2>
        <p class="text-gray-500">管理您的论文、专利、软著等科研产出</p>
      </div>
      <el-button type="primary" size="large" @click="openDialog" class="!rounded-lg shadow-md">
        <el-icon class="mr-1"><Plus /></el-icon> 登记成果
      </el-button>
    </div>

    <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
      <el-card v-for="item in achievements" :key="item.id" shadow="hover" class="!rounded-xl border-none shadow-sm card-hover relative group">
        <div class="absolute top-4 right-4 opacity-0 group-hover:opacity-100 transition-opacity">
          <el-button link type="danger" @click="handleDelete(item)"><el-icon><Delete /></el-icon></el-button>
        </div>
        
        <div class="flex items-start">
          <div :class="getTypeClass(item.type)" class="p-3 rounded-lg mr-4">
            <el-icon size="24"><Collection v-if="item.type === 'PAPER'" /><Stamp v-else-if="item.type === 'PATENT'" /><Monitor v-else /></el-icon>
          </div>
          <div class="flex-1">
            <div class="flex items-center space-x-2">
              <span class="px-2 py-0.5 bg-gray-100 text-gray-600 text-xs rounded uppercase font-bold">{{ item.type }}</span>
              <span class="text-sm text-gray-400">{{ item.date }}</span>
            </div>
            <h3 class="text-lg font-bold text-gray-800 mt-2 line-clamp-2" :title="item.title">{{ item.title }}</h3>
            <p class="text-gray-500 text-sm mt-3 line-clamp-3">{{ item.description }}</p>
            <div class="mt-4 flex items-center justify-between">
              <span :class="getStatusClass(item.status)" class="text-xs px-2 py-1 rounded-full">{{ item.status }}</span>
            </div>
          </div>
        </div>
      </el-card>
    </div>

    <el-dialog v-model="dialogVisible" title="成果登记" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="成果类型" prop="type">
          <el-select v-model="form.type" placeholder="选择类型" class="w-full">
            <el-option label="学术论文" value="PAPER" />
            <el-option label="国家专利" value="PATENT" />
            <el-option label="软件著作权" value="SOFTWARE" />
          </el-select>
        </el-form-item>
        <el-form-item label="成果名称" prop="title">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="获得日期" prop="date">
          <el-date-picker v-model="form.date" type="date" class="!w-full" />
        </el-form-item>
        <el-form-item label="当前状态" prop="status">
          <el-select v-model="form.status" class="w-full">
            <el-option label="已发表/授权" value="PUBLISHED" />
            <el-option label="审核中" value="UNDER_REVIEW" />
            <el-option label="准备中" value="PREPARING" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述内容">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">提交登记</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Plus, Collection, Stamp, Monitor, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const achievements = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)
const form = reactive({
  type: 'PAPER',
  title: '',
  date: '',
  status: 'PUBLISHED',
  description: ''
})

const rules = {
  type: [{ required: true, message: '请选择成果类型', trigger: 'change' }],
  title: [{ required: true, message: '请输入成果名称', trigger: 'blur' }],
  date: [{ required: true, message: '请选择获得日期', trigger: 'change' }],
  status: [{ required: true, message: '请选择当前状态', trigger: 'change' }]
}

const fetchAchievements = async () => {
  const res = await axios.get('/api/achievements')
  achievements.value = res.data.data || []
}

const openDialog = () => {
  Object.assign(form, { type: 'PAPER', title: '', date: new Date(), status: 'PUBLISHED', description: '' })
  if (formRef.value) formRef.value.resetFields()
  dialogVisible.value = true
}

const handleSave = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const res = await axios.post('/api/achievements', form)
        if (res.data.code === 200) {
          ElMessage.success('保存成功')
          dialogVisible.value = false
          fetchAchievements()
        } else {
          ElMessage.error(res.data.message || '保存失败')
        }
      } catch (e) {
        ElMessage.error(e.response?.data?.message || '保存失败')
      }
    }
  })
}

const handleDelete = (item) => {
  ElMessageBox.confirm('确定删除该成果吗？').then(async () => {
    try {
      const res = await axios.delete(`/api/achievements/${item.id}`)
      if (res.data.code === 200) {
        ElMessage.success('删除成功')
        fetchAchievements()
      } else {
        ElMessage.error(res.data.message || '删除失败')
      }
    } catch (e) {
      ElMessage.error(e.response?.data?.message || '删除失败')
    }
  })
}

const getTypeClass = (type) => {
  const map = {
    'PAPER': 'bg-blue-50 text-blue-600',
    'PATENT': 'bg-purple-50 text-purple-600',
    'SOFTWARE': 'bg-emerald-50 text-emerald-600'
  }
  return map[type] || 'bg-gray-50 text-gray-600'
}

const getStatusClass = (status) => {
  const map = {
    'PUBLISHED': 'bg-green-100 text-green-700',
    'UNDER_REVIEW': 'bg-yellow-100 text-yellow-700',
    'PREPARING': 'bg-blue-100 text-blue-700'
  }
  return map[status] || 'bg-gray-100 text-gray-700'
}

onMounted(fetchAchievements)
</script>
