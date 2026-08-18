import request from '@/utils/request'

// 查询签到信息列表
export function getStatics(query) {
  return request({
    url: '/api/getStatics',
    method: 'get',
    params: query
  })
}