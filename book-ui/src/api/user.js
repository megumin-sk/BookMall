import server from "../utils/request.js";

export function login(data){
    return server({
        url: '/user/login',
        method: 'post',
        data
    })
}