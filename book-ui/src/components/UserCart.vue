<template>
  <div>
    <el-steps  :space="200" simple  :active="active" finish-status="success">
      <el-step title="1.查询购物车" ></el-step>
      <el-step title="2.确认订单信息"  ></el-step>
      <el-step title="3.付款"  >付款</el-step>
      <el-step title="4.评价" >评价</el-step>
    </el-steps>
    <router-view @setActive="getActive"></router-view>
  </div>
</template>

<script>
export default {
  data(){
      return{
        active: 1
      }
  },
  methods:{
    next() {
      if (this.active++ > 2) this.active = 0;
    },
    getActive(num){
        this.active = num
    }
  }
}
</script >

<style scoped>

</style>
