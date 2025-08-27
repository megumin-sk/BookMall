import server from "../utils/request.js";

export function queryAll() {
    return server({
        url: '/book/queryAll',
        method: 'GET',
    })
}

export function queryById(id) {
    return server({
        url: `/book/queryById/${id}`,
        method: 'GET'
    })
}

