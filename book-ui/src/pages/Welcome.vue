<script lang="ts">
import {defineComponent} from 'vue'

export default defineComponent({
  name: "welcome"
})
</script>

<template>
  <div class="welcome-container">
    <div class="welcome-card">
      <div class="image-pane">
        <img src="../assets/ren1.png" alt="欢迎图片">
      </div>
      <div class="text-pane">
        <h2>
          <span class="line"><span>欢迎使用</span></span>
          <span class="line"><span>图书管理系统</span></span>
        </h2>
      </div>
    </div>
  </div>
</template>

<style scoped>
/* 容器 */
.welcome-container {
  height: 100vh;
  width: 100vw;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(to top right, #eef2f3, #f8f9fa);
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
  overflow: hidden;
}

/* 主卡片容器 */
.welcome-card {
  margin-top: 10px;
  margin-left: 10px;
  display: flex;
  width: 80%;
  max-width: 1200px;
  height: 65vh;
  max-height: 600px;
  background-color: #ffffff;
  border-radius: 20px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  opacity: 0;
  animation: popIn 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275) forwards;
}

/* 左侧图片面板 */
.image-pane {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #eee374;
  padding: 2rem;
  box-sizing: border-box;
  opacity: 0;
  animation: fadeIn 0.5s ease-out 0.4s forwards;
}

/* 图片动画 */
.welcome-card img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  opacity: 0;
  animation: punchOut 0.8s cubic-bezier(0.25, 0.46, 0.45, 0.94) 0.5s forwards;
}

/* 右侧文字面板 */
.text-pane {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 2rem;
  box-sizing: border-box;
  background: linear-gradient(to right, #eee374, #83EAF1);
  opacity: 0;
  animation: fadeIn 0.5s ease-out 0.4s forwards;
}

.text-pane h2 {
  margin: 0;
  font-size: 3.5rem;
  font-weight: 700;
  text-align: center;
  line-height: 1.3;
  color: transparent;
}

.text-pane h2 .line {
  display: block;
  opacity: 0;
  transform: translateY(40px);
  animation: slideUpFadeIn 0.6s ease-out forwards;
}

.text-pane h2 .line:nth-child(1) {
  animation-delay: 1.0s;
}
.text-pane h2 .line:nth-child(2) {
  animation-delay: 1.2s;
}

.text-pane h2 .line span {
  background: linear-gradient(45deg, #2a2a72, #009ffd);
  -webkit-background-clip: text;
  background-clip: text;
}


/* 定义动画效果 */
@keyframes popIn {
  from { transform: scale(0.3); opacity: 0; }
  to { transform: scale(1); opacity: 1; }
}

@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}

@keyframes punchOut {
  0% {
    transform: scale(0.6);
    opacity: 0;
  }
  50% {
    transform: scale(1.05);
    opacity: 1;
  }
  100% {
    transform: scale(1);
    opacity: 1;
  }
}

@keyframes slideUpFadeIn {
  from { transform: translateY(40px); opacity: 0; }
  to { transform: translateY(0); opacity: 1; }
}
</style>