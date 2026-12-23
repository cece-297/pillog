import { ref } from 'vue'

export const toast = ref('')
let timer

export function showToast(message) {
  toast.value = message
  clearTimeout(timer)
  timer = setTimeout(() => { toast.value = '' }, 3000)
}
