<template>
  <el-container style="min-height: 100vh;min-width: 1280px;">
    <el-header class="flex a-c" style="background-color: white;" height="70px">
        <el-row class="w100 flex j-s-c">
          <el-col :span="9">
            <!-- 放菜单
            :default-active属性：默认选中哪个菜单
            mode="horizontal"：让菜单水平，默认垂直
            菜单默认不支持路由
            router：支持
             -->
            <el-menu default-active="1" mode="horizontal" router >
              <el-menu-item index="/index/store">首页</el-menu-item>

              <el-sub-menu index="2">
                <template #title>图书类型</template>
                <el-menu-item index="2-1">科幻</el-menu-item>
                <el-menu-item index="2-2">历史</el-menu-item>
                <el-menu-item index="2-3">教育</el-menu-item>
              </el-sub-menu>

              <el-menu-item index="/killBook">秒杀</el-menu-item>
              <el-menu-item index="/userCart">我的购物车</el-menu-item>
              <el-menu-item index="5">我的订单</el-menu-item>
            </el-menu>

          </el-col>

          <el-col class="flex j-s-c" :span="6">
            <!-- 放搜索框 -->
            <el-input
              placeholder="请输入内容"
              v-model="content"
              clearable>
            </el-input>
            <div class="padv5"></div>
            <el-button type="primary">搜索</el-button>
          </el-col>

          <el-col :span="9" class="flex j-end">
            <!-- 放搜登录按钮 -->
            <router-link :to="`/login`"><el-button plain>请登录</el-button></router-link>
          </el-col>

        </el-row>
    </el-header>
    <el-main style="background-color: #f8f8f8;">
        <router-view/>
    </el-main>
  </el-container>
</template>

<script>
export default {
  data() {
    return {
      content:''
    }
  },
  methods: {
  },
}
</script>

<style scoped>
  .el-menu--horizontal{
    border: none!important;
  }

  .w100{
    width: 100%;
  }
  .flex{
    display: flex;
  }

  .j-s-c{
    justify-content: space-between;
    align-items: center;
  }

  .a-c{
    align-items: center;
  }

  .padv5{
    padding: 0 5px;
  }

  .padv20{
    padding: 0 20px;
  }

  .j-end{
    justify-content: flex-end;
  }
</style>