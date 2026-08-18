import request from '@/utils/request'

// 查询人脸库列表
export function listPcFace(query) {
  return request({
    url: '/gps/pcFace/list',
    method: 'get',
    params: query
  })
}

// 查询人脸库详细
export function getPcFace(id) {
  return request({
    url: '/gps/pcFace/' + id,
    method: 'get'
  })
}

// 新增人脸库
export function addPcFace(data) {
  return request({
    url: '/gps/pcFace',
    method: 'post',
    data: data
  })
}

// 修改人脸库
export function updatePcFace(data) {
  return request({
    url: '/gps/pcFace',
    method: 'put',
    data: data
  })
}

// 删除人脸库
export function delPcFace(id) {
  return request({
    url: '/gps/pcFace/' + id,
    method: 'delete'
  })
}
