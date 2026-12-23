CREATE DATABASE IF NOT EXISTS pillog_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pillog_db;

-- 1. 회원 (로그인, 내 정보 조회/수정)
CREATE TABLE member (
  member_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  provider_id VARCHAR(255) NOT NULL,
  provider VARCHAR(50) NOT NULL,
  nickname VARCHAR(100) NOT NULL,
  email VARCHAR(255) NOT NULL,
  reg_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  profile_image VARCHAR(500) NULL,
  birth DATETIME NULL,
  height INT NULL,
  weight INT NULL,
  gender VARCHAR(20) NULL,
  CONSTRAINT uq_member_provider UNIQUE (provider, provider_id)
);

-- 2. 상태 마스터 (임신, 흡연, 질환 등)
CREATE TABLE state (
  state_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  state_name VARCHAR(100) NOT NULL UNIQUE
);

-- 3. 회원-상태 매핑 (PUT /members/me/states)
CREATE TABLE member_state (
  member_id INT NOT NULL,
  state_id INT NOT NULL,
  PRIMARY KEY (member_id, state_id),
  CONSTRAINT fk_ms_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_ms_state FOREIGN KEY (state_id) REFERENCES state(state_id)
);

-- 4. 브랜드 & 제형 (product의 외래키 때문에 필요)
CREATE TABLE brand (
  brand_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  brand_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE shape (
  shape_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  shape_name VARCHAR(100) NOT NULL UNIQUE
);

-- 5. 제품 (takingList의 외래키 때문에 필요)
CREATE TABLE product (
  product_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(255) NOT NULL,
  brand_id INT NOT NULL,
  shape_id INT NOT NULL,
  portion VARCHAR(100) NOT NULL,
  frequency INT NOT NULL,
  days INT NOT NULL,
  instruction VARCHAR(255) NULL,
  precaution TEXT NULL,
  ingredient TEXT NULL,
  price INT NULL,
  image VARCHAR(500) NULL,
  CONSTRAINT fk_product_brand FOREIGN KEY (brand_id) REFERENCES brand(brand_id),
  CONSTRAINT fk_product_shape FOREIGN KEY (shape_id) REFERENCES shape(shape_id)
);

-- 6. 복용 목록 (PATCH / DELETE / is_taking = true 조회)
CREATE TABLE takingList (
  member_id INT NOT NULL,
  product_id INT NOT NULL,
  is_taking BOOLEAN NOT NULL DEFAULT TRUE,
  start_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (member_id, product_id),
  CONSTRAINT fk_take_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_take_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);


-- 7. 유효성분 (영양성분 및 고시형 기능성원료)
CREATE TABLE nutrient (
  nutrient_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nutrient_name VARCHAR(100) NOT NULL UNIQUE,
  functionality VARCHAR(1000) NOT NULL,
  precaution VARCHAR(1000) NULL
);

-- 8. 기능성 태그 (탐색 화면 필터 칩: 면역, 뼈·관절 등)
CREATE TABLE function_tag (
  function_tag_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  function_tag_name VARCHAR(100) NOT NULL UNIQUE
);

-- 9. 유효성분-기능성태그 매핑 (N:M)
CREATE TABLE nutrient_function_tag (
  nutrient_id INT NOT NULL,
  function_tag_id INT NOT NULL,
  PRIMARY KEY (nutrient_id, function_tag_id),
  CONSTRAINT fk_nft_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id),
  CONSTRAINT fk_nft_tag FOREIGN KEY (function_tag_id) REFERENCES function_tag(function_tag_id)
);

-- 10. 제품-유효성분 매핑 (N:M)
CREATE TABLE product_nutrient (
  product_id INT NOT NULL,
  nutrient_id INT NOT NULL,
  PRIMARY KEY (product_id, nutrient_id),
  CONSTRAINT fk_pn_product FOREIGN KEY (product_id) REFERENCES product(product_id),
  CONSTRAINT fk_pn_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id)
);

-- 11. 찜 목록 (POST /products/{productId}/wishlist)
CREATE TABLE wishList (
  member_id INT NOT NULL,
  product_id INT NOT NULL,
  PRIMARY KEY (member_id, product_id),
  CONSTRAINT fk_wish_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_wish_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

-- 12. 리뷰 (POST /products/{productId}/reviews, 별점 평균 계산)
CREATE TABLE review (
  review_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  product_id INT NOT NULL,
  member_id INT NOT NULL,
  rating INT NOT NULL,
  content VARCHAR(1000) NULL,
  reg_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT uq_review UNIQUE (member_id, product_id),
  CONSTRAINT ck_review_rating CHECK (rating BETWEEN 1 AND 5),
  CONSTRAINT fk_review_product FOREIGN KEY (product_id) REFERENCES product(product_id),
  CONSTRAINT fk_review_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE
);

-- 13. 주의 (병용·중복·건강상태 주의명과 주의내용)
--     caution_type: 1 = 건강상태(빨강), 2 = 병용(주황), 3 = 중복(파랑)  ※ 숫자가 작을수록 우선순위 높음
CREATE TABLE caution (
  caution_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  caution_type INT NOT NULL,
  caution_name VARCHAR(100) NOT NULL UNIQUE,
  caution_content VARCHAR(500) NOT NULL,
  state_id INT NULL,
  CONSTRAINT ck_caution_type CHECK (caution_type IN (1, 2, 3)),
  CONSTRAINT fk_caution_state FOREIGN KEY (state_id) REFERENCES state(state_id)
);

-- 14. 주의-유효성분 매핑 (N:M, 주의 하나에 해당하는 유효성분들)
CREATE TABLE caution_nutrient (
  caution_id INT NOT NULL,
  nutrient_id INT NOT NULL,
  PRIMARY KEY (caution_id, nutrient_id),
  CONSTRAINT fk_cn_caution FOREIGN KEY (caution_id) REFERENCES caution(caution_id) ON DELETE CASCADE,
  CONSTRAINT fk_cn_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id)
);

-- 1. 회원 (로그인, 내 정보 조회/수정)
CREATE TABLE member (
  member_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  provider_id VARCHAR(255) NOT NULL,
  provider VARCHAR(50) NOT NULL,
  nickname VARCHAR(100) NOT NULL,
  email VARCHAR(255) NOT NULL,
  reg_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  profile_image VARCHAR(500) NULL,
  birth DATETIME NULL,
  height INT NULL,
  weight INT NULL,
  gender VARCHAR(20) NULL,
  CONSTRAINT uq_member_provider UNIQUE (provider, provider_id)
);

-- 2. 상태 마스터 (임신, 흡연, 질환 등)
CREATE TABLE state (
  state_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  state_name VARCHAR(100) NOT NULL UNIQUE
);

-- 3. 회원-상태 매핑 (PUT /members/me/states)
CREATE TABLE member_state (
  member_id INT NOT NULL,
  state_id INT NOT NULL,
  PRIMARY KEY (member_id, state_id),
  CONSTRAINT fk_ms_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_ms_state FOREIGN KEY (state_id) REFERENCES state(state_id)
);

-- 4. 브랜드 & 제형 (product의 외래키 때문에 필요)
CREATE TABLE brand (
  brand_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  brand_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE shape (
  shape_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  shape_name VARCHAR(100) NOT NULL UNIQUE
);

-- 5. 제품 (takingList의 외래키 때문에 필요)
CREATE TABLE product (
  product_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(255) NOT NULL,
  brand_id INT NOT NULL,
  shape_id INT NOT NULL,
  portion VARCHAR(100) NOT NULL,
  frequency INT NOT NULL,
  days INT NOT NULL,
  instruction VARCHAR(255) NULL,
  precaution TEXT NULL,
  ingredient TEXT NULL,
  price INT NULL,
  image VARCHAR(500) NULL,
  CONSTRAINT fk_product_brand FOREIGN KEY (brand_id) REFERENCES brand(brand_id),
  CONSTRAINT fk_product_shape FOREIGN KEY (shape_id) REFERENCES shape(shape_id)
);

-- 6. 복용 목록 (PATCH / DELETE / is_taking = true 조회)
CREATE TABLE takingList (
  member_id INT NOT NULL,
  product_id INT NOT NULL,
  is_taking BOOLEAN NOT NULL DEFAULT TRUE,
  start_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (member_id, product_id),
  CONSTRAINT fk_take_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_take_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

-- 7. 유효성분 (영양성분 및 고시형 기능성원료)
CREATE TABLE nutrient (
  nutrient_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  nutrient_name VARCHAR(100) NOT NULL UNIQUE,
  functionality VARCHAR(1000) NOT NULL,
  precaution VARCHAR(1000) NULL
);

-- 8. 기능성 태그 (탐색 화면 필터 칩: 면역, 뼈·관절 등)
CREATE TABLE function_tag (
  function_tag_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  function_tag_name VARCHAR(100) NOT NULL UNIQUE
);

-- 9. 유효성분-기능성태그 매핑 (N:M)
CREATE TABLE nutrient_function_tag (
  nutrient_id INT NOT NULL,
  function_tag_id INT NOT NULL,
  PRIMARY KEY (nutrient_id, function_tag_id),
  CONSTRAINT fk_nft_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id),
  CONSTRAINT fk_nft_tag FOREIGN KEY (function_tag_id) REFERENCES function_tag(function_tag_id)
);

-- 10. 제품-유효성분 매핑 (N:M)
CREATE TABLE product_nutrient (
  product_id INT NOT NULL,
  nutrient_id INT NOT NULL,
  PRIMARY KEY (product_id, nutrient_id),
  CONSTRAINT fk_pn_product FOREIGN KEY (product_id) REFERENCES product(product_id),
  CONSTRAINT fk_pn_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id)
);

-- 11. 찜 목록 (POST /products/{productId}/wishlist)
CREATE TABLE wishList (
  member_id INT NOT NULL,
  product_id INT NOT NULL,
  PRIMARY KEY (member_id, product_id),
  CONSTRAINT fk_wish_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_wish_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

-- 12. 리뷰 (POST /products/{productId}/reviews, 별점 평균 계산)
CREATE TABLE review (
  review_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  product_id INT NOT NULL,
  member_id INT NOT NULL,
  rating INT NOT NULL,
  content VARCHAR(1000) NULL,
  reg_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT uq_review UNIQUE (member_id, product_id),
  CONSTRAINT ck_review_rating CHECK (rating BETWEEN 1 AND 5),
  CONSTRAINT fk_review_product FOREIGN KEY (product_id) REFERENCES product(product_id),
  CONSTRAINT fk_review_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE
);

-- 13. 주의 (병용·중복·건강상태 주의명과 주의내용)
--     caution_type: 1 = 건강상태(빨강), 2 = 병용(주황), 3 = 중복(파랑)  ※ 숫자가 작을수록 우선순위 높음
CREATE TABLE caution (
  caution_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  caution_type INT NOT NULL,
  caution_name VARCHAR(100) NOT NULL UNIQUE,
  caution_content VARCHAR(500) NOT NULL,
  state_id INT NULL,
  CONSTRAINT ck_caution_type CHECK (caution_type IN (1, 2, 3)),
  CONSTRAINT fk_caution_state FOREIGN KEY (state_id) REFERENCES state(state_id)
);

-- 14. 주의-유효성분 매핑 (N:M, 주의 하나에 해당하는 유효성분들)
CREATE TABLE caution_nutrient (
  caution_id INT NOT NULL,
  nutrient_id INT NOT NULL,
  PRIMARY KEY (caution_id, nutrient_id),
  CONSTRAINT fk_cn_caution FOREIGN KEY (caution_id) REFERENCES caution(caution_id) ON DELETE CASCADE,
  CONSTRAINT fk_cn_nutrient FOREIGN KEY (nutrient_id) REFERENCES nutrient(nutrient_id)
);

