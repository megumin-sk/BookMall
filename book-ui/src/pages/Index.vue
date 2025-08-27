<template>
  <div class="content">
    <el-row>
      <el-col :span="24">
        <carousel></carousel>
        <ul class="infinite-list flex">
          <li v-for="book in bookList" :key="book.id" class="infinite-list-item">
            <div class="bookList" @click="queryDetail(book.id)">
              <img :src="reportImg(book.imgSrc)"  alt="">
              <div class="book_item_detail">
                <el-text class="mx-1" tag="b" size="large" >{{ book.name }}</el-text>
                <el-text class="mx-1" type="danger" size="large">￥{{ book.price }}</el-text>
                <el-text class="mx-1" type="info" size="small">{{ book.provider }}</el-text>
              </div>
            </div>
          </li>
        </ul>
      </el-col>
    </el-row>
  </div>
  <RouterView/>
</template>
<script>
import Carousel from "../components/Carousel.vue";
import {queryAll} from "../api/book.js"
import {importImage} from "../utils/load_assets.js";

export default {
  name: "Index",
  components: {Carousel}
  , data() {
    return {
      bookList: [
        {
          "id": 20,
          "name": "博弈论经济",
          "typeId": null,
          "provider": "人民出版社",
          "author": null,
          "price": 60,
          "detail": null,
          "imgSrc": "11.webp",
          "collectionCount": null,
          "storeCount": null,
          "buyCount": null,
          "readCount": null,
          "createTime": null,
          "status": null,
          "buyNum": null
        },

      ]
    }
  }
  , methods: {
    reportImg(imgSrc) {
      if (!imgSrc) return ''
      return importImage.methods.reportImg(imgSrc)
    },
    queryDetail(id) {
      this.$router.push(`/bookDetail/${id}`)
    }
    ,async queryBookList(){
      let {data:data} = await queryAll()
      console.log("从API获取到的原始数据:", data);
      this.bookList = data.data
      console.log(this.bookList)
    }
  }
  , mounted() {
    this.queryBookList()
  }
}
</script>
<style scoped>
.infinite-list {
  height: 100%;
  padding: 0;
  margin: 0;
  list-style: none;
}
.infinite-list .infinite-list-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 25%;
  /* background: var(--el-color-primary-light-9); */
  padding: 10px;
  box-sizing: border-box;
  color: var(--el-color-primary);
}
.bookList {
  /* height: 90%; */
  /* display: flex; */
  box-shadow: 0 5px 12px rgba(0, 0, 0, 0.1);
  padding: 20px 40px;
}
.bookList > img {
  /* margin: 20px; */
  height: 200px;
  width: 200px;
  margin: 0 auto;
}

.bookList > .book_item_detail {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-top: 10px;
  /* justify-content: space-between; */
}
.bookList > .book_item_detail > .el-text{
  margin: 3px 0px;
}

.infinite-list .infinite-list-item + .list-item {
  margin-top: 10px;
}

.demo-pagination-block + .demo-pagination-block {
  margin-top: 10px;
}

.demo-pagination-block .demonstration {
  margin-bottom: 16px;
  padding-top: 20px;
}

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

.demo-pagination-block {
  justify-content: flex-end;
}

.infinite-list-item {
  width: 25%;
}
</style>