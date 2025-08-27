// 专门拼接图片地址 在项目中根据图片加载地址
export const importImage = {
    // import.meta.url 提供当前模块的完整URL
    // new URL('相对路径',import.meta.url) 基于当前模块的URL 解析相对路径 返回一个新的URL对象
    // .href 获取解析后的完整路径字符串
    methods:{
        reportImg(imgSrc){
            imgSrc= "../assets/"+imgSrc
            return new URL(imgSrc,import.meta.url).href
        }
    }
}