import { createRouter, createWebHistory } from 'vue-router'

const routes = [
    {
        path: '/login',
        name: 'Login',
        component: () => import('../views/Login.vue'),
        meta: { public: true }
    },
    {
        path: '/',
        component: () => import('../components/Layout.vue'),
        children: [
            {
                path: '',
                name: 'Dashboard',
                component: () => import('../views/Dashboard.vue')
            },
            {
                path: 'papers',
                name: 'PaperReading',
                component: () => import('../views/PaperReading.vue')
            },
            {
                path: 'achievements',
                name: 'Achievements',
                component: () => import('../views/Achievements.vue')
            },
            {
                path: 'weekly-reports',
                name: 'WeeklyReports',
                component: () => import('../views/WeeklyReports.vue')
            },
            {
                path: 'users',
                name: 'UserManagement',
                component: () => import('../views/UserManagement.vue')
            }
        ]
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

router.beforeEach((to, from, next) => {
    const token = localStorage.getItem('token')
    if (!to.meta.public && !token) {
        next('/login')
    } else {
        next()
    }
})

export default router
