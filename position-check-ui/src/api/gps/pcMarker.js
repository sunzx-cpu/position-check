import request from '@/utils/request'

// 查询点位标注列表
export function listPcMarker(query) {
  return request({
    url: '/gps/pcMarker/list',
    method: 'get',
    params: query
  })
}

// 查询点位标注详细
export function getPcMarker(id) {
  return request({
    url: '/gps/pcMarker/' + id,
    method: 'get'
  })
}

// 新增点位标注
export function addPcMarker(data) {
  return request({
    url: '/gps/pcMarker',
    method: 'post',
    data: data
  })
}

// 修改点位标注
export function updatePcMarker(data) {
  return request({
    url: '/gps/pcMarker',
    method: 'put',
    data: data
  })
}

// 删除点位标注
export function delPcMarker(id) {
  return request({
    url: '/gps/pcMarker/' + id,
    method: 'delete'
  })
}
