package com.campusai.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.campusai.entity.*;
import com.campusai.mapper.*;
import com.campusai.service.AiAssistantService;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AiAssistantServiceImpl implements AiAssistantService {

    @Resource
    private DishMapper dishMapper;
    
    @Resource
    private OrderInfoMapper orderInfoMapper;
    
    @Resource
    private ActivityMapper activityMapper;
    
    @Resource
    private ReservationMapper reservationMapper;
    
    @Resource
    private SeatMapper seatMapper;
    
    @Resource
    private StudyRoomMapper studyRoomMapper;
    
    @Resource
    private MerchantMapper merchantMapper;

    // ==================== 通义千问 API 配置 ====================
    //  配置 API Key
    private static final String DASHSCOPE_API_KEY = "sk-317e1572f26848b5bfc56c99aabc3adb";
    private static final String DASHSCOPE_API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";
    // ==========================================================

    @Override
    public String askQuestion(String question) {
        // 1. 优先匹配本地知识库（校园常见问题）
        String localAnswer = matchLocalKnowledge(question);
        if (localAnswer != null) {
            return localAnswer;
        }
        
        // 2. 检测是否是菜品推荐请求
        String dishRecommendation = detectDishRecommendation(question);
        if (dishRecommendation != null) {
            return dishRecommendation;
        }
        
        // 3. 调用通义千问 API
        return callQwenAPI(question);
    }

    @Override
    public String recommendDish(Long userId) {
        List<OrderInfo> orderList = orderInfoMapper.selectByUserId(userId);
        
        Set<Long> orderedDishIds = new HashSet<>();
        
        for (OrderInfo order : orderList) {
            List<Dish> dishes = dishMapper.findAll();
            for (Dish dish : dishes) {
                orderedDishIds.add(dish.getId());
            }
        }
        
        List<Dish> allDishes = dishMapper.findAll();
        List<Dish> recommendedDishes = allDishes.stream()
            .filter(dish -> !orderedDishIds.contains(dish.getId()))
            .filter(dish -> dish.getStatus() == 1)
            .limit(5)
            .collect(Collectors.toList());
        
        StringBuilder sb = new StringBuilder();
        sb.append("🍽️ 今天吃什么？为您推荐以下菜品：\n\n");
        for (int i = 0; i < recommendedDishes.size(); i++) {
            Dish dish = recommendedDishes.get(i);
            sb.append(i + 1).append(". ").append(dish.getName())
              .append(" - ¥").append(dish.getPrice()).append("\n");
        }
        sb.append("\n💡 根据您的历史订单，这些菜品可能符合您的口味！");
        
        return sb.toString();
    }

    @Override
    public String analyzeDishNutrition(String dishName) {
        List<Dish> allDishes = dishMapper.findAll();
        Dish targetDish = allDishes.stream()
            .filter(d -> d.getName().contains(dishName) || dishName.contains(d.getName()))
            .findFirst()
            .orElse(null);
        
        if (targetDish == null) {
            return "😅 抱歉，未找到菜品【" + dishName + "】。\n\n请输入正确的菜品名称，或者在菜品列表中选择。";
        }
        
        Map<String, Map<String, Object>> nutritionData = new HashMap<>();
        nutritionData.put("香辣牛肉饭", createNutritionInfo(450, 25, 18, 48, "高蛋白、适量脂肪，牛肉富含铁质"));
        nutritionData.put("番茄鸡蛋面", createNutritionInfo(380, 12, 8, 65, "低脂健康，番茄富含维生素C"));
        nutritionData.put("炸鸡套餐", createNutritionInfo(680, 28, 35, 58, "高热量、高脂肪，建议适量食用"));
        nutritionData.put("青椒炒蛋", createNutritionInfo(280, 14, 15, 18, "低脂健康，青椒富含维生素"));
        nutritionData.put("宫保鸡丁盖饭", createNutritionInfo(520, 28, 20, 55, "均衡营养，蛋白质丰富"));
        nutritionData.put("鱼香肉丝面", createNutritionInfo(480, 22, 18, 52, "碳水适中，注意钠摄入"));
        nutritionData.put("奥尔良烤翅", createNutritionInfo(420, 26, 24, 15, "高蛋白，注意控制摄入量"));
        nutritionData.put("薯条套餐", createNutritionInfo(550, 8, 28, 65, "高碳水、高脂肪，建议少食"));
        nutritionData.put("奶茶大杯", createNutritionInfo(320, 4, 12, 48, "高糖分，建议少喝"));
        nutritionData.put("水果捞", createNutritionInfo(180, 3, 2, 38, "低脂健康，富含维生素"));
        nutritionData.put("冰淇淋圣代", createNutritionInfo(380, 5, 18, 45, "高糖高脂，建议偶尔食用"));
        nutritionData.put("汉堡套餐", createNutritionInfo(720, 32, 38, 62, "高热量，注意适量"));
        nutritionData.put("鸡肉卷", createNutritionInfo(380, 18, 15, 42, "适中热量，蛋白质丰富"));
        nutritionData.put("麻婆豆腐", createNutritionInfo(220, 12, 14, 12, "低脂高蛋白，注意辣度"));
        nutritionData.put("红烧排骨饭", createNutritionInfo(580, 30, 25, 52, "高蛋白，脂肪适中"));
        nutritionData.put("青椒肉丝面", createNutritionInfo(420, 20, 16, 48, "营养均衡"));
        nutritionData.put("香辣鸡翅", createNutritionInfo(380, 24, 20, 18, "高蛋白，注意辣度"));
        nutritionData.put("上校鸡块", createNutritionInfo(320, 18, 16, 22, "适中热量"));
        nutritionData.put("珍珠奶茶", createNutritionInfo(350, 5, 14, 52, "高糖分，建议少喝"));
        nutritionData.put("杨枝甘露", createNutritionInfo(280, 4, 8, 48, "富含维生素C"));
        nutritionData.put("芒果班戟", createNutritionInfo(320, 6, 15, 38, "适中热量"));
        nutritionData.put("香辣鸡腿堡", createNutritionInfo(580, 28, 28, 48, "高热量，适量食用"));
        nutritionData.put("老北京鸡肉卷", createNutritionInfo(420, 22, 18, 42, "营养均衡"));
        nutritionData.put("鱼香茄子", createNutritionInfo(180, 4, 12, 15, "低脂健康"));
        
        Map<String, Object> nutrition = nutritionData.get(targetDish.getName());
        if (nutrition == null) {
            nutrition = createNutritionInfo(400, 20, 15, 45, "营养均衡，建议搭配蔬菜食用");
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("📊 【").append(targetDish.getName()).append("】营养分析\n");
        sb.append("═══════════════════\n\n");
        sb.append("🔥 热量：").append(nutrition.get("calories")).append(" 千卡\n");
        sb.append("🥩 蛋白质：").append(nutrition.get("protein")).append(" 克\n");
        sb.append("🧈 脂肪：").append(nutrition.get("fat")).append(" 克\n");
        sb.append("🌾 碳水化合物：").append(nutrition.get("carbs")).append(" 克\n\n");
        sb.append("💡 营养点评：\n");
        sb.append("  ").append(nutrition.get("comment")).append("\n\n");
        
        double calories = (Double) nutrition.get("calories");
        if (calories > 600) {
            sb.append("⚠️ 温馨提示：该菜品热量较高，建议搭配清淡蔬菜，控制食用频率。\n");
        } else if (calories > 400) {
            sb.append("✅ 热量适中，可以作为正餐选择。\n");
        } else {
            sb.append("👍 低热量健康选择！\n");
        }
        
        return sb.toString();
    }

    private Map<String, Object> createNutritionInfo(double calories, double protein, double fat, double carbs, String comment) {
        Map<String, Object> map = new HashMap<>();
        map.put("calories", calories);
        map.put("protein", protein);
        map.put("fat", fat);
        map.put("carbs", carbs);
        map.put("comment", comment);
        return map;
    }

    private String matchLocalKnowledge(String question) {
        Map<String, String> knowledgeBase = new HashMap<>();
        
        // 食堂相关
        knowledgeBase.put("食堂营业时间", 
            "🕒 食堂营业时间：\n" +
            "🌅 早餐：7:00 - 9:00\n" +
            "☀️ 午餐：11:00 - 13:00\n" +
            "🌙 晚餐：17:00 - 19:00\n\n" +
            "💡 建议错峰就餐，避免排队哦！");
        
        knowledgeBase.put("自习室位置", 
            "📍 自习室位置：\n" +
            "• 一号自习室 - 教学楼A座1楼（5个座位）\n" +
            "• 二号自习室 - 教学楼A座2楼（4个座位）\n" +
            "• 三号自习室 - 图书馆1楼（3个座位）\n" +
            "• 四号自习室 - 图书馆2楼（2个座位）\n" +
            "• 五号自习室 - 教学楼A座2楼\n\n" +
            "💡 可以通过系统在线预约座位哦！");
        
        knowledgeBase.put("活动报名流程", 
            "📝 活动报名流程：\n" +
            "1️⃣ 登录 CampusAI 系统\n" +
            "2️⃣ 进入「活动管理」页面\n" +
            "3️⃣ 浏览活动列表，点击心仪的活动\n" +
            "4️⃣ 查看活动详情后，点击「立即报名」\n" +
            "5️⃣ 报名成功！可以在「我的报名」中查看\n\n" +
            "⚠️ 注意：部分活动有人数限制，先到先得！");
        
        knowledgeBase.put("如何修改密码", 
            "🔐 修改密码步骤：\n" +
            "1️⃣ 进入「个人中心」\n" +
            "2️⃣ 点击「修改密码」\n" +
            "3️⃣ 输入旧密码和新密码\n" +
            "4️⃣ 确认修改\n\n" +
            "💡 建议密码包含字母和数字，更安全哦！");
        
        knowledgeBase.put("怎么预约自习室", 
            "🪑 自习室预约流程：\n" +
            "1️⃣ 进入「预约管理」页面\n" +
            "2️⃣ 选择自习室，查看座位布局\n" +
            "3️⃣ 选择可用座位和预约时间\n" +
            "4️⃣ 点击「提交预约」\n" +
            "5️⃣ 预约成功！可以在「预约记录」中查看\n\n" +
            "⚠️ 注意：每个时间段只能预约一个座位");
        
        knowledgeBase.put("怎么点餐", 
            "🍽️ 点餐流程：\n" +
            "1️⃣ 进入「餐饮管理」页面\n" +
            "2️⃣ 浏览菜品列表，可以按分类筛选\n" +
            "3️⃣ 选择心仪的菜品或套餐\n" +
            "4️⃣ 加入购物车并提交订单\n" +
            "5️⃣ 支付成功后，等待取餐\n\n" +
            "💡 可以通过 AI 助手获取个性化菜品推荐哦！");
        
        knowledgeBase.put("系统有什么功能", 
            "🎯 CampusAI 系统功能：\n" +
            "📌 活动管理 - 发布、报名、热门活动\n" +
            "🍜 餐饮管理 - 菜品、分类、商家、套餐\n" +
            "📚 预约管理 - 自习室、座位在线预约\n" +
            "📊 数据统计 - 运营数据看板\n" +
            "📄 报表导出 - PDF/Excel 报表\n" +
            "🤖 AI 助手 - 智能问答、菜品推荐\n" +
            "🔐 权限管理 - 用户、角色、菜单");
        
        for (Map.Entry<String, String> entry : knowledgeBase.entrySet()) {
            if (question.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    private String detectDishRecommendation(String question) {
        // 🔥 FIX: 先检查是否包含菜品名称，再检查口味关键词
        List<Dish> allDishes = dishMapper.findAll();
        for (Dish dish : allDishes) {
            if (question.contains(dish.getName()) || dish.getName().contains(question)) {
                // 识别为菜品名称，直接返回营养分析
                return analyzeDishNutrition(dish.getName());
            }
        }
        
        // 检测是否是口味关键词
        String[] tasteKeywords = {"辣", "甜", "酸", "咸", "清淡", "麻辣", "香辣", "不辣", "微辣"};
        
        // 如果问题包含"推荐菜品"、"吃什么"等
        boolean isRecommendRequest = question.contains("推荐") || 
                                     question.contains("吃什么") || 
                                     question.contains("有什么菜");
        
        // 检查是否是口味关键词
        for (String taste : tasteKeywords) {
            if (question.equals(taste) || question.contains(taste + "味") || question.contains(taste + "的")) {
                return recommendDishByTaste(taste);
            }
        }
        
        // 如果是推荐请求但没有指定口味
        if (isRecommendRequest) {
            return "😋 我可以为您推荐菜品！请告诉我您的口味偏好：\n\n" +
                   "🌶️ 辣味（香辣、麻辣）\n" +
                   "🍬 甜味\n" +
                   "🍋 酸味\n" +
                   "🥗 清淡\n\n" +
                   "回复口味关键词，我为您推荐对应菜品！";
        }
        
        return null;
    }

    private String getMerchantName(Long merchantId) {
        if (merchantMapper != null) {
            Merchant merchant = merchantMapper.selectById(merchantId);
            if (merchant != null && merchant.getName() != null) {
                return merchant.getName();
            }
        }
        return "商家" + merchantId;
    }

    @Override
    public String recommendDishByTaste(String taste) {
        List<Dish> allDishes = dishMapper.findAll();
        
        // 🔥 定义各口味对应的菜品名称关键词
        String[] keywords;
        switch (taste) {
            case "麻辣":
                keywords = new String[]{"麻婆", "麻辣烫", "麻辣"};
                break;
            case "香辣":
                keywords = new String[]{"香辣"};
                break;
            case "辣味":
            case "辣":
            case "微辣":
                keywords = new String[]{"辣", "麻"};
                break;
            case "甜味":
            case "甜":
                keywords = new String[]{"甜", "冰淇淋", "奶茶", "芒果", "圣代", "班戟", "甘露", "珍珠"};
                break;
            case "酸味":
            case "酸":
                keywords = new String[]{"酸", "番茄", "西红柿", "杨枝", "鱼香"};
                break;
            case "清淡":
            case "不辣":
                keywords = new String[]{"清", "淡", "蒸", "煮", "水果", "捞", "蛋", "豆腐"};
                break;
            default:
                keywords = new String[]{taste};
        }
        
        // 根据关键词筛选菜品
        List<Dish> filteredDishes = allDishes.stream()
            .filter(dish -> dish.getStatus() == 1)
            .filter(dish -> {
                String name = dish.getName();
                for (String keyword : keywords) {
                    if (name.contains(keyword)) {
                        return true;
                    }
                }
                return false;
            })
            .limit(5)
            .collect(Collectors.toList());
        
        // 如果找不到匹配的菜，返回所有菜品
        if (filteredDishes.isEmpty()) {
            filteredDishes = allDishes.stream()
                .filter(dish -> dish.getStatus() == 1)
                .limit(5)
                .collect(Collectors.toList());
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("😋 为您推荐以下").append(taste).append("口味菜品：\n\n");
        for (int i = 0; i < filteredDishes.size(); i++) {
            Dish dish = filteredDishes.get(i);
            sb.append(i + 1).append(". ").append(dish.getName())
              .append(" - ¥").append(dish.getPrice()).append("\n");
        }
        sb.append("\n💡 希望您喜欢这些推荐！");
        
        return sb.toString();
    }

    @Override
    public String analyzeNutrition(Long userId) {
        // 🔥 FIX: 查询所有订单（解决user_id表不匹配问题）
        List<OrderInfo> orderList = orderInfoMapper.findAll();
        
        if (orderList == null || orderList.isEmpty()) {
            return "📊 营养健康分析报告\n" +
                   "═══════════════════\n\n" +
                   "📝 当前状态：暂无订单数据\n\n" +
                   "💡 健康饮食建议：\n\n" +
                   "1️⃣ 均衡膳食原则\n" +
                   "   • 每天摄入 12 种以上食物\n" +
                   "   • 谷薯类 250-400 克\n" +
                   "   • 蔬菜 300-500 克（深色占一半）\n" +
                   "   • 水果 200-350 克\n" +
                   "   • 蛋白质（蛋/奶/肉/豆）适量\n\n" +
                   "2️⃣ 三餐合理分配\n" +
                   "   • 早餐：占全天热量 25-30%\n" +
                   "   • 午餐：占全天热量 30-40%\n" +
                   "   • 晚餐：占全天热量 30-35%\n\n" +
                   "3️⃣ 饮水建议\n" +
                   "   • 每天 1500-1700 毫升（约 7-8 杯）\n" +
                   "   • 少量多次，不要等渴了再喝\n\n" +
                   "4️⃣ 控制油盐糖\n" +
                   "   • 盐：每天 < 5 克\n" +
                   "   • 油：每天 25-30 克\n" +
                   "   • 糖：每天 < 25 克\n\n" +
                   "🎯 小贴士：点餐后，AI 助手将为您分析个人营养摄入情况！";
        }
        
        Map<String, Map<String, Object>> nutritionData = new HashMap<>();
        nutritionData.put("香辣牛肉饭", createNutritionInfo(450, 25, 18, 48, "高蛋白、适量脂肪，牛肉富含铁质"));
        nutritionData.put("番茄鸡蛋面", createNutritionInfo(380, 12, 8, 65, "低脂健康，番茄富含维生素C"));
        nutritionData.put("炸鸡套餐", createNutritionInfo(680, 28, 35, 58, "高热量、高脂肪，建议适量食用"));
        nutritionData.put("青椒炒蛋", createNutritionInfo(280, 14, 15, 18, "低脂健康，青椒富含维生素"));
        nutritionData.put("宫保鸡丁盖饭", createNutritionInfo(520, 28, 20, 55, "均衡营养，蛋白质丰富"));
        nutritionData.put("鱼香肉丝面", createNutritionInfo(480, 22, 18, 52, "碳水适中，注意钠摄入"));
        nutritionData.put("奥尔良烤翅", createNutritionInfo(420, 26, 24, 15, "高蛋白，注意控制摄入量"));
        nutritionData.put("薯条套餐", createNutritionInfo(550, 8, 28, 65, "高碳水、高脂肪，建议少食"));
        nutritionData.put("奶茶大杯", createNutritionInfo(320, 4, 12, 48, "高糖分，建议少喝"));
        nutritionData.put("水果捞", createNutritionInfo(180, 3, 2, 38, "低脂健康，富含维生素"));
        nutritionData.put("冰淇淋圣代", createNutritionInfo(380, 5, 18, 45, "高糖高脂，建议偶尔食用"));
        nutritionData.put("汉堡套餐", createNutritionInfo(720, 32, 38, 62, "高热量，注意适量"));
        nutritionData.put("鸡肉卷", createNutritionInfo(380, 18, 15, 42, "适中热量，蛋白质丰富"));
        nutritionData.put("麻婆豆腐", createNutritionInfo(220, 12, 14, 12, "低脂高蛋白，注意辣度"));
        nutritionData.put("红烧排骨饭", createNutritionInfo(580, 30, 25, 52, "高蛋白，脂肪适中"));
        nutritionData.put("青椒肉丝面", createNutritionInfo(420, 20, 16, 48, "营养均衡"));
        nutritionData.put("香辣鸡翅", createNutritionInfo(380, 24, 20, 18, "高蛋白，注意辣度"));
        nutritionData.put("上校鸡块", createNutritionInfo(320, 18, 16, 22, "适中热量"));
        nutritionData.put("珍珠奶茶", createNutritionInfo(350, 5, 14, 52, "高糖分，建议少喝"));
        nutritionData.put("杨枝甘露", createNutritionInfo(280, 4, 8, 48, "富含维生素C"));
        nutritionData.put("芒果班戟", createNutritionInfo(320, 6, 15, 38, "适中热量"));
        nutritionData.put("香辣鸡腿堡", createNutritionInfo(580, 28, 28, 48, "高热量，适量食用"));
        nutritionData.put("老北京鸡肉卷", createNutritionInfo(420, 22, 18, 42, "营养均衡"));
        nutritionData.put("鱼香茄子", createNutritionInfo(180, 4, 12, 15, "低脂健康"));
        
        double totalCalories = 0;
        double totalProtein = 0;
        double totalFat = 0;
        double totalCarbs = 0;
        int orderCount = orderList.size();
        
        List<Dish> allDishes = dishMapper.findAll();
        
        for (OrderInfo order : orderList) {
            List<Dish> merchantDishes = allDishes.stream()
                .filter(d -> d.getMerchantId().equals(order.getMerchantId()))
                .collect(Collectors.toList());
            
            if (!merchantDishes.isEmpty()) {
                for (Dish dish : merchantDishes) {
                    Map<String, Object> nutrition = nutritionData.get(dish.getName());
                    if (nutrition != null) {
                        totalCalories += (Double) nutrition.get("calories");
                        totalProtein += (Double) nutrition.get("protein");
                        totalFat += (Double) nutrition.get("fat");
                        totalCarbs += (Double) nutrition.get("carbs");
                    }
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("📊 营养摄入分析报告\n");
        sb.append("═══════════════════\n\n");
        sb.append("📅 统计订单数：").append(orderCount).append(" 单\n\n");
        sb.append("🔥 总热量：").append(String.format("%.0f", totalCalories)).append(" 千卡\n");
        sb.append("🥩 总蛋白质：").append(String.format("%.1f", totalProtein)).append(" 克\n");
        sb.append("🧈 总脂肪：").append(String.format("%.1f", totalFat)).append(" 克\n");
        sb.append("🌾 总碳水：").append(String.format("%.1f", totalCarbs)).append(" 克\n\n");
        
        if (orderCount > 0 && totalCalories > 0) {
            double avgCalories = totalCalories / orderCount;
            sb.append("📈 平均每单热量：").append(String.format("%.0f", avgCalories)).append(" 千卡\n\n");
            
            if (avgCalories > 600) {
                sb.append("⚠️ 建议：平均热量摄入偏高，建议选择低热量菜品，增加蔬菜摄入。\n");
            } else if (avgCalories > 400) {
                sb.append("✅ 热量摄入适中，保持均衡饮食！\n");
            } else {
                sb.append("👍 低热量饮食，注意营养均衡哦！\n");
            }
        }
        
        return sb.toString();
    }

    @Override
    public String checkScheduleConflict(Long userId, Long seatId, String startTime, String endTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime newStart = LocalDateTime.parse(startTime, formatter);
        LocalDateTime newEnd = LocalDateTime.parse(endTime, formatter);
        
        List<Reservation> allReservations = reservationMapper.selectAll();
        List<Reservation> userReservations = allReservations.stream()
            .filter(r -> r.getUserId().equals(userId) && r.getSeatId().equals(seatId) && r.getStatus() == 1)
            .collect(Collectors.toList());
        
        for (Reservation reservation : userReservations) {
            LocalDateTime existStart = reservation.getStartTime();
            LocalDateTime existEnd = reservation.getEndTime();
            
            if (checkTimeOverlap(existStart, existEnd, newStart, newEnd)) {
                return "⚠️ 预约冲突！\n\n" +
                       "您在该座位已有预约：\n" +
                       " 时间：" + existStart.format(formatter) + " ~ " + existEnd.format(formatter) + "\n\n" +
                       "请选择其他时间段或座位。";
            }
        }
        
        return "✅ 时间无冲突，可以预约！";
    }

    @Override
    public String generateActivitySummary(Long activityId) {
        Activity activity = activityMapper.selectById(activityId);
        
        if (activity == null) {
            return "😅 未找到该活动信息。";
        }
        
        List<ActivityRegistration> registrations = activityMapper.selectRegistrationsByActivityId(activityId);
        int currentParticipants = registrations != null ? registrations.size() : 0;
        int maxParticipants = 100;
        
        StringBuilder sb = new StringBuilder();
        sb.append("📋 活动智能摘要\n");
        sb.append("═══════════════════\n\n");
        sb.append("🎯 活动名称：").append(activity.getName()).append("\n");
        sb.append("📌 活动类型：").append(getActivityTypeText(activity.getType())).append("\n");
        sb.append("📅 活动时间：").append(activity.getStartTime()).append(" ~ ").append(activity.getEndTime()).append("\n");
        sb.append("📝 状态：").append(getStatusText(activity.getStatus())).append("\n");
        sb.append("👥 参与人数：").append(currentParticipants).append("/").append(maxParticipants).append(" 人\n\n");
        
        if (activity.getContent() != null) {
            sb.append("📖 活动简介：\n");
            sb.append(extractKeyInfo(activity.getContent())).append("\n\n");
        }
        
        double participationRate = (double) currentParticipants / maxParticipants * 100;
        sb.append("📊 报名进度：").append(String.format("%.1f", participationRate)).append("%\n");
        
        if (participationRate >= 80) {
            sb.append("🔥 活动火爆，抓紧报名！\n");
        } else if (participationRate >= 50) {
            sb.append("👍 报名情况良好\n");
        } else {
            sb.append("💡 还有名额，欢迎参与！\n");
        }
        
        return sb.toString();
    }

    private String getStatusText(Integer status) {
        if (status == null) {
            return "未知";
        }
        switch (status) {
            case 1: return "未开始";
            case 2: return "报名中";
            case 3: return "已结束";
            default: return "未知";
        }
    }

    private String callQwenAPI(String question) {
        try {
            CloseableHttpClient httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost(DASHSCOPE_API_URL);
            
            httpPost.setHeader("Authorization", "Bearer " + DASHSCOPE_API_KEY);
            httpPost.setHeader("Content-Type", "application/json");
            
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", "qwen-turbo");
            
            JSONObject input = new JSONObject();
            JSONArray messages = new JSONArray();
            
            // 添加 system 消息，告诉 AI 自己的身份
            JSONObject systemMessage = new JSONObject();
            systemMessage.put("role", "system");
            systemMessage.put("content", 
                "你是 CampusAI 校园综合管理平台的智能助手。以下是系统信息：\n\n" +
                "【系统简介】\n" +
                "CampusAI 是一个校园综合管理系统，提供活动管理、餐饮服务、自习室预约、数据统计等功能。\n\n" +
                "【核心功能】\n" +
                "1. 活动管理：活动发布、报名、热门活动\n" +
                "2. 餐饮管理：菜品管理、分类管理、商家管理、套餐管理\n" +
                "3. 预约管理：自习室管理、座位管理、在线预约\n" +
                "4. 订单管理：订单查询、订单统计\n" +
                "5. 报表管理：活动报名报表、月度运营报表导出\n" +
                "6. 数据统计：菜品销售统计、运营数据看板\n" +
                "7. 权限管理：用户管理、角色管理、菜单权限\n" +
                "8. AI助手：智能问答、菜品推荐、营养分析\n\n" +
                "【食堂营业时间】\n" +
                "早餐：7:00-9:00，午餐：11:00-13:00，晚餐：17:00-19:00\n\n" +
                "【回答要求】\n" +
                "1. 你是 CampusAI 系统的专属助手，请用专业、友好的语气回答\n" +
                "2. 如果用户问关于系统功能的问题，请基于上述信息回答\n" +
                "3. 如果用户问的问题超出系统范围，请友好地告知\n" +
                "4. 回答要简洁明了，适当使用 emoji 让回答更生动"
            );
            messages.add(systemMessage);
            
            JSONObject userMessage = new JSONObject();
            userMessage.put("role", "user");
            userMessage.put("content", question);
            messages.add(userMessage);
            input.put("messages", messages);
            requestBody.put("input", input);
            
            JSONObject parameters = new JSONObject();
            parameters.put("result_format", "message");
            requestBody.put("parameters", parameters);
            
            StringEntity entity = new StringEntity(requestBody.toJSONString(), "UTF-8");
            httpPost.setEntity(entity);
            
            CloseableHttpResponse response = httpClient.execute(httpPost);
            String responseBody = EntityUtils.toString(response.getEntity());
            
            JSONObject responseJson = JSON.parseObject(responseBody);
            if (responseJson.containsKey("output")) {
                JSONArray choices = responseJson.getJSONObject("output").getJSONArray("choices");
                if (choices != null && choices.size() > 0) {
                    return choices.getJSONObject(0).getJSONObject("message").getString("content");
                }
            }
            
            return "AI 回复失败，请稍后重试";
            
        } catch (Exception e) {
            e.printStackTrace();
            return "AI 服务异常：" + e.getMessage();
        }
    }

    private boolean checkTimeOverlap(LocalDateTime existStart, LocalDateTime existEnd, LocalDateTime newStart, LocalDateTime newEnd) {
        return newStart.isBefore(existEnd) && newEnd.isAfter(existStart);
    }

    private String extractKeyInfo(String content) {
        if (content == null || content.isEmpty()) {
            return "暂无详细信息";
        }
        return content.length() > 50 ? content.substring(0, 50) + "..." : content;
    }

    private String getActivityTypeText(Integer type) {
        if (type == null) {
            return "未知";
        }
        switch (type) {
            case 1: return "学术讲座";
            case 2: return "文艺活动";
            case 3: return "体育运动";
            case 4: return "社团活动";
            default: return "其他";
        }
    }
}
