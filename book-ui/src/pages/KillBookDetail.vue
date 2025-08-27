<template>
  <div class="content" v-loading="fullscreenLoading" v-if="bookDetail">
    <el-row>
      <el-col :span="12" class="bookDetail">
        <!-- 放图片 -->
        <img :src="reportImg(bookDetail.imgSrc)" style="width:65%" alt="">
      </el-col>
      <el-col :span="12">
        <!-- 放书籍详细信息 -->
        <el-form label-width="100px" style="height: 100%;" class="relative" >
          <el-form-item label="书籍名称：">
            {{ bookDetail.bookName }}
          </el-form-item>
          <el-form-item label="价格：">
            <el-text class="mx-1" type="danger" size="large">￥{{ bookDetail.discountPrice }}</el-text>
          </el-form-item>
          <el-form-item label="数量：">
            {{ bookDetail.killNum }}
          </el-form-item>
          <el-form-item class="absolute rb20">
<!--            <el-button type="primary" @click="startKill" v-loading.fullscreen.lock="fullscreenLoading">立即抢购</el-button>-->
            <el-button type="primary" @click="startKill" >立即抢购</el-button>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { ElMessage } from "element-plus";
import {queryById, queryByOrderNum, startKill} from "../api/killBook.js";
import {importImage} from "../utils/load_assets.js";

export default {
  data() {
    return {
      imgSrc:'',
      buyNum: 1,
      bookId: null, // 用于存储从路由获取的ID
      bookDetail: null, // 初始化为null，防止渲染空数据
      fullscreenLoading: false,
      orderNum: '',
      timer: ''
    }
  },methods:{
    reportImg(imgSrc) {
      if (!imgSrc) return ''
      return importImage.methods.reportImg(imgSrc)
    },
    async queryDetail(id){
      let {data:data} = await queryById(id)
      console.log(data)
      this.bookDetail = data.data
    },async startKill(){
      //向后台发送请求扣除redis库存
      //开始抢购
      this.fullscreenLoading = true
      let {data:data} = await startKill(this.bookId)
      console.log(data)
      this.orderNum = data.data.killOrderNum
      if (data.code === 200){
        this.timer = setInterval(this.queryByOrderNum,2000)
        ElMessage.success("抢购成功,正在跳转支付界面")
      }else {
        ElMessage.warning(data.msg)
      }
    },async queryByOrderNum(){
      let {data:data} = await queryByOrderNum(this.orderNum)
      if (data.code === 200){
        this.fullscreenLoading = false
        clearInterval(this.timer)
        // this.$router.push("/userCart/pay")
        this.$router.push({
          path: '/userCart/pay',
          query:{
            orderNum: this.orderNum
          }
        })
      }
    }
  },mounted() {
    // 从路由参数中获取ID
    const id = this.$route.params.bookId;
    if (id) {
      this.bookId = id;
      this.queryDetail(id);
    } else {
      ElMessage.error('无法获取书籍ID，请返回重试');
    }
  }

}
</script>

<style scoped>
.content {
  width: 1200px;
  background-color: white;
  margin: 0 auto;
  padding: 20px;
}

.flex {
  display: flex;
  flex-wrap: wrap;
}

.relative {
  position: relative;
}

.absolute {
  position: absolute;
}

.right0 {
  right: 0;
}

.bottom0 {
  bottom: 0;
}

.rb20{
  right: 20px;
  bottom: 20px;
  margin: 0 !important;
}
</style>