import {createRouter,createWebHistory} from "vue-router";

const routes = [
    {path:'/', redirect:'/login'},
    {path: '/login', name: 'login', component: () => import("../pages/Login.vue")},
    {path: '/index', component: () => import("../components/StoreHome.vue"),
        children: [
            {path:'', name: 'welcome',component:() => import("../pages/Welcome.vue")},
            {path: 'store', name: 'store', component: () => import("../pages/Index.vue")},
            {path: '/bookDetail/:id', name: 'bookDetail',props: true, component: () => import('../pages/BookDetail.vue')},
            {path: '/userCart', component: () => import('../components/UserCart.vue'),
                redirect: '/userCart/cartIndex',
                children: [
                    {path: 'cartIndex', component: () => import('../pages/CartIndex.vue')},
                    {path: 'pay', name: 'pay', component: () => import('../pages/Pay.vue'), props: route => ({ ids: route.query.ids, addressId: route.query.addressId })}
                ]},
            {path: '/killBook', name: 'killBook', component: () => import('../pages/KillBook.vue')},
            {path: '/killBookDetail/:bookId', name: 'killBookDetail', props: true, component: () => import('../pages/KillBookDetail.vue')},
        ]
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

router.beforeEach((to, from, next) => {
    // 定义不需要登录就可以访问的路径白名单
    const whiteList = ['/login', '/index'];

    // 检查sessionStorage中是否存在token
    const token = sessionStorage.getItem("token");

    if (token) {
        // 如果有token，直接放行
        next();
    } else {
        // 如果没有token
        if (whiteList.includes(to.path) || to.path.startsWith('/bookDetail')) {
            next();
        } else {
            // 如果要去的地方不是白名单里的，则强制跳转到登录页
            console.log("没有token，跳转到登录页");
            next({ path: '/login' });
        }
    }
});

export default router