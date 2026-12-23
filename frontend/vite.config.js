import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

const BACKEND = 'http://localhost:8080'

export default defineConfig({
  plugins: [vue()],
  server: {
    // 구글 콘솔에 등록한 주소와 같아야 해서 포트를 고정함 (사용 중이면 다른 포트로 안 넘어가고 에러)
    port: 5173,
    strictPort: true,
    // 백엔드 요청은 vite가 8080으로 대신 보냄 -> 브라우저 입장에선 같은 주소라 CORS 설정이 필요 없음
    // 화면 주소(router.js)는 이 경로들과 겹치면 안 됨. 그래서 상담 화면은 /chat이 아니라 /consult
    proxy: {
      '/api': BACKEND,
      '/auth': BACKEND,
      '/members': BACKEND,
      '/chat': BACKEND,
    },
  },
})
