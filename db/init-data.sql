-- ============================================================
-- 智能家庭点菜系统 (SHOS) - 初始数据
-- ============================================================

USE `shos`;

-- -----------------------------------------------------------
-- 菜品分类初始数据
-- -----------------------------------------------------------
INSERT INTO `t_dish_category` (`category_name`, `cover_url`) VALUES
('家常菜', 'https://cdn.example.com/category/home_cooking.jpg'),
('快手简餐', 'https://cdn.example.com/category/quick_meal.jpg'),
('汤品', 'https://cdn.example.com/category/soup.jpg'),
('素食', 'https://cdn.example.com/category/vegetarian.jpg'),
('儿童餐', 'https://cdn.example.com/category/kids_meal.jpg'),
('养生餐', 'https://cdn.example.com/category/healthy.jpg');

-- -----------------------------------------------------------
-- 菜品初始数据
-- -----------------------------------------------------------
INSERT INTO `t_dish` (`category_id`, `dish_name`, `dish_img`, `cook_time`, `difficulty`, `base_material`, `suitable_group`) VALUES
(1, '红烧肉', 'https://cdn.example.com/dish/101.jpg', '45分钟', '中等', '五花肉500g、姜、葱、冰糖、八角、生抽、老抽、料酒', '老少咸宜，高血脂人群适量食用'),
(1, '番茄炒蛋', 'https://cdn.example.com/dish/102.jpg', '15分钟', '简单', '番茄2个、鸡蛋3个、葱、盐、糖', '老少咸宜'),
(1, '宫保鸡丁', 'https://cdn.example.com/dish/103.jpg', '20分钟', '中等', '鸡胸肉300g、花生米、干辣椒、花椒、葱姜蒜、生抽、醋、糖', '老少咸宜，花生过敏者慎食'),
(1, '麻婆豆腐', 'https://cdn.example.com/dish/104.jpg', '15分钟', '简单', '嫩豆腐1块、猪肉末100g、豆瓣酱、花椒粉、葱花', '老少咸宜'),
(1, '鱼香肉丝', 'https://cdn.example.com/dish/105.jpg', '20分钟', '中等', '猪里脊200g、木耳、胡萝卜、青椒、泡椒、葱姜蒜', '老少咸宜'),
(2, '蛋炒饭', 'https://cdn.example.com/dish/201.jpg', '10分钟', '简单', '隔夜米饭、鸡蛋2个、葱花、盐', '老少咸宜'),
(2, '拌面', 'https://cdn.example.com/dish/202.jpg', '15分钟', '简单', '面条200g、芝麻酱、生抽、醋、黄瓜丝、花生碎', '花生过敏者去花生'),
(3, '冬瓜排骨汤', 'https://cdn.example.com/dish/301.jpg', '60分钟', '简单', '排骨500g、冬瓜300g、姜、葱、枸杞', '清淡滋补，清热解暑'),
(3, '番茄蛋花汤', 'https://cdn.example.com/dish/302.jpg', '15分钟', '简单', '番茄2个、鸡蛋2个、葱花、盐', '老少咸宜'),
(4, '蒜蓉西兰花', 'https://cdn.example.com/dish/401.jpg', '10分钟', '简单', '西兰花1棵、蒜末、盐、生抽', '素食者适用，富含维生素'),
(4, '清炒时蔬', 'https://cdn.example.com/dish/402.jpg', '8分钟', '简单', '时令蔬菜、蒜末、盐', '素食者适用'),
(5, '虾仁蒸蛋', 'https://cdn.example.com/dish/501.jpg', '15分钟', '简单', '鸡蛋2个、虾仁50g、盐、香油', '适合儿童，虾过敏者慎食'),
(6, '清蒸鲈鱼', 'https://cdn.example.com/dish/601.jpg', '20分钟', '中等', '鲈鱼1条(约500g)、葱姜、蒸鱼豉油、料酒', '清淡高蛋白，适合全家人');
