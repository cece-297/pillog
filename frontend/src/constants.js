// DB에 미리 넣어둔 값들. 목록을 주는 API가 없어서 insert_data.sql의 id와 똑같이 맞춰 적어둠
export const FUNCTION_TAGS = [
  { id: 1, name: '눈 건강' },
  { id: 2, name: '피부' },
  { id: 3, name: '뼈·관절' },
  { id: 4, name: '면역' },
  { id: 5, name: '순환' },
  { id: 6, name: '피로 개선' },
  { id: 7, name: '여성 건강' },
  { id: 8, name: '인지기능' },
  { id: 9, name: '혈당' },
  { id: 10, name: '소화' },
  { id: 11, name: '다이어트' },
  { id: 12, name: '간 건강' },
  { id: 13, name: '운동' },
  { id: 14, name: '남성 건강' },
  { id: 15, name: '스트레스' },
]

export const SHAPES = [
  { id: 1, name: '캡슐' },
  { id: 2, name: '액상' },
  { id: 3, name: '정' },
  { id: 4, name: '분말' },
  { id: 6, name: '젤리' },
  { id: 7, name: '환' },
  { id: 8, name: '과립' },
  { id: 5, name: '기타(당류 포함)' },
]

// 화면에서 묶어서 보여주려고 종류별로 나눔
export const STATE_GROUPS = [
  [
    { id: 1, name: '간 질환' },
    { id: 2, name: '신장 질환' },
    { id: 3, name: '심장 질환' },
    { id: 4, name: '당뇨' },
    { id: 5, name: '고혈압' },
    { id: 6, name: '저혈압' },
    { id: 7, name: '고칼슘혈증' },
    { id: 8, name: '위장관 질환' },
    { id: 9, name: '출혈성 질환' },
    { id: 10, name: '천식' },
  ],
  [
    { id: 12, name: '대두 알레르기' },
    { id: 13, name: '갑각류 알레르기' },
    { id: 14, name: '유제품 알레르기' },
  ],
  [{ id: 11, name: '흡연자' }],
  [
    { id: 15, name: '임산부' },
    { id: 16, name: '수유부' },
  ],
]

export const PRODUCT_SORTS = [
  { value: 'reviewCnt', label: '리뷰 많은 순' },
  { value: 'price', label: '가격 낮은 순' },
  { value: 'rating', label: '별점 높은 순' },
]

export const REVIEW_SORTS = [
  { value: 'latest', label: '최신순' },
  { value: 'ratingDesc', label: '별점 높은순' },
  { value: 'ratingAsc', label: '별점 낮은순' },
]
