import server from "../utils/request.js";

export function addOrder(data) {
    return server({
        url: '/order',
        method: 'POST',
        data: data
    })
}