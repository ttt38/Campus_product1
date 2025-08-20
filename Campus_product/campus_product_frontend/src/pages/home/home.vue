<template>
  <div class="layout">
    <!-- 左侧菜单栏 -->
    <el-menu
        class="sidebar"
        :default-active="activeMenu"
        router
        background-color="#2d3a4b"
        text-color="#fff"
        active-text-color="#409EFF"
    >
      <div class="logo">校园二手交易平台</div>

      <el-menu-item index="/home/information">
        <el-icon><ShoppingCart /></el-icon>
        <span>商品</span>
      </el-menu-item>

      <el-menu-item index="/home/createproduct">
        <el-icon><Plus /></el-icon>
        <span>发布商品</span>
      </el-menu-item>

      <el-menu-item index="/product/my">
        <el-icon><Goods /></el-icon>
        <span>我的商品</span>
      </el-menu-item>

      <el-menu-item index="/orders/my">
        <el-icon><List /></el-icon>
        <span>我的订单</span>
      </el-menu-item>

      <el-menu-item index="/favorite">
        <el-icon><Star /></el-icon>
        <span>我的收藏</span>
      </el-menu-item>

      <el-menu-item index="/comment">
        <el-icon><ChatDotRound /></el-icon>
        <span>我的评论</span>
      </el-menu-item>

      <el-menu-item index="/message">
        <el-icon><Message /></el-icon>
        <span>我的消息</span>
      </el-menu-item>

      <el-menu-item index="/home/information">
        <el-icon><User /></el-icon>
        <span>个人信息</span>
      </el-menu-item>

      <el-menu-item index="/security">
        <el-icon><Setting /></el-icon>
        <span>安全中心</span>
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
  ShoppingCart,
  Plus,
  Goods,
  List,
  Star,
  ChatDotRound,
  Message,
  User,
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
  background: #f5f5f5;
  padding: 20px;
  overflow-y: auto;
}
</style>
