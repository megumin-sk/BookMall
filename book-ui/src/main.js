import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import router from "./router/index.js";
import {importImage} from "./utils/load_assets.js";

let app = createApp(App)
app.use(router)
app.mixin(importImage)
app.use(ElementPlus)
app.mount('#app')
