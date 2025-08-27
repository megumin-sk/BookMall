import server from "../utils/request.js";

export function addCart(cartData) {
    return server({
        url:'/cart/addCart',
        method:'POST',
        data: cartData
    })
}

export function queryCart(){
    return server({
        url:'/cart',
        method:'GET'
    })
}

export function update(cartData){
    return server({
        url:'/cart/update',
        method:'PUT',
        data: cartData
    })
}