import axios from "axios";
import {ElMessage} from "element-plus";

const server = axios.create({
  baseURL: "http://localhost:8080",
    timeout: 5000000,
});

server.interceptors.request.use(config=>{
  const token = sessionStorage.getItem("token")
  if (token) {
    config.headers["token"] = token
  } else {
    console.warn('未找到token，请求可能被拒绝')
  }
  return config
},error=>{
  console.log('请求拦截器错误:', error)
  return Promise.reject(error)
})

server.interceptors.response.use(resp=>{
  console.log(resp.data)
  if (resp.data.code === 1002){
    ElMessage.error("登录状态已失效，请重新登录")
    sessionStorage.removeItem("token")
    // 跳转到登录页
    window.location.href = '/login'
  }
  return resp;
})

export default server;