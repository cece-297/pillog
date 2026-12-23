-- 이미 데이터를 넣은 컴퓨터에서 이 파일만 실행하면 됨 (insert_data.sql을 다시 실행할 필요 없음)
-- 여러 번 실행해도 결과는 같음. insert_data.sql을 새로 실행하는 컴퓨터는 이미 들어 있어서 필요 없음
SET NAMES utf8mb4;
USE pillog_db;

START TRANSACTION;

-- 1. 제품 사진 주소 (266행, 사진이 없는 72, 77, 100, 197은 NULL)
UPDATE product
SET image = CONCAT('https://res.cloudinary.com/gxytcivg/image/upload/products/', product_id, '.jpg')
WHERE product_id BETWEEN 1 AND 270
  AND product_id NOT IN (72, 77, 100, 197);

-- 2. 흡연자 섭취 주의 문구 (베타카로틴, 마리골드꽃추출물 둘 다 안내)
UPDATE caution
SET caution_content = '고용량 베타카로틴과 마리골드꽃추출물은 흡연자가 섭취하기 전에 전문가와 상담이 필요해요. 특히 고용량 베타카로틴은 폐암 위험을 높일 수 있어요.'
WHERE caution_name = '흡연자 섭취 주의';

COMMIT;

-- 확인: 사진_제품수는 266, 문구_변경은 1이어야 정상
SELECT
  (SELECT COUNT(*) FROM product WHERE image LIKE 'https://res.cloudinary.com/%') AS 사진_제품수,
  (SELECT COUNT(*) FROM caution WHERE caution_name = '흡연자 섭취 주의' AND caution_content LIKE '고용량 베타카로틴과 마리골드꽃추출물%') AS 문구_변경;
