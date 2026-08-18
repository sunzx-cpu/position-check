import request from '@/utils/request'

// 查询签到信息列表
export function listPcCheck(query) {
  return request({
    url: '/gps/pcCheck/list',
    method: 'get',
    params: query
  })
}

// 查询签到信息详细
export function getPcCheck(id) {
  return request({
    url: '/gps/pcCheck/' + id,
    method: 'get'
  })
}

// 新增签到信息
export function addPcCheck(data) {
  return request({
    url: '/gps/pcCheck',
    method: 'post',
    data: data
  })
}

// 修改签到信息
export function updatePcCheck(data) {
  return request({
    url: '/gps/pcCheck',
    method: 'put',
    data: data
  })
}

// 删除签到信息
export function delPcCheck(id) {
  return request({
    url: '/gps/pcCheck/' + id,
    method: 'delete'
  })
}
