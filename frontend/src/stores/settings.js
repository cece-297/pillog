import { reactive, watch } from 'vue'

const KEY = 'pillog.settings'

export const settings = reactive({ animation: true, ...JSON.parse(localStorage.getItem(KEY)) })

watch(settings, () => localStorage.setItem(KEY, JSON.stringify(settings)))
