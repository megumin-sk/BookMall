<template>
  <div class="content">
    <carousel></carousel>
    <el-text size="large" tag="b">
      <h3>限时秒杀</h3>
    </el-text>
    <el-divider border-style="dashed"/>
    <el-row>
      <el-col :span="6" v-for="book in bookList" :key="book.bookId">
        <!-- 放商品列表 -->
        <el-card>
          <div>
            <img :src="reportImg(book.imgSrc)" @click="queryKill(book.bookId)" alt="">
          </div>
          <div>
            <el-text class="mx-1" tag="b" size="large">{{ book.name }}</el-text><br/>
            <el-text class="mx-1" tag="b" size="large"> 现价：
              <el-text class="mx-1" tag="danger" size="large">￥{{ book.discountPrice }}</el-text>
            </el-text><br/>
            <el-text class="mx-1" tag="b" size="large" style="text-decoration: line-through"> 原价：
              <el-text class="mx-1" tag="del" size="large" >￥{{ book.oldPrice }}</el-text>
            </el-text><br/>
            <el-text class="mx-1" tag="info" size="small">{{ book.provider }}</el-text>
          </div>
        </el-card>
      </el-col>
    </el-row>


  </div>
</template>

<script>
import Carousel from "../components/Carousel.vue";
import {queryAll} from "../api/killBook.js";
import {importImage} from "../utils/load_assets.js";

export default {
  components: { Carousel },
  data() {
    return {
      bookList: [
      ],
    }
  },
  methods: {
    reportImg(imgSrc) {
      if (!imgSrc) return ''
      return importImage.methods.reportImg(imgSrc)
    },
    async queryAllBook(){
      let {data:data} = await queryAll()
      this.bookList = data.data
    },async queryKill(bookId){
      this.$router.push(`/killBookDetail/${bookId}`)
    }
  },
  created() {
  },mounted() {
    this.queryAllBook()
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

img {
  height: 200px;
  width: 200px;
  margin: 0 auto;
}

.el-col {
  text-align: center;
  margin: 5px 10px;
}

el-card {
  width: 80%;
}

.old {
  text-decoration: line-through;
}
</style>