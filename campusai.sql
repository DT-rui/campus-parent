/*
 Navicat Premium Data Transfer

 Source Server         : dtr
 Source Server Type    : MySQL
 Source Server Version : 80021 (8.0.21)
 Source Host           : localhost:3306
 Source Schema         : campusai

 Target Server Type    : MySQL
 Target Server Version : 80021 (8.0.21)
 File Encoding         : 65001

 Date: 19/04/2026 17:19:12
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for activity
-- ----------------------------
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '活动名称',
  `type` tinyint NOT NULL COMMENT '类型：1-讲座 2-比赛 3-社团活动',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间（报名截止时间）',
  `cover_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图路径',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '活动详情（富文本）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-未开始 2-报名中 3-已结束',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '活动表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity
-- ----------------------------
INSERT INTO `activity` VALUES (11, 'Java编程讲座', 1, '2026-05-20 14:00:00', '2026-05-20 16:00:00', '/images/java-lecture.jpg', '本次讲座将深入讲解Java核心技术，包括多线程、集合框架、IO流等内容。适合有一定编程基础的同学参加。', 2, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (12, '校园歌手大赛', 2, '2026-06-01 18:00:00', '2026-06-03 21:00:00', '/images/singing-contest.jpg', '一年一度的校园歌手大赛即将拉开帷幕！无论你是流行、摇滚还是民谣爱好者，这里都欢迎你的参与。', 1, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (13, '篮球友谊赛', 2, '2026-04-22 15:00:00', '2026-04-22 17:00:00', '/images/basketball-game.jpg', '计算机学院 VS 软件学院，精彩对决不容错过！现场将有丰富奖品等你来拿。', 2, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (14, '摄影社团外拍活动', 3, '2026-04-28 09:00:00', '2026-04-28 17:00:00', '/images/photography-club.jpg', '春暖花开，正是摄影好时节。本次外拍地点选在植物园，带上你的相机，一起记录美好瞬间。', 2, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (15, 'AI技术前沿分享会', 1, '2026-05-05 14:30:00', '2026-05-05 16:30:00', '/images/ai-sharing.jpg', '邀请行业专家分享人工智能最新发展动态，涵盖大模型、计算机视觉、自然语言处理等热门话题。', 1, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (16, '读书分享会', 3, '2026-04-23 19:00:00', '2026-04-23 21:00:00', '/images/reading-club.jpg', '本期分享书目《人类简史》，欢迎大家带着自己的感悟来交流讨论。', 3, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (17, '创新创业大赛', 2, '2026-05-10 09:00:00', '2026-05-12 17:00:00', '/images/innovation-contest.jpg', '展现你的创新思维，挑战创业梦想。丰厚奖金和孵化机会等你来拿！', 1, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (18, '吉他社教学公开课', 3, '2026-04-25 18:30:00', '2026-04-25 20:00:00', '/images/guitar-class.jpg', '零基础也能学会弹吉他！本次公开课将教授基础和弦和简单曲目，欢迎所有音乐爱好者参加。', 2, '2026-04-16 14:48:15');
INSERT INTO `activity` VALUES (19, '乒乓球比赛', 2, '2026-04-17 16:36:00', '2026-04-19 16:36:00', '/images/table-tennis-match.jpg', '校园乒乓球友谊赛，以球会友，切磋球技，欢迎全校同学报名参赛！', 2, '2026-04-16 16:36:51');
INSERT INTO `activity` VALUES (26, '乒乓球比赛', 3, '2026-04-18 10:05:00', '2026-04-19 10:15:00', '/images/table-tennis-match.jpg', '你好!', 2, '2026-04-17 10:13:34');

-- ----------------------------
-- Table structure for activity_registration
-- ----------------------------
DROP TABLE IF EXISTS `activity_registration`;
CREATE TABLE `activity_registration`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `activity_id` bigint NOT NULL COMMENT '活动ID',
  `user_id` bigint NOT NULL COMMENT '报名用户ID',
  `register_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_activity_user`(`activity_id` ASC, `user_id` ASC) USING BTREE COMMENT '同一用户仅能报名一次',
  CONSTRAINT `activity_registration_ibfk_1` FOREIGN KEY (`activity_id`) REFERENCES `activity` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '活动报名表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of activity_registration
-- ----------------------------
INSERT INTO `activity_registration` VALUES (11, 18, 11, '2026-04-16 14:53:30');
INSERT INTO `activity_registration` VALUES (12, 11, 11, '2026-04-16 15:10:45');
INSERT INTO `activity_registration` VALUES (13, 13, 11, '2026-04-16 15:51:30');
INSERT INTO `activity_registration` VALUES (14, 14, 11, '2026-04-16 16:16:24');
INSERT INTO `activity_registration` VALUES (15, 19, 11, '2026-04-17 09:48:20');
INSERT INTO `activity_registration` VALUES (16, 18, 10, '2026-04-19 14:04:42');
INSERT INTO `activity_registration` VALUES (17, 26, 10, '2026-04-19 14:43:40');
INSERT INTO `activity_registration` VALUES (18, 14, 10, '2026-04-19 14:43:48');

-- ----------------------------
-- Table structure for dish
-- ----------------------------
DROP TABLE IF EXISTS `dish`;
CREATE TABLE `dish`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `merchant_id` bigint NOT NULL,
  `category_id` bigint NOT NULL,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `price` decimal(10, 2) NOT NULL,
  `status` tinyint NULL DEFAULT 1,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 54 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dish
-- ----------------------------
INSERT INTO `dish` VALUES (1, 1, 1, '香辣牛肉饭', '1.jpg', 18.00, 1, '2026-04-08 15:34:24');
INSERT INTO `dish` VALUES (2, 1, 1, '番茄鸡蛋面', '2.jpg', 12.00, 1, '2026-04-08 15:34:24');
INSERT INTO `dish` VALUES (3, 2, 1, '炸鸡套餐', '3.jpg', 25.00, 1, '2026-04-08 15:34:24');
INSERT INTO `dish` VALUES (4, 1, 1, '青椒炒蛋', '29.jpg', 15.00, 1, '2026-04-08 15:45:24');
INSERT INTO `dish` VALUES (5, 1, 1, '宫保鸡丁盖饭', '4.jpg', 16.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (6, 1, 1, '鱼香肉丝面', '5.jpg', 14.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (7, 2, 1, '奥尔良烤翅', '6.jpg', 12.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (8, 2, 1, '薯条套餐', '7.jpg', 10.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (9, 3, 2, '奶茶大杯', '8.jpg', 15.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (10, 3, 2, '水果捞', '9.jpg', 18.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (11, 3, 2, '冰淇淋圣代', '10.jpg', 8.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (12, 4, 3, '汉堡套餐', '11.jpg', 22.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (13, 4, 3, '鸡肉卷', '7.jpg', 8.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (14, 5, 1, '麻婆豆腐', '13.jpg', 10.00, 1, '2026-04-08 15:54:36');
INSERT INTO `dish` VALUES (15, 1, 1, '红烧排骨饭', '14.jpg', 22.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (16, 1, 1, '青椒肉丝面', '15.jpg', 13.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (17, 2, 1, '香辣鸡翅', '16.jpg', 10.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (18, 2, 1, '上校鸡块', '17.jpg', 9.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (19, 3, 2, '珍珠奶茶', '18.jpg', 12.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (20, 3, 2, '杨枝甘露', '19.jpg', 16.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (21, 3, 2, '芒果班戟', '20.jpg', 14.00, 0, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (22, 4, 3, '香辣鸡腿堡', '21.jpg', 18.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (23, 4, 3, '老北京鸡肉卷', '22.jpg', 10.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (24, 5, 1, '鱼香茄子', '23.jpg', 11.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (25, 5, 1, '西红柿炒蛋盖饭', '24.jpg', 12.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (26, 6, 4, '兰州拉面', '25.jpg', 15.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (27, 6, 4, '牛肉刀削面', '26.jpg', 18.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (28, 7, 5, '黄焖鸡米饭', '27.jpg', 20.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (29, 7, 5, '黄焖排骨饭', '28.jpg', 24.00, 1, '2026-04-08 15:55:27');
INSERT INTO `dish` VALUES (53, 1, 1, '羊肉烩面', NULL, 16.00, 1, '2026-04-15 15:55:54');

-- ----------------------------
-- Table structure for dish_category
-- ----------------------------
DROP TABLE IF EXISTS `dish_category`;
CREATE TABLE `dish_category`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dish_category
-- ----------------------------
INSERT INTO `dish_category` VALUES (1, '主食');
INSERT INTO `dish_category` VALUES (2, '小吃');
INSERT INTO `dish_category` VALUES (3, '饮品');
INSERT INTO `dish_category` VALUES (4, '套餐');

-- ----------------------------
-- Table structure for merchant
-- ----------------------------
DROP TABLE IF EXISTS `merchant`;
CREATE TABLE `merchant`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `status` tinyint NULL DEFAULT 0,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of merchant
-- ----------------------------
INSERT INTO `merchant` VALUES (1, 1, '一食堂快餐', NULL, '第一食堂一楼', '13800138000', 1, '2026-04-08 16:18:14');
INSERT INTO `merchant` VALUES (2, 1, '炸鸡奶茶店', NULL, '第二食堂二楼', '13900139000', 1, '2026-04-08 16:18:14');
INSERT INTO `merchant` VALUES (3, 1, '盖浇饭', NULL, '第三食堂二楼', '13619822710', 2, '2026-04-13 11:24:43');
INSERT INTO `merchant` VALUES (4, 1, '河南烩面', NULL, '第三食堂二楼', '13619822710', 1, '2026-04-13 11:53:20');
INSERT INTO `merchant` VALUES (5, 1, '河南羊肉烩面', NULL, '第三食堂二楼', '13619822710', 2, '2026-04-14 14:00:14');
INSERT INTO `merchant` VALUES (6, 1, '砂锅+油饼', NULL, '第三食堂二楼', '13619822710', 1, '2026-04-14 16:39:14');

-- ----------------------------
-- Table structure for order_info
-- ----------------------------
DROP TABLE IF EXISTS `order_info`;
CREATE TABLE `order_info`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `total_price` decimal(10, 2) NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_info
-- ----------------------------
INSERT INTO `order_info` VALUES (1, 1, 1, 38.00, '2026-04-15 10:00:00');
INSERT INTO `order_info` VALUES (2, 2, 1, 25.00, '2026-04-15 10:05:00');
INSERT INTO `order_info` VALUES (3, 3, 2, 45.00, '2026-04-15 10:10:00');
INSERT INTO `order_info` VALUES (4, 1, 3, 12.00, '2026-04-15 10:15:00');
INSERT INTO `order_info` VALUES (5, 4, 1, 55.00, '2026-04-15 10:20:00');
INSERT INTO `order_info` VALUES (6, 2, 2, 28.00, '2026-04-15 10:25:00');
INSERT INTO `order_info` VALUES (7, 5, 3, 19.00, '2026-04-15 10:30:00');
INSERT INTO `order_info` VALUES (8, 1, 1, 32.00, '2026-04-15 10:35:00');
INSERT INTO `order_info` VALUES (9, 3, 2, 49.00, '2026-04-15 10:40:00');
INSERT INTO `order_info` VALUES (10, 6, 1, 22.00, '2026-04-15 10:45:00');

-- ----------------------------
-- Table structure for package
-- ----------------------------
DROP TABLE IF EXISTS `package`;
CREATE TABLE `package`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `merchant_id` bigint NOT NULL,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `price` decimal(10, 2) NOT NULL,
  `status` tinyint NULL DEFAULT 1,
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of package
-- ----------------------------
INSERT INTO `package` VALUES (1, 1, '考研能量餐', 19.90, 1, NULL);
INSERT INTO `package` VALUES (2, 1, '减脂轻食餐', 25.90, 1, NULL);
INSERT INTO `package` VALUES (3, 1, '早餐特惠餐', 9.90, 1, NULL);
INSERT INTO `package` VALUES (5, 1, '炸鸡单人餐', 28.88, 1, NULL);

-- ----------------------------
-- Table structure for package_dish
-- ----------------------------
DROP TABLE IF EXISTS `package_dish`;
CREATE TABLE `package_dish`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `package_id` bigint NOT NULL,
  `dish_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_pd`(`package_id` ASC, `dish_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of package_dish
-- ----------------------------
INSERT INTO `package_dish` VALUES (1, 1, 1);
INSERT INTO `package_dish` VALUES (2, 1, 2);
INSERT INTO `package_dish` VALUES (3, 1, 3);
INSERT INTO `package_dish` VALUES (17, 2, 10);
INSERT INTO `package_dish` VALUES (18, 2, 25);
INSERT INTO `package_dish` VALUES (6, 3, 1);
INSERT INTO `package_dish` VALUES (7, 3, 5);
INSERT INTO `package_dish` VALUES (21, 5, 3);

-- ----------------------------
-- Table structure for reservation
-- ----------------------------
DROP TABLE IF EXISTS `reservation`;
CREATE TABLE `reservation`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `seat_id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  `start_time` datetime NOT NULL,
  `end_time` datetime NOT NULL,
  `status` tinyint NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of reservation
-- ----------------------------
INSERT INTO `reservation` VALUES (1, 1, 1, '2026-04-15 08:00:00', '2026-04-15 10:00:00', 1);
INSERT INTO `reservation` VALUES (2, 1, 1, '2026-04-15 13:00:00', '2026-04-15 15:00:00', 1);
INSERT INTO `reservation` VALUES (3, 2, 1, '2026-04-15 09:00:00', '2026-04-15 11:00:00', 1);
INSERT INTO `reservation` VALUES (4, 6, 1, '2026-04-15 10:00:00', '2026-04-15 12:00:00', 1);
INSERT INTO `reservation` VALUES (5, 10, 1, '2026-04-15 14:00:00', '2026-04-15 16:00:00', 1);
INSERT INTO `reservation` VALUES (6, 1, 1, '2026-04-16 10:30:00', '2026-04-16 11:00:00', 1);
INSERT INTO `reservation` VALUES (7, 1, 1, '2026-04-16 10:00:00', '2026-04-16 10:30:00', 1);
INSERT INTO `reservation` VALUES (8, 13, 1, '2026-04-15 12:00:00', '2026-04-15 12:30:00', 1);
INSERT INTO `reservation` VALUES (9, 13, 1, '2026-04-15 12:30:00', '2026-04-15 13:00:00', 1);
INSERT INTO `reservation` VALUES (10, 1, 1, '2026-04-15 11:00:00', '2026-04-15 11:30:00', 1);
INSERT INTO `reservation` VALUES (11, 1, 1, '2026-04-17 10:00:00', '2026-04-17 10:30:00', 1);
INSERT INTO `reservation` VALUES (12, 2, 1, '2026-04-17 10:30:00', '2026-04-17 11:00:00', 1);
INSERT INTO `reservation` VALUES (13, 5, 1, '2026-04-17 13:00:00', '2026-04-17 13:30:00', 1);
INSERT INTO `reservation` VALUES (14, 4, 1, '2026-04-17 12:00:00', '2026-04-17 12:30:00', 1);
INSERT INTO `reservation` VALUES (15, 4, 1, '2026-04-18 10:00:00', '2026-04-18 10:30:00', 1);
INSERT INTO `reservation` VALUES (16, 4, 1, '2026-04-18 13:00:00', '2026-04-18 13:30:00', 1);
INSERT INTO `reservation` VALUES (17, 4, 1, '2026-04-20 09:30:00', '2026-04-20 10:00:00', 1);
INSERT INTO `reservation` VALUES (18, 2, 1, '2026-04-18 11:30:00', '2026-04-18 12:00:00', 1);
INSERT INTO `reservation` VALUES (19, 5, 1, '2026-04-16 18:00:00', '2026-04-16 18:30:00', 1);
INSERT INTO `reservation` VALUES (20, 5, 1, '2026-04-16 08:00:00', '2026-04-16 08:30:00', 1);
INSERT INTO `reservation` VALUES (21, 1, 1, '2026-04-22 11:00:00', '2026-04-22 11:30:00', 1);
INSERT INTO `reservation` VALUES (22, 1, 1, '2026-04-22 11:30:00', '2026-04-22 12:00:00', 1);
INSERT INTO `reservation` VALUES (23, 1, 1, '2026-04-23 10:00:00', '2026-04-23 10:30:00', 1);

-- ----------------------------
-- Table structure for seat
-- ----------------------------
DROP TABLE IF EXISTS `seat`;
CREATE TABLE `seat`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `room_id` bigint NOT NULL,
  `seat_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of seat
-- ----------------------------
INSERT INTO `seat` VALUES (1, 1, 'A01');
INSERT INTO `seat` VALUES (2, 1, 'A02');
INSERT INTO `seat` VALUES (3, 1, 'A03');
INSERT INTO `seat` VALUES (4, 1, 'A04');
INSERT INTO `seat` VALUES (5, 1, 'A05');
INSERT INTO `seat` VALUES (6, 2, 'B01');
INSERT INTO `seat` VALUES (7, 2, 'B02');
INSERT INTO `seat` VALUES (8, 2, 'B03');
INSERT INTO `seat` VALUES (9, 2, 'B04');
INSERT INTO `seat` VALUES (10, 3, 'C01');
INSERT INTO `seat` VALUES (11, 3, 'C02');
INSERT INTO `seat` VALUES (12, 3, 'C03');
INSERT INTO `seat` VALUES (13, 4, 'D01');
INSERT INTO `seat` VALUES (14, 4, 'D02');

-- ----------------------------
-- Table structure for study_room
-- ----------------------------
DROP TABLE IF EXISTS `study_room`;
CREATE TABLE `study_room`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of study_room
-- ----------------------------
INSERT INTO `study_room` VALUES (1, '一号自习室', '教学楼A座1楼');
INSERT INTO `study_room` VALUES (2, '二号自习室', '教学楼A座2楼');
INSERT INTO `study_room` VALUES (3, '三号自习室', '图书馆1楼');
INSERT INTO `study_room` VALUES (4, '四号自习室', '图书馆2楼');
INSERT INTO `study_room` VALUES (6, '五号自习室', '教学楼A座2楼');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `permission` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `permission`(`permission` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `role_code`(`role_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, 'ROLE_ADMIN', '超级管理员');
INSERT INTO `sys_role` VALUES (2, 'ROLE_MERCHANT', '商家');
INSERT INTO `sys_role` VALUES (3, 'ROLE_USER', '普通用户');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL,
  `menu_id` bigint NOT NULL,
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `merchant_id` bigint NULL DEFAULT 0,
  `type` int NULL DEFAULT NULL COMMENT '1超级管理员 2商家 3普通用户',
  `status` int NULL DEFAULT 1,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (2, 'merchant', '$2a$10$8XndlW7wrHtXU6i1d/voeOvG/dtzH1d1z9XlLG3Ea5Kp3z5Q5g5qe', '商家一号', 1, 2, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (3, 'user', '$2a$10$8XndlW7wrHtXU6i1d/voeOvG/dtzH1d1z9XlLG3Ea5Kp3z5Q5g5qe', '学生用户', 0, 3, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (7, 'admin', '123456', '超级管理员', 0, 1, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (8, 'merchant1', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', '商家管理员', 0, 2, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (9, 'user1', '123456', '普通用户', 0, 3, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (10, '19870683068', '123456', '用户3068', NULL, 1, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (11, '19879683068', 'jZae727K08KaOmKSgOaGzww/XVqGr/PKEgIMkjrcbJI=', '用户3068', NULL, 1, 1, '2026-04-17 11:07:30');
INSERT INTO `sys_user` VALUES (12, '18279656146', '123456', '用户6146', NULL, 1, 1, '2026-04-17 11:14:49');
INSERT INTO `sys_user` VALUES (13, '13619822710', 'jZae727K08KaOmKSgOaGzww/XVqGr/PKEgIMkjrcbJI=', '用户2710', NULL, 1, 1, '2026-04-19 15:29:35');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL,
  `role_id` bigint NOT NULL,
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (3, 3);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `role` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'USER',
  `status` tinyint NULL DEFAULT 1,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'admin', '123456', '13800138000', '', '1', 1, '2026-04-17 11:25:42');
INSERT INTO `user` VALUES (2, 'shop_01', '123456', '13800138001', '', '2', 1, '2026-04-17 11:25:42');
INSERT INTO `user` VALUES (3, 'user_01', '123456', '13800138002', '', '3', 1, '2026-04-17 11:25:42');
INSERT INTO `user` VALUES (4, 'user_02', '123456', '13800138003', '', '3', 0, '2026-04-17 11:25:42');

SET FOREIGN_KEY_CHECKS = 1;
