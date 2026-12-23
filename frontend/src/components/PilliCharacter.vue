<!-- 캐릭터 필리. phase: sleep(자는 중) / wake(깨는 중) / awake(깨어 있음), look: awake일 때 고개 방향 -->
<script setup>
import { settings } from '../stores/settings'

defineProps({
  phase: { type: String, default: 'awake' },
  look: { type: String, default: 'down' }, // down | up
})
</script>

<template>
<svg class="pilli" :class="[phase, look, { still: !settings.animation }]" viewBox="170 230 458 680" aria-hidden="true">
<defs>
<clipPath id="pill"><rect x="240" y="260" width="318" height="557" rx="159" ry="159" /></clipPath>
<clipPath id="headClip"><rect x="240" y="260" width="318" height="277" /></clipPath>
<linearGradient id="headH" gradientUnits="userSpaceOnUse" x1="240" y1="0" x2="557" y2="0"><stop offset="0.006" stop-color="#60E2A4" /><stop offset="0.032" stop-color="#62E4A7" /><stop offset="0.057" stop-color="#66E6AC" /><stop offset="0.082" stop-color="#6DEAB3" /><stop offset="0.107" stop-color="#75EFBA" /><stop offset="0.132" stop-color="#7EF5C3" /><stop offset="0.158" stop-color="#98F8CF" /><stop offset="0.183" stop-color="#92F8CD" /><stop offset="0.208" stop-color="#8AF7C9" /><stop offset="0.233" stop-color="#85F7C6" /><stop offset="0.259" stop-color="#7EF7C3" /><stop offset="0.284" stop-color="#7BF6C0" /><stop offset="0.309" stop-color="#78F5BE" /><stop offset="0.334" stop-color="#76F4BB" /><stop offset="0.360" stop-color="#74F3B9" /><stop offset="0.385" stop-color="#71F2B6" /><stop offset="0.410" stop-color="#6FF0B3" /><stop offset="0.435" stop-color="#70F1B3" /><stop offset="0.461" stop-color="#71F1B5" /><stop offset="0.486" stop-color="#71F1B6" /><stop offset="0.511" stop-color="#70F0B5" /><stop offset="0.536" stop-color="#6FEEB4" /><stop offset="0.562" stop-color="#6CEBB1" /><stop offset="0.587" stop-color="#68E7AE" /><stop offset="0.612" stop-color="#63E3A9" /><stop offset="0.637" stop-color="#5DDDA2" /><stop offset="0.662" stop-color="#55D69B" /><stop offset="0.688" stop-color="#4DCE91" /><stop offset="0.713" stop-color="#48C98B" /><stop offset="0.738" stop-color="#4ACB8D" /><stop offset="0.763" stop-color="#4BCD8F" /><stop offset="0.789" stop-color="#4DCF91" /><stop offset="0.814" stop-color="#4ED092" /><stop offset="0.839" stop-color="#4FD294" /><stop offset="0.864" stop-color="#51D495" /><stop offset="0.890" stop-color="#53D697" /><stop offset="0.915" stop-color="#56D99B" /><stop offset="0.940" stop-color="#59DD9E" /><stop offset="0.965" stop-color="#5DE0A1" /><stop offset="0.991" stop-color="#60E3A4" /></linearGradient>
<linearGradient id="bodyH" gradientUnits="userSpaceOnUse" x1="240" y1="0" x2="557" y2="0"><stop offset="0.006" stop-color="#F1F6F3" /><stop offset="0.032" stop-color="#F2F6F3" /><stop offset="0.057" stop-color="#F2F6F4" /><stop offset="0.082" stop-color="#F4F8F5" /><stop offset="0.107" stop-color="#F7F9F8" /><stop offset="0.132" stop-color="#FAFBFB" /><stop offset="0.158" stop-color="#FEFEFE" /><stop offset="0.183" stop-color="#FEFEFE" /><stop offset="0.208" stop-color="#FEFEFE" /><stop offset="0.233" stop-color="#FEFEFE" /><stop offset="0.259" stop-color="#FDFEFE" /><stop offset="0.284" stop-color="#FDFEFD" /><stop offset="0.309" stop-color="#FDFEFD" /><stop offset="0.334" stop-color="#FDFEFD" /><stop offset="0.360" stop-color="#FCFEFD" /><stop offset="0.385" stop-color="#FCFEFD" /><stop offset="0.410" stop-color="#FCFEFD" /><stop offset="0.435" stop-color="#FCFEFD" /><stop offset="0.461" stop-color="#FCFDFC" /><stop offset="0.486" stop-color="#FBFDFC" /><stop offset="0.511" stop-color="#FAFCFB" /><stop offset="0.536" stop-color="#F8FBF9" /><stop offset="0.562" stop-color="#F6F9F7" /><stop offset="0.587" stop-color="#F3F7F4" /><stop offset="0.612" stop-color="#EFF4F1" /><stop offset="0.637" stop-color="#EAF0EC" /><stop offset="0.662" stop-color="#E3ECE6" /><stop offset="0.688" stop-color="#DBE6DF" /><stop offset="0.713" stop-color="#D6E3DB" /><stop offset="0.738" stop-color="#D8E3DC" /><stop offset="0.763" stop-color="#D9E5DE" /><stop offset="0.789" stop-color="#DBE5DF" /><stop offset="0.814" stop-color="#DCE6E0" /><stop offset="0.839" stop-color="#DEE7E2" /><stop offset="0.864" stop-color="#DFE8E3" /><stop offset="0.890" stop-color="#E0E9E4" /><stop offset="0.915" stop-color="#E4ECE7" /><stop offset="0.940" stop-color="#E7EEEA" /><stop offset="0.965" stop-color="#EAF0EC" /><stop offset="0.991" stop-color="#EDF1EE" /></linearGradient>
<linearGradient id="headV" gradientUnits="userSpaceOnUse" x1="0" y1="260" x2="0" y2="536"><stop offset="0" stop-color="#ffffff" stop-opacity="0.12" /><stop offset="0.57" stop-color="#ffffff" stop-opacity="0" /><stop offset="1" stop-color="#1F5A3C" stop-opacity="0.05" /></linearGradient>
<linearGradient id="bodyTop" gradientUnits="userSpaceOnUse" x1="0" y1="540" x2="0" y2="602"><stop offset="0" stop-color="#6CEDB1" stop-opacity="0.07" /><stop offset="0.55" stop-color="#6CEDB1" stop-opacity="0.05" /><stop offset="1" stop-color="#6CEDB1" stop-opacity="0" /></linearGradient>
<linearGradient id="bodyBottom" gradientUnits="userSpaceOnUse" x1="0" y1="640" x2="0" y2="817"><stop offset="0" stop-color="#1F5A3C" stop-opacity="0" /><stop offset="0.34" stop-color="#1F5A3C" stop-opacity="0.015" /><stop offset="0.65" stop-color="#1F5A3C" stop-opacity="0.055" /><stop offset="0.78" stop-color="#1F5A3C" stop-opacity="0.1" /><stop offset="0.92" stop-color="#1F5A3C" stop-opacity="0.19" /><stop offset="1" stop-color="#1F5A3C" stop-opacity="0.25" /></linearGradient>
<radialGradient id="halo" gradientUnits="userSpaceOnUse" cx="322" cy="346" r="44"><stop offset="0" stop-color="#ffffff" stop-opacity="0.48" /><stop offset="0.55" stop-color="#ffffff" stop-opacity="0.3" /><stop offset="1" stop-color="#ffffff" stop-opacity="0" /></radialGradient>
<filter id="blur2" x="-50%" y="-50%" width="200%" height="200%"><feGaussianBlur stdDeviation="2.2" /></filter>
<filter id="blur7" x="-50%" y="-50%" width="200%" height="200%"><feGaussianBlur stdDeviation="7" /></filter>
<filter id="blur6" x="-50%" y="-100%" width="200%" height="300%"><feGaussianBlur stdDeviation="6" /></filter>
<filter id="blur20" x="-50%" y="-200%" width="200%" height="500%"><feGaussianBlur stdDeviation="20" /></filter>
<filter id="blur6b" x="-50%" y="-50%" width="200%" height="200%"><feGaussianBlur stdDeviation="5" /></filter>
</defs>
<g class="shadow"><ellipse cx="399" cy="841" rx="180" ry="24" fill="#1E3D30" opacity="0.34" filter="url(#blur20)" /><ellipse cx="400" cy="820" rx="94" ry="9" fill="#18331C" opacity="0.6" filter="url(#blur6)" /></g>
<g class="body"><g class="tilt"><g clip-path="url(#pill)">
<rect x="240" y="537" width="318" height="280" fill="url(#bodyH)" />
<rect x="240" y="537" width="318" height="280" fill="url(#bodyTop)" />
<rect x="240" y="537" width="318" height="280" fill="url(#bodyBottom)" />
<rect x="240" y="260" width="318" height="277" fill="url(#headH)" />
<rect x="240" y="260" width="318" height="277" fill="url(#headV)" />
<g clip-path="url(#headClip)"><g class="hl">
<circle cx="322" cy="346" r="44" fill="url(#halo)" />
<circle cx="313" cy="340" r="9" fill="#ffffff" opacity="0.92" filter="url(#blur2)" />
</g></g>
<rect x="240" y="534" width="318" height="2" fill="#ffffff" opacity="0.18" />
<rect x="240" y="536" width="318" height="2" fill="#43C484" />
<rect x="240" y="538" width="318" height="1.5" fill="#86DDB7" />
<g class="cheekL"><ellipse cx="299" cy="573" rx="31" ry="17" fill="#FFE9EE" opacity="0.95" filter="url(#blur6b)" /></g>
<g class="cheekR"><ellipse cx="495" cy="574" rx="33" ry="17" fill="#FBD6DC" opacity="0.95" filter="url(#blur6b)" /></g>
</g>
<g class="openEyes"><g class="eyeL"><ellipse class="eye" cx="353" cy="514" rx="16.5" ry="32" fill="#192719" /></g>
<g class="eyeR"><ellipse class="eye" cx="444" cy="514" rx="16.5" ry="32" fill="#192719" /></g></g><g class="sleepEyes"><path d="M304 537 L363 537" fill="none" stroke="#192719" stroke-width="12" stroke-linecap="round" /><path d="M434 537 L493 537" fill="none" stroke="#192719" stroke-width="12" stroke-linecap="round" /></g>
</g></g><g class="zzz" font-family="'Noto Sans KR', system-ui, sans-serif" font-weight="800" fill="#34D399"><text class="z z1" x="545" y="330" font-size="64">z</text><text class="z z2" x="545" y="330" font-size="84">z</text><text class="z z3" x="545" y="330" font-size="104">Z</text></g></svg>
</template>

<style scoped>
.pilli { display: block; overflow: visible; }
.body,.tilt{transform-origin:399px 817px}
.shadow,.zzz{transform-box:fill-box;transform-origin:50% 50%}
.eye,.eyeL,.eyeR,.cheekL,.cheekR,.hl{transform-box:fill-box;transform-origin:50% 50%}
.z{transform-box:fill-box;transform-origin:50% 50%;opacity:0}
/* 자는 중 */
.pilli.sleep .openEyes{opacity:0}
.pilli.sleep .body{animation:breath 4s ease-in-out infinite}
.pilli.sleep .z{animation:zfloat 4.5s ease-out infinite}
.pilli.sleep .z2{animation-delay:1.5s}.pilli.sleep .z3{animation-delay:3s}
@keyframes breath{0%,100%{transform:scale(1.035,.93)}50%{transform:scale(1,1)}}
@keyframes zfloat{0%{opacity:0;transform:translate(0,0) scale(.5) rotate(-10deg)}20%{opacity:1}75%{opacity:.85}100%{opacity:0;transform:translate(50px,-200px) scale(1) rotate(8deg)}}
/* 깨는 중 (1.8s 1회) */
.pilli.wake .sleepEyes,.pilli.awake .sleepEyes{opacity:0}
.pilli.wake .body{animation:hop 1.8s both}
.pilli.wake .shadow{animation:hopShadow 1.8s both}
.pilli.wake .eye{animation:wakeEye 1.8s both}
.pilli.wake .zzz{animation:zburst .35s ease-out both}
.pilli.wake .z{animation:zfloat 4.5s ease-out infinite;animation-play-state:paused}
@keyframes hop{
0%{transform:scale(1.015,.97);animation-timing-function:cubic-bezier(.15,.8,.3,1)}
16%{transform:translateY(-70px) scale(.95,1.07);animation-timing-function:cubic-bezier(.6,0,.9,.6)}
32%{transform:translateY(0) scale(1.09,.89);animation-timing-function:cubic-bezier(.3,.6,.4,1)}
44%{transform:scale(.99,1.015);animation-timing-function:ease-out}
54%,100%{transform:none}}
@keyframes hopShadow{0%{transform:none;opacity:1;animation-timing-function:cubic-bezier(.15,.8,.3,1)}16%{transform:scale(.72);opacity:.55;animation-timing-function:cubic-bezier(.6,0,.9,.6)}32%{transform:scale(1.08);opacity:1}44%,100%{transform:none;opacity:1}}
@keyframes wakeEye{
0%{transform:scaleY(.12);animation-timing-function:cubic-bezier(.2,1.5,.4,1)}
8%{transform:scaleY(1.45)}
28%{transform:scaleY(1.42);animation-timing-function:cubic-bezier(.3,.6,.4,1)}
40%{transform:scaleY(1)}
54%{transform:scaleY(1)}58%{transform:scaleY(.08)}62%{transform:scaleY(1)}
67%{transform:scaleY(1)}71%{transform:scaleY(.08)}75%,100%{transform:scaleY(1)}}
@keyframes zburst{0%{opacity:1;transform:none}100%{opacity:0;transform:translate(24px,-40px) scale(1.35)}}
.pilli.wake .zzz,.pilli.awake .zzz{opacity:0}
/* 깨어 있음: 깜빡임 + 아래 고개 돌림 루프 */
.pilli.awake .eye{animation:blink 12s infinite}
.pilli.awake .eyeL{animation:eyeL 12s infinite}
.pilli.awake .eyeR{animation:eyeR 12s infinite}
.pilli.awake .cheekL{animation:cheekL 12s infinite}
.pilli.awake .cheekR{animation:cheekR 12s infinite}
.pilli.awake .hl{animation:hl 12s infinite}
.pilli.awake .tilt{animation:tilt 12s infinite}
@keyframes blink{0%,9%,11%,28%,30%,32%,100%{transform:scaleY(1)}10%,29%,31%{transform:scaleY(.08)}}
@keyframes eyeL{0%,50%{transform:translate(0.0px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:translate(54.1px,18.7px) scaleX(0.875);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:translate(52.0px,18.0px) scaleX(0.880);animation-timing-function:linear}72%{transform:translate(52.0px,18.0px) scaleX(0.880);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:translate(-1.6px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:translate(0.0px,0.0px) scaleX(1.000);}}
@keyframes eyeR{0%,50%{transform:translate(0.0px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:translate(56.2px,18.7px) scaleX(0.626);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:translate(54.0px,18.0px) scaleX(0.640);animation-timing-function:linear}72%{transform:translate(54.0px,18.0px) scaleX(0.640);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:translate(-1.6px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:translate(0.0px,0.0px) scaleX(1.000);}}
@keyframes cheekL{0%,50%{transform:translate(0.0px,0.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:translate(49.9px,8.3px);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:translate(48.0px,8.0px);animation-timing-function:linear}72%{transform:translate(48.0px,8.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:translate(-1.4px,0.0px);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:translate(0.0px,0.0px);}}
@keyframes cheekR{0%,50%{transform:translate(0.0px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:translate(35.4px,8.3px) scaleX(0.532);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:translate(34.0px,8.0px) scaleX(0.550);animation-timing-function:linear}72%{transform:translate(34.0px,8.0px) scaleX(0.550);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:translate(-1.0px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:translate(0.0px,0.0px) scaleX(1.000);}}
@keyframes hl{0%,50%{transform:translateX(0.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:translateX(-20.8px);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:translateX(-20.0px);animation-timing-function:linear}72%{transform:translateX(-20.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:translateX(0.6px);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:translateX(0.0px);}}
@keyframes tilt{0%,50%{transform:rotate(0.00deg) scale(1.0000,1.0000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55.5%{transform:rotate(4.16deg) scale(1.0208,0.9532);animation-timing-function:cubic-bezier(.25,.6,.35,1)}58%{transform:rotate(4.00deg) scale(1.0200,0.9550);animation-timing-function:linear}72%{transform:rotate(4.00deg) scale(1.0200,0.9550);animation-timing-function:cubic-bezier(.55,0,.35,1)}77%{transform:rotate(-0.12deg) scale(1.0000,1.0000);animation-timing-function:cubic-bezier(.25,.6,.35,1)}79.5%,100%{transform:rotate(0.00deg) scale(1.0000,1.0000);}}
/* 위를 올려다보는 루프 (분석 화면) */
.pilli.awake.up .eyeL{animation-name:eyeLUp}
@keyframes eyeLUp{0%,50%{transform:translate(0.0px,0.0px) scale(1.000,1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:translate(40.3px,-13.2px) scale(1.088,1.176);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:translate(36.0px,-12.0px) scale(1.080,1.160);animation-timing-function:linear}72%{transform:translate(36.0px,-12.0px) scale(1.080,1.160);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:translate(-4.3px,0.0px) scale(1.000,1.000);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:translate(0.0px,0.0px) scale(1.000,1.000);}}
.pilli.awake.up .eyeR{animation-name:eyeRUp}
@keyframes eyeRUp{0%,50%{transform:translate(0.0px,0.0px) scale(1.000,1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:translate(42.6px,-13.2px) scale(0.846,1.176);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:translate(38.0px,-12.0px) scale(0.860,1.160);animation-timing-function:linear}72%{transform:translate(38.0px,-12.0px) scale(0.860,1.160);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:translate(-4.6px,0.0px) scale(1.000,1.000);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:translate(0.0px,0.0px) scale(1.000,1.000);}}
.pilli.awake.up .cheekL{animation-name:cheekLUp}
@keyframes cheekLUp{0%,50%{transform:translate(0.0px,0.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:translate(38.1px,-5.5px);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:translate(34.0px,-5.0px);animation-timing-function:linear}72%{transform:translate(34.0px,-5.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:translate(-4.1px,0.0px);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:translate(0.0px,0.0px);}}
.pilli.awake.up .cheekR{animation-name:cheekRUp}
@keyframes cheekRUp{0%,50%{transform:translate(0.0px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:translate(26.9px,-5.5px) scaleX(0.670);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:translate(24.0px,-5.0px) scaleX(0.700);animation-timing-function:linear}72%{transform:translate(24.0px,-5.0px) scaleX(0.700);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:translate(-2.9px,0.0px) scaleX(1.000);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:translate(0.0px,0.0px) scaleX(1.000);}}
.pilli.awake.up .hl{animation-name:hlUp}
@keyframes hlUp{0%,50%{transform:translate(0.0px,0.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:translate(-13.4px,-6.6px);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:translate(-12.0px,-6.0px);animation-timing-function:linear}72%{transform:translate(-12.0px,-6.0px);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:translate(1.4px,0.0px);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:translate(0.0px,0.0px);}}
.pilli.awake.up .tilt{animation-name:tiltUp}
@keyframes tiltUp{0%,50%{transform:scale(1.0000,1.0000);animation-timing-function:cubic-bezier(.55,0,.35,1)}55%{transform:scale(0.9835,1.0385);animation-timing-function:cubic-bezier(.2,.6,.3,1)}58%{transform:scale(0.9850,1.0350);animation-timing-function:linear}72%{transform:scale(0.9850,1.0350);animation-timing-function:cubic-bezier(.55,0,.35,1)}76.5%{transform:scale(1.0000,1.0000);animation-timing-function:cubic-bezier(.2,.6,.3,1)}79.5%,100%{transform:scale(1.0000,1.0000);}}
@media (prefers-reduced-motion:reduce){.pilli *{animation:none !important}.pilli.sleep .z1{opacity:1;transform:translate(6px,-20px)}.pilli.sleep .z2{opacity:1;transform:translate(22px,-62px)}.pilli.sleep .z3{opacity:1;transform:translate(40px,-110px)}}
/* 설정에서 애니메이션을 끔 */
.pilli.still *{animation:none !important}.pilli.still.sleep .z1{opacity:1;transform:translate(6px,-20px)}.pilli.still.sleep .z2{opacity:1;transform:translate(22px,-62px)}.pilli.still.sleep .z3{opacity:1;transform:translate(40px,-110px)}
</style>
