CREATE DATABASE IF NOT EXISTS pilllog_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pilllog_db;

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

-- 5. 제품 (takinglist의 외래키 때문에 필요)
CREATE TABLE product (
  product_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(255) NOT NULL,
  brand_id INT NOT NULL,
  shape_id INT NOT NULL,
  portion VARCHAR(100) NOT NULL,
  frequency INT NOT NULL,
  instruction VARCHAR(255) NULL,
  caution TEXT NULL,
  ingredient TEXT NULL,
  view_cnt INT NOT NULL DEFAULT 0,
  price INT NULL,
  image VARCHAR(500) NULL,
  CONSTRAINT fk_product_brand FOREIGN KEY (brand_id) REFERENCES brand(brand_id),
  CONSTRAINT fk_product_shape FOREIGN KEY (shape_id) REFERENCES shape(shape_id)
);

-- 6. 복용 목록 (PATCH / DELETE / is_taking = true 조회)
CREATE TABLE takinglist (
  member_id INT NOT NULL,
  product_id INT NOT NULL,
  is_taking BOOLEAN NOT NULL DEFAULT TRUE,
  start_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (member_id, product_id),
  CONSTRAINT fk_take_member FOREIGN KEY (member_id) REFERENCES member(member_id) ON DELETE CASCADE,
  CONSTRAINT fk_take_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

