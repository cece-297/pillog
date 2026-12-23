<script setup>
defineProps({
  label: { type: String, required: true },
  disabled: { type: Boolean, default: false },
})
const on = defineModel({ type: Boolean, required: true })
</script>

<template>
  <button type="button" role="switch" :aria-checked="on" :aria-label="label" :disabled="disabled" @click="on = !on"><span></span></button>
</template>

<style scoped>
button { position: relative; flex: none; width: 58px; height: 30px; border-radius: 999px; background: #d1d6db; transition: background 0.15s; }
span { position: absolute; top: 4px; left: 4px; width: 22px; height: 22px; border-radius: 50%; background: #fff; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.2); transition: left 0.15s; }
[aria-checked='true'] { background: var(--green-500); }
[aria-checked='true'] span { left: 32px; }
</style>
