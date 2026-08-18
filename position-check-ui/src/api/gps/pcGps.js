import request from '@/utils/request'

// 查询用户轨迹列表
export function listPcGps(query) {
  return request({
    url: '/gps/pcGps/list',
    method: 'get',
    params: query
  })
}

// 查询用户轨迹详细
export function getPcGps(id) {
  return request({
    url: '/gps/pcGps/' + id,
    method: 'get'
  })
}

// 新增用户轨迹
export function addPcGps(data) {
  return request({
    url: '/gps/pcGps',
    method: 'post',
    data: data
  })
}

// 修改用户轨迹
export function updatePcGps(data) {
  return request({
    url: '/gps/pcGps',
    method: 'put',
    data: data
  })
}

// 删除用户轨迹
export function delPcGps(id) {
  return request({
    url: '/gps/pcGps/' + id,
    method: 'delete'
  })
}
