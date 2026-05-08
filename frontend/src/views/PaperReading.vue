<template>
  <div class="space-y-6">
    <div class="flex justify-between items-center">
      <div>
        <h2 class="text-2xl font-bold text-gray-800">论文阅读记录</h2>
        <p class="text-gray-500">记录并管理您的科研文献阅读历程</p>
      </div>
      <el-button type="primary" size="large" @click="openDialog" class="!rounded-lg shadow-md">
        <el-icon class="mr-1"><Plus /></el-icon> 新增记录
      </el-button>
    </div>

    <!-- Stats Cards -->
    <div class="grid grid-cols-1 md:grid-cols-4 gap-4">
      <el-card shadow="never" class="!rounded-xl border-none shadow-sm card-hover">
        <div class="flex items-center">
          <div class="p-3 bg-blue-50 rounded-lg text-blue-600 mr-4">
            <el-icon size="24"><Reading /></el-icon>
          </div>
          <div>
            <div class="text-gray-400 text-sm">累计阅读</div>
            <div class="text-2xl font-bold">{{ papers.length }} 篇</div>
          </div>
        </div>
      </el-card>
      <!-- Add more stat cards as needed -->
    </div>

    <!-- Data Table -->
    <el-card shadow="never" class="!rounded-xl border-none shadow-sm">
      <el-table :data="papers" style="width: 100%" v-loading="loading">
        <el-table-column prop="readTime" label="阅读时间" width="120" />
        <el-table-column prop="title" label="论文题目" show-overflow-tooltip />
        <el-table-column prop="keywords" label="关键字" width="150" />
        <el-table-column prop="source" label="来源/期刊" width="150" />
        <el-table-column prop="author" label="作者" width="120" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="viewDetail(scope.row)">详情</el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- Add/Edit Dialog -->
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑记录' : '新增阅读记录'" width="700px" custom-class="rounded-xl overflow-hidden">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" class="mt-4">
        <div class="grid grid-cols-2 gap-x-6">
          <el-form-item label="论文题目" prop="title">
            <el-input v-model="form.title" placeholder="请输入题目" />
          </el-form-item>
          <el-form-item label="阅读时间" prop="readTime">
            <el-date-picker v-model="form.readTime" type="date" placeholder="选择日期" class="!w-full" />
          </el-form-item>
          <el-form-item label="关键字">
            <el-input v-model="form.keywords" placeholder="以逗号分隔" />
          </el-form-item>
          <el-form-item label="来源" prop="source">
            <el-input v-model="form.source" placeholder="如 CVPR, Nature" />
          </el-form-item>
          <el-form-item label="第一作者" prop="author">
            <el-input v-model="form.author" />
          </el-form-item>
          <el-form-item label="第一单位">
            <el-input v-model="form.firstUnit" />
          </el-form-item>
        </div>
        
        <el-form-item label="论文介绍">
          <el-input v-model="form.introduction" type="textarea" :rows="3" placeholder="工作内容介绍" />
        </el-form-item>
        <el-form-item label="创新/贡献">
          <el-input v-model="form.innovation" type="textarea" :rows="3" placeholder="最大创新点或贡献" />
        </el-form-item>
        <el-form-item label="思考/缺点">
          <el-input v-model="form.thoughts" type="textarea" :rows="3" placeholder="个人思考或发现的缺点" />
        </el-form-item>
        
        <el-form-item label="论文附件">
          <div class="flex flex-col w-full">
            <el-upload
              ref="uploadRef"
              class="w-full"
              action="/api/files/upload"
              :headers="uploadHeaders"
              :on-success="handleUploadSuccess"
              :on-remove="handleRemove"
              :before-upload="beforeUpload"
              :limit="1"
              :on-exceed="handleExceed"
            >
              <el-button size="small" type="primary">点击上传 PDF</el-button>
              <template #tip>
                <div class="el-upload__tip text-xs text-gray-400">PDF 文件不超过 50MB</div>
              </template>
            </el-upload>
            
            <div v-if="form.attachmentPath" class="mt-2 p-2 bg-blue-50 rounded-lg flex items-center justify-between group">
              <div class="flex items-center text-blue-700 text-sm overflow-hidden">
                <el-icon class="mr-2 flex-shrink-0"><Document /></el-icon>
                <span class="truncate">{{ form.attachmentPath }}</span>
              </div>
              <div class="flex items-center space-x-2 flex-shrink-0">
                <el-link type="primary" :underline="false" :href="'/api/files/download/' + form.attachmentPath" target="_blank" class="text-xs">
                  查看
                </el-link>
                <el-button type="danger" link @click="removeExistingFile" class="!p-0">
                  <el-icon><Delete /></el-icon>
                </el-button>
              </div>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="px-6 py-4 flex justify-end space-x-3 bg-gray-50">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSave" :loading="saving">确定保存</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, computed } from 'vue'
import { Plus, Reading, Document, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const uploadHeaders = computed(() => {
  const token = localStorage.getItem('token') || ''
  return {
    'Authorization': token.startsWith('Bearer ') ? token : `Bearer ${token}`
  }
})

const loading = ref(false)
const saving = ref(false)
const papers = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)
const uploadRef = ref(null)

const form = reactive({
  id: null,
  title: '',
  readTime: '',
  keywords: '',
  source: '',
  author: '',
  firstUnit: '',
  introduction: '',
  innovation: '',
  thoughts: '',
  attachmentPath: ''
})

const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    form.attachmentPath = response.data
    ElMessage.success('附件上传成功')
  } else {
    ElMessage.error(response.message || '附件上传失败')
  }
}

const handleRemove = (file) => {
  // 只有当文件是真正上传成功过（或不在校验失败状态）时，才清空路径
  // 如果是校验失败自动触发的 remove，不显示提示
  if (file && file.status === 'success') {
    form.attachmentPath = ''
    ElMessage.info('已移除当前上传的文件')
  }
}

const removeExistingFile = () => {
  ElMessageBox.confirm('确定要移除已上传的记录文件吗？（保存后生效）', '提示').then(() => {
    form.attachmentPath = ''
    if (uploadRef.value) {
      uploadRef.value.clearFiles()
    }
  })
}

const beforeUpload = (file) => {
  const isPdf = file.type === 'application/pdf'
  const isLt50M = file.size / 1024 / 1024 < 50

  if (!isPdf) {
    ElMessage.error('只能上传PDF文件')
    return false
  }
  if (!isLt50M) {
    ElMessage.error('文件大小不能超过50MB')
    return false
  }
  return true
}

const handleExceed = () => {
  ElMessage.warning('只能上传一个附件，请先删除旧的再上传')
}

const rules = {
  title: [{ required: true, message: '请输入论文题目', trigger: 'blur' }],
  readTime: [{ required: true, message: '请选择阅读时间', trigger: 'change' }],
  source: [{ required: true, message: '请输入来源', trigger: 'blur' }],
  author: [{ required: true, message: '请输入作者', trigger: 'blur' }]
}

const fetchPapers = async () => {
  loading.value = true
  try {
    const res = await axios.get('/api/papers')
    papers.value = res.data.data || []
  } catch (e) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const openDialog = () => {
  Object.assign(form, {
    id: null,
    title: '',
    readTime: new Date(),
    keywords: '',
    source: '',
    author: '',
    firstUnit: '',
    introduction: '',
    innovation: '',
    thoughts: '',
    attachmentPath: ''
  })
  if (formRef.value) formRef.value.resetFields()
  if (uploadRef.value) uploadRef.value.clearFiles()
  dialogVisible.value = true
}

const handleSave = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      saving.value = true
      try {
        const res = await axios.post('/api/papers', form)
        if (res.data.code === 200) {
          ElMessage.success('保存成功')
          dialogVisible.value = false
          fetchPapers()
        } else {
          ElMessage.error(res.data.message || '保存失败')
        }
      } catch (e) {
        ElMessage.error(e.response?.data?.message || '保存失败')
      } finally {
        saving.value = false
      }
    }
  })
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除这条记录吗？', '提示').then(async () => {
    try {
      await axios.delete(`/api/papers/${row.id}`)
      ElMessage.success('删除成功')
      fetchPapers()
    } catch (e) {
      ElMessage.error('删除失败')
    }
  })
}

const viewDetail = (row) => {
  Object.assign(form, row)
  if (uploadRef.value) uploadRef.value.clearFiles()
  dialogVisible.value = true
}

onMounted(fetchPapers)
</script>
