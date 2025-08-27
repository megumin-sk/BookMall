<template>
  <div>
    <el-text size="large" tag="b">
      <h3>收货人地址</h3>
    </el-text>
    <el-divider border-style="dashed"/>
    <el-row type="flex" justify="start">
      <el-col class="userAddress" :span="6" v-for="addr in address" :key="addr.id">
        <el-card style="max-width: 480px">
          <template #header>
            <div class="card-header">
              <input type="radio" :value="addr.id" v-model="radio">&nbsp;&nbsp;&nbsp;&nbsp;
              <span>{{ addr.reciver }} {{ addr.tel }}</span>
            </div>
          </template>
          <p class="text item">{{ addr.province }} {{ addr.city }} {{ addr.detailAddress }}</p>
        </el-card>
      </el-col>
    </el-row>
    <el-divider border-style="dashed"/>
    <el-button>新增收货地址</el-button>
    <div style="padding: 10px 0;"></div>
    <el-row>
      <el-col :span="24">
        <el-table :data="tableData" @selection-change="handleSelectionChange" ref="cartTable">
          <el-table-column type="selection" width="55">
          </el-table-column>
          <el-table-column label="照片" prop="imgSrc" width="180">
            <template #default="scope">
              <img :src="reportImg(scope.row.imgSrc)" style="width:55%" alt="">
            </template>
          </el-table-column>
          <el-table-column prop="name" label="图书名称" width="180">
          </el-table-column>
          <el-table-column prop="price" label="图书单价">
          </el-table-column>
          <el-table-column prop="buyNum" label="购买数量">
            <template #default="scope">
              <el-input-number v-model="tableData[scope.$index].buyNum" :min="1" :max="10"
                               @change="handleChange(scope.row)"/>
            </template>
          </el-table-column>
          <el-table-column  label="小计">
            <template #default="scope">
              <el-text class="mx-1" type="danger" >{{tableData[scope.$index].buyNum * tableData[scope.$index].price}}</el-text>
            </template>
          </el-table-column>
        </el-table>
      </el-col>

    </el-row>
    <div style="padding: 10px 0;"></div>
    <el-row>
      <el-col :span="5" :offset="18">
        应付金额：<span style="margin-right:20px;color:red">￥{{ price }}</span>
        <el-button type="primary" @click="addOrder">下单</el-button>
      </el-col>
    </el-row>
  </div>
</template>

<script>

import {queryById} from "../api/book.js";
import {queryAll} from "../api/address.js";
import {queryCart, update} from "../api/cart.js";
import { importImage } from "../utils/load_assets.js";
import {addOrder} from "../api/orderApi.js";
import {ElMessage} from "element-plus";

export default {
  data() {
    return {
      address:[],
      tableData:[],
      price:0,
      radio:'',
      ids:[],
      selectRows:[],
    }
  },
  watch:{

  }
  ,methods: {
    reportImg(imgSrc) {
      if (!imgSrc) return ''
      return importImage.methods.reportImg(imgSrc)
    },
    async handleSelectionChange(){
      this.selectRows = this.$refs.cartTable.getSelectionRows()
      this.price = 0
      this.ids=[]
      this.selectRows.forEach(item=>{
        this.ids.push(item.id)
        this.price += item.price * item.buyNum
      })
    },
    async handleChange(row){
      let{data:data} = await update({id:row.id,buyNum:row.buyNum})
      if (data.code === 200){
        this.$message.success("修改成功")
      }
      await this.queryAllCart()
      await this.handleSelectionChange()
    },
    async addOrder(){
      let {data:data} = await addOrder({ids:this.ids,addressId:this.radio})
      if (data.code === 200){
        this.$message.success("下单成功")
      }
      this.$router.push({ path: '/userCart/pay'});
    },
    async queryAddress(){
      let {data:data} = await queryAll()
      console.log(data)
      this.address = data.data
      this.address.forEach( item => {
        if (item.defaultAddress === 1){
          this.radio = item.id
        }
      })
    },async queryAllCart(){
        let {data:data} = await queryCart()
        console.log("购物车数据", data)
        if (data.code === 200 && data.data) {
          this.tableData = data.data
        }
    },
  },mounted() {
    this.queryAddress()
    this.queryAllCart()
  }
}
</script>
<style scoped>
.userAddress {
  width: 300px;

  .el-button--primary {
    width: 150px;
    height: 70px;
    font-size: 20px;
  }

  p {
    margin: 5px;
    font-size: 14px;
    padding: 5px 2px;
  }
}
</style>