import http from './http'

export function fetchCommentsByGuide(guideId) {
  return http.get(`/comments/by-guide/${guideId}`)
}

export function createComment(payload) {
  return http.post('/comments', payload)
}
