<template>
  <p>{{number}}</p>
  <input type="text" v-model="number">
</template>

<script>
import {ref} from "vue";

const number = ref(1)
</script>



<style scoped>

</style>