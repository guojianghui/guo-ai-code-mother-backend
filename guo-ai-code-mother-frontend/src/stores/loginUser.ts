import { ref, computed } from 'vue'
import { defineStore } from 'pinia'
import { getLoginUser } from '@/api/userController.ts'

/**
 * 登录用户信息全局管理
 */
export const useLoginUserStore = defineStore('loginUser', () => {
  // 当前登录用户
  const loginUser = ref<API.LoginUserVO>({
    userName: '未登录',
  })

  // 远程调用后端接口获取当前登录用户
  async function fetchLoginUser() {
    const res = await getLoginUser()
    if (res.data.code === 0 && res.data.data) {
      loginUser.value = res.data.data
    }
  }

  // 更新登录用户信息
  function setLoginUser(newLoginUser: any) {
    loginUser.value = newLoginUser
  }

  return { loginUser, fetchLoginUser, setLoginUser }
})
