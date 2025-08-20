import { createRouter, createWebHistory } from 'vue-router';
import Login from '@/pages/user/login.vue';
import Register from '@/pages/user/register.vue';
import Home from "@/pages/home/home.vue";
import AdminHome from "@/pages/admin/admin_home.vue";
import Information from "@/pages/user/information.vue";
import CreateProduct from "@/pages//product/createproduct.vue";

const routes = [
    { path: '/login', component: Login },
    { path: '/register', component: Register },
    { path: '/home', component: Home,
    children:[
        {
            path:'information',
            component: Information
        },
        {
            path:'createproduct',
            component: CreateProduct
        }
    ]
    },
    { path: '/adminhome',component:AdminHome},
    // 重定向到登录页面，防止用户直接访问其他页面
    { path: '/', redirect: '/login' }
];

const router = createRouter({
    history: createWebHistory(),
    routes
});

export default router;