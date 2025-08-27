<template>
  <div class="content">
    <carousel></carousel>
    <el-row>
      <el-col :span="12">
        <!-- 放图片 -->
        <img :src="reportImg(book.imgSrc)" alt="" style="width: 65%;">
      </el-col>
      <el-col :span="12">
        <el-form label-width="80px">
          <el-form-item label="书籍名称">
            <span>{{ book.name }}</span>
          </el-form-item>
          <el-form-item label="作者">
            <span>{{ book.author }}</span>
          </el-form-item>
          <el-form-item label="价格">
            <span>{{ book.price }}</span>
          </el-form-item>
          <el-form-item label="库存">
            <span>{{ book.storeCount }}</span>
          </el-form-item>
          <el-form-item label="购买量">
            <el-input-number v-model="buyNum"
                             controls-position="right"
                             :min="1" :max="10"
            ></el-input-number>
          </el-form-item>
          <el-button>立即购买</el-button>
          <el-button type="primary" @click="addCart">添加购物车</el-button>
        </el-form>
      </el-col>
    </el-row>
  </div>

</template>

<script>
import Carousel from "../components/Carousel.vue";
import {importImage} from "../utils/load_assets.js";
import {queryById} from "../api/book.js";
import {addCart} from "../api/cart.js";

export default {
  name: 'BookDetail'
  , components: {Carousel}
  ,props: ['id']
  , data() {
    return {
      book: {
        "id": 20,
        "name": "博弈论经济",
        "provider": "人民出版社",
        "author": "尼古拉斯",
        "price": 60,
        "imgSrc": "11.webp",
        "storeCount": 53,
        "buyCount": 243,
        "readCount": 2,
      }
      , buyNum: 1
    }
  }

  , methods: {
    reportImg(imgSrc) {
      if (!imgSrc) return ''
      return importImage.methods.reportImg(imgSrc)
    },
    async queryDetail() {
      let {data:data} = await queryById(this.id)
      this.book = data.data
    },
    async addCart() {
      let {data:data} = await addCart({bookId:this.book.id,buyNum:this.buyNum})
      console.log(data);
      if (data.code === 200) {
        this.$message.success(data.msg)
      } else {
        this.$message.error(data.msg)
      }
    }
  },mounted() {
    this.queryDetail()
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
</style>