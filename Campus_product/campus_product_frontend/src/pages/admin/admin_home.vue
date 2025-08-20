<template>
  <div class="layout">
    <!-- 左侧菜单栏 -->
    <el-menu
        class="sidebar"
        :default-active="activeMenu"
        router
        background-color="#1f2d3d"
        text-color="#fff"
        active-text-color="#409EFF"
    >
      <div class="logo">后台管理系统</div>

      <!--谁什么时间注册/登录-->
      <el-menu-item index="/admin/products">
        <el-icon><Postcard /></el-icon>
        <span>消息公告</span>
      </el-menu-item>

      <el-menu-item index="/admin/users">
        <el-icon><User /></el-icon>
        <span>用户管理</span>
      </el-menu-item>

      <el-menu-item index="/admin/products">
        <el-icon><Goods /></el-icon>
        <span>商品管理</span>
      </el-menu-item>

      <el-menu-item index="/admin/products">
        <el-icon><Comment /></el-icon>
        <span>评论管理</span>
      </el-menu-item>

      <el-menu-item index="/admin/products">
        <el-icon><Service /></el-icon>
        <span>意见反馈</span>
      </el-menu-item>

      <el-menu-item index="/admin/settings">
        <el-icon><Setting /></el-icon>
        <span>系统设置</span>
      </el-menu-item>
    </el-menu>

    <!-- 右侧内容区域 -->
    <div class="main">
      <router-view />
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useRoute } from 'vue-router';
import {
  Postcard,
  User,
  Goods,
  Comment,
  Service,
  Setting
} from '@element-plus/icons-vue';

const route = useRoute();
const activeMenu = computed(() => route.path);
</script>

<style scoped>
.layout {
  display: flex;
  min-height: 100vh;
}
.sidebar {
  width: 200px;
  min-height: 100vh;
  padding-top: 20px;
}
.logo {
  text-align: center;
  font-size: 20px;
  font-weight: bold;
  color: white;
  margin-bottom: 30px;
}
.main {
  flex: 1;
  background: #f0f2f5;
  padding: 20px;
  overflow-y: auto;
}
</style>
