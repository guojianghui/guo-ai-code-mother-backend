<script setup lang="ts">
import BasicLayout from '@/layouts/BasicLayout.vue'
import { useLoginUserStore } from '@/stores/loginUser.ts'

// 进入页面立刻加载当前登录用户信息
const loginUserStore = useLoginUserStore();
loginUserStore.fetchLoginUser();

</script>

<template>
  <BasicLayout />
</template>

<style>
</style>
