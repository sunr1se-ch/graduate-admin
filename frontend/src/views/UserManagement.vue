<template>
  <div class="space-y-6">
    <div class="flex justify-between items-center">
      <div>
        <h2 class="text-2xl font-bold text-gray-800">用户管理</h2>
        <p class="text-gray-500">管理系统的所有用户：管理员、导师与学生</p>
      </div>
      <el-button type="primary" size="large" @click="openDialog" class="!rounded-lg shadow-md">
        <el-icon class="mr-1"><Plus /></el-icon> 新增用户
      </el-button>
    </div>

    <el-card shadow="never" class="!rounded-xl border-none shadow-sm">
      <el-table :data="users" style="width: 100%">
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="realName" label="真实姓名" />
        <el-table-column prop="role" label="角色">
          <template #default="scope">
            <el-tag :type="getRoleType(scope.row.role)">{{ scope.row.role }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="录入时间" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="scope">
            <el-button link type="primary" @click="editUser(scope.row)">编辑</el-button>
            <el-button link type="danger" @click="handleDelete(scope.row)" :disabled="scope.row.username === 'admin'">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑用户' : '新增用户'" width="450px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" :disabled="!!form.id" />
        </el-form-item>
        <el-form-item label="姓名" prop="realName">
          <el-input v-model="form.realName" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" show-password :placeholder="form.id ? '不修改请留空' : '请输入密码'" />
        </el-form-item>
        <el-form-item label="用户角色" prop="role">
          <el-select v-model="form.role" class="w-full">
            <el-option label="管理员" value="ADMIN" />
            <el-option label="导师" value="SUPERVISOR" />
            <el-option label="学生" value="STUDENT" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'

const users = ref([])
const dialogVisible = ref(false)
const formRef = ref(null)
const form = reactive({
  id: null,
  username: '',
  realName: '',
  password: '',
  role: 'STUDENT'
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
  password: [
    { 
      required: true, 
      validator: (rule, value, callback) => {
        if (!form.id && !value) {
          callback(new Error('请输入密码'))
        } else {
          callback()
        }
      }, 
      trigger: 'blur' 
    }
  ],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
}

const fetchUsers = async () => {
  const res = await axios.get('/api/users')
  users.value = res.data.data || []
}

const openDialog = () => {
  Object.assign(form, { id: null, username: '', realName: '', password: '', role: 'STUDENT' })
  if (formRef.value) formRef.value.resetFields()
  dialogVisible.value = true
}

const editUser = (user) => {
  Object.assign(form, user)
  form.password = '' // Don't show password
  if (formRef.value) formRef.value.clearValidate()
  dialogVisible.value = true
}

const handleSave = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      const data = { ...form }
      if (!data.password && data.id) delete data.password
      try {
        const res = await axios.post('/api/users', data)
        if (res.data.code === 200) {
          ElMessage.success('用户保存成功')
          dialogVisible.value = false
          fetchUsers()
        } else {
          ElMessage.error(res.data.message || '保存失败')
        }
      } catch (e) {
        ElMessage.error(e.response?.data?.message || '保存失败')
      }
    }
  })
}

const handleDelete = (user) => {
  ElMessageBox.confirm(`确定要删除用户 ${user.realName} 吗？`).then(async () => {
    await axios.delete(`/api/users/${user.id}`)
    ElMessage.success('用户已删除')
    fetchUsers()
  })
}

const getRoleType = (role) => {
  const map = {
    'ADMIN': 'danger',
    'SUPERVISOR': 'warning',
    'STUDENT': 'success'
  }
  return map[role] || 'info'
}

onMounted(fetchUsers)
</script>
