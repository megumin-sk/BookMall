<template>
  <input type="text" v-model="number">
  <p>{{number}}</p>
  <input type="text" v-model="number2">
  <p>{{number2}}</p>
  {{orderNum}}
</template>

<script setup>
import { ref ,onMounted} from "vue";
import { useRoute } from "vue-router";
const route = useRoute();
const orderNum = ref('');
const number = ref(1);
const number2 = ref(1);
function fun(){
  orderNum.value = route.query.orderNum;
}
onMounted(() => {
   fun()
   });

</script>

<style scoped>

</style>