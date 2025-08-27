import server from "../utils/request.js";

export function queryAll() {
    return server({
        url: '/cart/queryAddById',
        method: 'GET'
    })
}