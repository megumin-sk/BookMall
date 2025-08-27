<template>
<!--  <img src="../assets/11.jpg">-->
  <el-carousel :interval="4000" type="card" height="200px">
    <el-carousel-item>
      <img src="../assets/11.jpg" alt="">
    </el-carousel-item>
    <el-carousel-item>
      <img src="../assets/22.jpg" alt="">
    </el-carousel-item>
    <el-carousel-item>
      <img src="../assets/33.jpg" alt="">
    </el-carousel-item>

  </el-carousel>
</template>
<script>
export default {
  name: "Carousel",
  data(){
    return{
    }
  }
}
</script>
<style scoped>
.el-carousel__item h3 {
  color: #475669;
  opacity: 0.75;
  line-height: 200px;
  margin: 0;
  text-align: center;
}

.el-carousel__item:nth-child(2n) {
  background-color: #99a9bf;
}

.el-carousel__item:nth-child(2n + 1) {
  background-color: #d3dce6;
}
</style>