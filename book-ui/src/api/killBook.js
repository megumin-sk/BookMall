import server from "../utils/request.js";
export function queryAll(){
    return server({
        url:'/kill/queryAll'
        ,method:'GET'
    })
}

export function queryById(bookId){
    return server({
        url:`/kill/queryById/${bookId}`,
        method:'GET'
    })
}

export function startKill(bookId){
    return server({
        url:`/kill/startKill/${bookId}`,
        method:'GET'
    })
}

export function queryByOrderNum(orderNum){
    return server({
        url:`/kill/queryByOrderNum/${orderNum}`,
        method:'GET'
    })
}