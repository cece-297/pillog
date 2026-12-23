// 12900 -> 12,900원
export function won(value) {
  return `${value.toLocaleString('ko-KR')}원`
}

// 가격은 null일 수 있음
export function priceText(price) {
  return price === null ? '가격 정보 없음' : won(price)
}

// 하루 비용. 백엔드 ReportService와 계산식이 같음 (가격/n일분 반올림)
export function dailyCost(product) {
  return product.price === null ? null : Math.round(product.price / product.days)
}
