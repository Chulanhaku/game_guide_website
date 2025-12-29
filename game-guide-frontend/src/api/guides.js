import http from './http'

export function fetchGuides(params) {
  // params: { keyword?, game? }
  return http.get('/guides', { params })
}

export function fetchGuideDetail(id) {
  return http.get(`/guides/${id}`)
}

export function createGuide(payload) {
  return http.post('/guides', payload)
}

export function likeGuide(id, userId) {
  return http.post(`/guides/${id}/like`, null, {
    params: { userId },
  })
}

export function favoriteGuide(id, userId) {
  return http.post(`/guides/${id}/favorite`, null, {
    params: { userId },
  })
}
