================================================================================
                        CampusAI 校园综合管理系统
================================================================================

【项目简介】
CampusAI 是一个基于 Java EE 技术栈的校园综合管理系统，旨在为校园用户提供
活动管理、餐饮服务、自习室预约、数据统计等一站式服务。系统采用经典的分层
架构设计，包含公共模块、服务层模块和 Web 层模块，具备良好的可扩展性和
可维护性。

【系统架构】
┌─────────────────────────────────────────────────————┐
│                   前端展示层                          │
│  (HTML + CSS + JavaScript + Vue/Axios + FreeMarker) │
└─────────────────────────────────────────────────————┘
                        ↓
┌─────────────────────────────────────────────────┐
│                   控制器层                        │
│              (Spring MVC Controller)            │
└─────────────────────────────────────────────────┘
                        ↓
─────────────────────────────────────────────────┐
│                   业务逻辑层                     │
│              (Service + Impl)                  │
└────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────┐
│                   数据访问层                      │
│          (MyBatis Mapper + XML)                 │
└─────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────┐
│                   数据存储层                      │
│            (MySQL + Redis + Zookeeper)          │
└─────────────────────────────────────────────────┘

【技术栈】
┌─────────────────┬────────────────────────────┐
│ 类别             │ 技术框架                     │
─────────────────┼────────────────────────────—┤
│ 核心框架         │ Spring 5.3.20               │
│ Web 框架         │ Spring MVC                 │
│ 安全框架         │ Spring Security 5.7.3       │
│ 持久层框架       │ MyBatis 3.5.9 + MyBatis-Spring 2.0.7 │
│ 数据库           │ MySQL 8.0.28                │
│ 连接池           │ Druid 1.2.16                │
│ 分页插件         │ PageHelper 5.3.2            │
│ 缓存中间件       │ Redis + Jedis 3.8.0/2.9.0   │
│ 权限认证         │ JWT (jjwt 0.9.1)            │
│ 模板引擎         │ FreeMarker 2.3.31           │
│ 报表引擎         │ JasperReports 6.20.0        │
│ PDF 导出         │ iText 2.1.7 (com.lowagie)   │
│ Excel 处理       │ Apache POI 4.1.2            │
│ JSON 解析        │ Jackson 2.13.4 + FastJSON 1.2.83 │
│ HTTP 客户端      │ Apache HttpClient 4.5.13    │
│ AI 集成          │ 通义千问 API                 │
│ 构建工具         │ Maven                       │
│ 开发语言         │ Java 8                      │
│ Web 服务器       │ Tomcat 8+                   │
│ 分布式协调       │ Zookeeper 3.6.3             │
│ 代码简化         │ Lombok 1.18.24              │
└─────────────────┴────────────────────────────┘

【项目结构】
campusai-parent/                              # 父工程（聚合模块）
├── pom.xml                                   # Maven 依赖管理（统一版本）
│
├── campusai-common/                          # 公共模块（jar）
│   ├── pom.xml
│   └── src/main/java/com/campusai/common/
│       ├── JwtUtils.java                     # JWT 工具类
│       ├── PageResult.java                   # 分页结果封装
│       ├── RedisKeyConstant.java             # Redis 键名常量
│       └── Result.java                       # 统一响应结果封装
│
── campusai-service/                         # 服务层模块（jar）
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/campusai/
│       │   ├── entity/                       # 实体类（18个）
│       │   │   ├── Activity.java             # 活动实体
│       │   │   ├── ActivityRegistration.java # 活动报名实体
│       │   │   ├── ActivityRegistrationReport.java  # 活动报名报表实体
│       │   │   ├── ActivityRegistrationVO.java      # 活动报名视图对象
│       │   │   ├── Dish.java                 # 菜品实体
│       │   │   ├── DishCategory.java         # 菜品分类实体
│       │   │   ├── DishStat.java             # 菜品统计实体
│       │   │   ├── Merchant.java             # 商家实体
│       │   │   ├── MonthlyOperationReport.java      # 月度运营报表实体
│       │   │   ├── OrderInfo.java            # 订单实体
│       │   │   ├── Package.java              # 套餐实体
│       │   │   ├── PackageDish.java          # 套餐菜品关联实体
│       │   │   ├── Reservation.java          # 预约实体
│       │   │   ├── Seat.java                 # 座位实体
│       │   │   ├── StudyRoom.java            # 自习室实体
│       │   │   ├── SysMenu.java              # 系统菜单实体
│       │   │   ├── SysRole.java              # 系统角色实体
│       │   │   └── SysUser.java              # 系统用户实体
│       │   ├── mapper/                       # MyBatis Mapper 接口（19个）
│       │   │   ├── ActivityMapper.java
│       │   │   ├── ActivityRegistrationMapper.java
│       │   │   ├── DishCategoryMapper.java
│       │   │   ├── DishMapper.java
│       │   │   ├── DishStatMapper.java
│       │   │   ├── MerchantMapper.java
│       │   │   ├── OrderInfoMapper.java
│       │   │   ├── PackageMapper.java
│       │   │   ├── ReportMapper.java
│       │   │   ├── ReservationMapper.java
│       │   │   ├── SeatMapper.java
│       │   │   ├── StatMapper.java
│       │   │   ├── StudyRoomMapper.java
│       │   │   ├── SysMenuMapper.java
│       │   │   ├── SysRoleMapper.java
│       │   │   ├── SysUserMapper.java
│       │   │   └── SysUserRoleMapper.java
│       │   ├── service/                      # 业务接口（17个）
│       │   │   ├── ActivityService.java
│       │   │   ├── AiAssistantService.java
│       │   │   ├── DishCategoryService.java
│       │   │   ├── DishService.java
│       │   │   ├── DishStatService.java
│       │   │   ├── MerchantService.java
│       │   │   ├── OrderInfoService.java
│       │   │   ├── PackageService.java
│       │   │   ├── ReportService.java
│       │   │   ├── ReservationService.java
│       │   │   ├── SeatService.java
│       │   │   ├── SmsService.java
│       │   │   ├── StatService.java
│       │   │   ├── StudyRoomService.java
│       │   │   ├── SysMenuService.java
│       │   │   ├── SysRoleService.java
│       │   │   ── SysUserService.java
│       │   └── util/                         # 工具类
│       ── resources/
│           ├── application.yml               # 应用配置
│           ├── jdbc.properties               # 数据库连接配置
│           ├── mybatis-config.xml            # MyBatis 配置
│           ├── spring.xml                    # Spring 核心配置
│           ├── mapper/                       # MyBatis Mapper XML
│           └── templates/                    # FreeMarker 模板
│
└── campusai-web/                             # Web 层模块（war）
    ├── pom.xml
    └── src/main/
        ├── java/com/campusai/
        │   ├── annotation/                   # 自定义注解
        │   ├── common/                       # Web 公共类（拦截器等）
        │   ├── config/                       # 配置类
        │   └── controller/                   # 控制器（16个）
        ├── resources/
        │   ├── springmvc.xml                 # Spring MVC 配置
        │   └── freemarker.propertie          # FreeMarker 配置
        ── webapp/
            ├── WEB-INF/web.xml               # Web 部署描述符
            ├── index.html                    # 系统首页
            ├── login.html                    # 账号密码登录页
            ├── sms-login.html                # 短信验证码登录页
            ├── activity.html                 # 活动管理页
            ├── activity-detail.html          # 活动详情页
            ├── activity-registrations.html   # 活动报名页
            ├── my-registrations.html         # 我的报名页
            ├── hot-activity.html             # 热门活动页
            ├── dish.html                     # 菜品管理页
            ├── category.html                 # 分类管理页
            ├── merchant.html                 # 商家管理页
            ├── package.html                  # 套餐管理页
            ├── order.html                    # 订单管理页
            ├── reservation.html              # 预约管理页
            ├── reservation-record.html       # 预约记录页
            ├── seat-manage.html              # 座位管理页
            ├── studyroom.html                # 自习室管理页
            ├── stat.html                     # 数据统计页
            ├── stat-dashboard.html           # 数据看板页
            ├── report-export.html            # 报表导出页
            ├── ai-assistant.html             # AI 助手页
            ├── images/                       # 静态图片资源
            └── upload/                       # 文件上传目录

【功能模块详解】

1. 用户认证模块
   ├── 账号密码登录
   ├── 短信验证码登录（集成短信服务 + Redis 防刷机制）
   ├── JWT Token 认证
   ├── 权限拦截器（PermissionInterceptor）
   └── 用户登出

2. 活动管理模块
   ├── 活动发布与管理
   ├── 活动报名与取消
   ├── 我的报名记录
   ├── 热门活动展示
   ├── 活动状态自动更新（定时任务）
   ── 活动图片自动清理（定时任务）

3. 餐饮管理模块
   ├── 菜品管理（增删改查、上下架）
   ├── 菜品分类管理
   ├── 商家管理
   ├── 套餐管理（含套餐菜品关联）
   └── 菜品图片上传

4. 预约管理模块
   ├── 自习室管理
   ├── 座位管理（可视化布局）
   ├── 在线预约
   ├── 预约记录查询
   └── 预约取消

5. 订单管理模块
   ├── 订单查询
   ├── 订单统计
   └── 订单详情

6. 报表管理模块
   ├── 活动报名报表导出（PDF 格式）
   ├── 月度运营报表导出
   ├── 报表数据查询
   └── JasperReports 模板渲染

7. 数据统计模块
   ├── 菜品销售统计
   ├── 运营数据看板
   ├── 数据可视化展示
   ── 统计图表生成

8. 权限管理模块
   ├── 用户管理
   ├── 角色管理
   ├── 菜单权限管理
   └── 用户角色关联

9. AI 助手模块
   ├── 集成通义千问大模型（qwen-turbo）
   ├── 智能问答系统
   │   ├── 三层处理机制：本地知识库 → 菜品识别 → AI API
   │   ├── 校园常见问题解答（食堂时间、自习室位置等）
   │   └── 系统功能介绍与操作指引
   ├── 菜品智能推荐
   │   ├── 基于用户历史订单推荐
   │   └── 按口味偏好推荐（辣/甜/酸/清淡等）
   ├── 营养健康分析
   │   ├── 个人营养摄入统计报告
   │   └── 单菜品营养成分查询（24+菜品数据库）
   ├── 排课冲突检测
   │   └── 自习室预约时间冲突检查
   ├── 活动智能摘要
   │   └── 自动生成活动简介与报名进度分析
   └── AI 对话交互
       ├── System 角色身份设定
       ├── 多轮对话支持
       └── Emoji 增强回答可读性

10. 系统功能
    ├── 文件上传（图片、文档）
    ├── 图片映射访问
    ├── Redis 缓存支持
    ├── Zookeeper 分布式协调
    └── 定时任务调度

【AI助手核心功能详解】

■ 智能问答架构（三层处理机制）

第一层：本地知识库匹配
├── 食堂营业时间查询
├── 自习室位置信息
├── 活动报名流程指引
├── 密码修改步骤
├── 自习室预约流程
├── 点餐操作指南
└── 系统功能总览

第二层：菜品智能识别
├── 菜品名称自动识别 → 触发营养分析
├── 口味关键词检测（辣/甜/酸/清淡/麻辣/香辣等）
└── 推荐请求识别（"推荐菜品"/"吃什么"/"有什么菜"）

第三层：通义千问 API 调用
├── 模型：qwen-turbo
├── System 角色：CampusAI 专属助手身份设定
├── 上下文：系统功能、营业时间等背景信息
└── 回答风格：专业友好 + Emoji 表情增强

■ 菜品推荐功能

1. 个性化推荐（/ai/recommend-dish）
   ├── 基于用户历史订单分析
   ├── 过滤已点菜品
   ├── 推荐5款未尝试菜品
   └── 显示价格和推荐理由

2. 口味推荐（/ai/recommend-by-taste）
   ├── 支持的口味类型：
   │   ├── 辣味：辣/微辣/香辣/麻辣
   │   ├── 甜味：甜/冰淇淋/奶茶/芒果等
   │   ├── 酸味：酸/番茄/鱼香等
   │   └── 清淡：清淡/不辣/蒸/煮/水果等
   ├── 关键词匹配算法
   ├── 最多返回5款菜品
   └── 无匹配时返回热门菜品

■ 营养分析功能

1. 单菜品营养分析（/ai/nutrition-dish）
   ├── 营养数据库覆盖24+菜品
   ├── 详细营养指标：
   │   ├── 🔥 热量（千卡）
   │   ├── 🥩 蛋白质（克）
   │   ├── 🧈 脂肪（克）
   │   └── 🌾 碳水化合物（克）
   ├── 营养点评与建议
   └── 热量等级提示（高/中/低）

2. 个人营养报告（/ai/nutrition-analysis）
   ├── 统计所有订单数据
   ├── 计算总营养摄入量
   ├── 平均每单热量分析
   ├── 健康饮食建议
   └── 个性化改善方案

■ 其他AI功能

1. 排课冲突检测（/ai/check-conflict）
   ├── 检查用户指定座位的时间冲突
   ├── 时间重叠算法判断
   └── 返回冲突详情或确认信息

2. 活动智能摘要（/ai/activity-summary/{id}）
   ├── 提取活动关键信息
   ├── 计算报名进度百分比
   ├── 生成简洁的活动简介
   └── 提供报名建议（火爆/良好/可选）

■ 技术实现细节

1. 通义千问 API 配置
   ├── API Key：在代码中配置（生产环境建议使用配置文件）
   ├── API URL：https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation
   ├── 模型版本：qwen-turbo
   ├── 请求格式：JSON
   └── 响应解析：FastJSON

2. 营养数据结构
   ├── 存储方式：HashMap<String, Map<String, Object>>
   ├── 字段设计：calories/protein/fat/carbs/comment
   ├── 扩展性：易于添加新菜品
   └── 默认值：未知菜品返回通用营养信息

3. 口味匹配算法
   ├── 关键词数组映射
   ├── Switch-case 分类处理
   ├── Stream API 过滤筛选
   └── 降级策略：无匹配时返回热门推荐

4. 时间冲突检测
   ├── 时间格式：yyyy-MM-dd HH:mm
   ├── 重叠判断：newStart < existEnd && newEnd > existStart
   └── 状态过滤：仅检查有效预约（status=1）

■ AI助手API接口列表

┌─────────────────────────────────────────────────────────────┐
│ 接口路径                      │ 方法  │ 功能说明             │
├─────────────────────────────────────────────────────────────┤
│ /ai/ask                       │ POST  │ 智能问答             │
│ /ai/recommend-dish            │ GET   │ 个性化菜品推荐       │
│ /ai/recommend-by-taste        │ POST  │ 按口味推荐菜品       │
│ /ai/nutrition-dish            │ POST  │ 单菜品营养分析       │
│ /ai/nutrition-analysis        │ GET   │ 个人营养报告         │
│ /ai/check-conflict            │ POST  │ 预约冲突检测         │
│ /ai/activity-summary/{id}     │ GET   │ 活动智能摘要         │
└─────────────────────────────────────────────────────────────┘

■ AI助手使用示例

1. 智能问答
   用户："食堂几点关门？"
   AI："🕒 食堂营业时间：
        🌅 早餐：7:00 - 9:00
        ☀️ 午餐：11:00 - 13:00
        🌙 晚餐：17:00 - 19:00
        💡 建议错峰就餐，避免排队哦！"

2. 菜品营养查询
   用户："香辣牛肉饭"
   AI："📊 【香辣牛肉饭】营养分析
        ═══════════════════
        🔥 热量：450 千卡
        🥩 蛋白质：25 克
        🧈 脂肪：18 克
        🌾 碳水化合物：48 克
        💡 营养点评：高蛋白、适量脂肪，牛肉富含铁质
        ✅ 热量适中，可以作为正餐选择。"

3. 口味推荐
   用户："辣的"
   AI："😋 为您推荐以下辣味口味菜品：
        1. 香辣牛肉饭 - ¥18
        2. 麻婆豆腐 - ¥12
        3. 香辣鸡翅 - ¥15
        4. 香辣鸡腿堡 - ¥22
        5. 宫保鸡丁盖饭 - ¥16
        💡 希望您喜欢这些推荐！"

4. 活动摘要
   用户：点击活动详情页的"生成摘要"按钮
   AI："📋 活动智能摘要
        ═══════════════════
        🎯 活动名称：校园歌手大赛
        📌 活动类型：文艺活动
        📅 活动时间：2026-04-25 14:00 ~ 16:00
        📝 状态：报名中
        👥 参与人数：78/100 人
        📊 报名进度：78.0%
        🔥 活动火爆，抓紧报名！"

■ AI助手前端集成

1. 悬浮机器人按钮
   ├── 位置：页面右下角固定
   ├── 样式：渐变紫色圆形按钮
   ├── 动画：悬停放大 + Tooltip 提示
   └── 交互：点击打开聊天窗口

2. 聊天窗口设计
   ├── 尺寸：420px × 600px
   ├── 布局：Header + Tabs + Messages + Input
   ├── Tab切换：AI对话 | 营养分析 | 口味推荐
   ├── 消息气泡：用户（右对齐紫色）/ AI（左对齐白色）
   └── 滚动：自动滚动到底部

3. 快捷功能按钮
   ├── 营养分析：一键分析个人饮食
   ├── 口味推荐：辣/甜/酸/清淡 快速选择
   └── 活动摘要：活动详情页集成

■ AI助手优化建议

1. 性能优化
   ├── 营养数据缓存到 Redis
   ├── 菜品列表预加载
   └── API 响应超时控制（建议 5 秒）

2. 安全建议
   ├── API Key 移至配置文件（application.yml）
   ├── 添加 API 调用频率限制
   └── 敏感信息脱敏处理

3. 功能扩展
   ├── 增加更多菜品营养数据
   ├── 支持图片识别菜品
   ├── 添加饮食计划推荐
   └── 集成运动数据综合分析

4. 用户体验
   ├── 添加打字机效果
   ├── 支持语音输入
   ├── 历史记录保存
   └── 常用问题快捷入口

【数据库设计】
核心数据表：
├── sys_user              # 系统用户表
├── sys_role              # 系统角色表
├── sys_menu              # 系统菜单表
├── activity              # 活动表
├── activity_registration # 活动报名表
├── dish                  # 菜品表
├── dish_category         # 菜品分类表
├── dish_stat             # 菜品统计表
├── merchant              # 商家表
├── package               # 套餐表
├── package_dish          # 套餐菜品关联表
├── order_info            # 订单表
├── study_room            # 自习室表
├── seat                  # 座位表
└── reservation           # 预约表

【快速开始】

■ 环境要求
  ├── JDK 1.8 或以上版本
  ├── Maven 3.6 或以上版本
  ├── MySQL 8.0 或以上版本
  ├── Redis 5.0 或以上版本
  ├── Zookeeper 3.6 或以上版本
  └── Tomcat 8.0 或以上版本（开发/部署用）

■ 环境搭建详细步骤

1. JDK 安装配置
   ├── 下载 JDK 1.8：https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
   ├── 安装到指定目录（如：C:\Program Files\Java\jdk1.8.0_XXX）
   ├── 配置环境变量：
   │   ├── JAVA_HOME = C:\Program Files\Java\jdk1.8.0_XXX
   │   ├── PATH = %JAVA_HOME%\bin;%JAVA_HOME%\jre\bin
   │   └── CLASSPATH = .;%JAVA_HOME%\lib\dt.jar;%JAVA_HOME%\lib\tools.jar
   └── 验证安装：java -version

2. Maven 安装配置
   ├── 下载 Maven：https://maven.apache.org/download.cgi
   ├── 解压到指定目录（如：C:\apache-maven-3.6.3）
   ├── 配置环境变量：
   │   ├── MAVEN_HOME = C:\apache-maven-3.6.3
   │   └── PATH = %MAVEN_HOME%\bin
   ├── 配置 settings.xml（阿里云镜像加速）：
   │   <mirrors>
   │       <mirror>
   │           <id>aliyun</id>
   │           <mirrorOf>central</mirrorOf>
   │           <name>Aliyun Maven</name>
   │           <url>https://maven.aliyun.com/repository/public</url>
   │       </mirror>
   │   </mirrors>
   └── 验证安装：mvn -v

3. MySQL 安装配置
   ├── 下载 MySQL 8.0：https://dev.mysql.com/downloads/mysql/
   ├── 安装 MySQL Server
   ├── 启动 MySQL 服务
   ├── 设置 root 密码
   ├── 创建数据库：
   │   CREATE DATABASE campusai DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
   └── 验证连接：mysql -u root -p

4. Redis 安装配置
   ├── Windows 版本下载：https://github.com/microsoftarchive/redis/releases
   ├── 解压到指定目录（如：C:\Redis）
   ├── 修改 redis.conf（可选）：
   │   ├── bind 127.0.0.1
   │   ├── port 6379
   │   └── requirepass yourpassword
   ├── 启动 Redis：redis-server.exe redis.conf
   └── 验证连接：redis-cli.exe -h 127.0.0.1 -p 6379

5. Zookeeper 安装配置
   ├── 下载 Zookeeper：https://zookeeper.apache.org/releases.html
   ├── 解压到指定目录（如：C:\zookeeper-3.6.3）
   ├── 复制 conf/zoo_sample.cfg 为 conf/zoo.cfg
   ├── 修改 zoo.cfg：
   │   ├── dataDir=C:\\zookeeper-3.6.3\\data
   │   └── clientPort=2181
   ├── 创建 data 目录
   ├── 启动 Zookeeper：bin\zkServer.cmd
   └── 验证连接：bin\zkCli.cmd -server 127.0.0.1:2181

6. Tomcat 安装配置
   ├── 下载 Tomcat 8+：https://tomcat.apache.org/download-80.cgi
   ├── 解压到指定目录（如：C:\apache-tomcat-8.5.XX）
   ├── 配置端口（可选）：conf/server.xml 修改 connector port
   ├── 启动 Tomcat：bin\startup.bat
   ├── 访问验证：http://localhost:8080
   └── 关闭 Tomcat：bin\shutdown.bat

■ 数据库初始化
  1. 登录 MySQL，创建数据库：
     CREATE DATABASE campusai DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
  2. 执行 campusai.sql 脚本：
     USE campusai;
     SOURCE F:/campusai-parent/campusai-parent/campusai.sql;
  3. 验证数据表是否正确创建：
     SHOW TABLES;
  4. 检查初始数据：
     SELECT * FROM sys_user;

■ 配置文件修改

1. application.yml（campusai-service/src/main/resources/）
   配置项说明：
   ├── server.port: Tomcat 端口（默认 8081）
   ├── spring.datasource.driver-class-name: MySQL 驱动类
   ├── spring.datasource.url: 数据库连接地址
   │   └── 格式：jdbc:mysql://host:port/database?参数
   ├── spring.datasource.username: 数据库用户名
   ├── spring.datasource.password: 数据库密码
   ├── spring.redis.host: Redis 服务器地址
   ├── spring.redis.port: Redis 端口（默认 6379）
   ├── spring.redis.password: Redis 密码（如无密码则留空）
   ├── spring.redis.timeout: Redis 连接超时时间
   ├── zookeeper.address: Zookeeper 地址（如：127.0.0.1:2181）
   ├── aliyun.sms.access-key-id: 阿里云短信 AccessKey ID
   ├── aliyun.sms.access-key-secret: 阿里云短信 AccessKey Secret
   ├── aliyun.sms.sign-name: 短信签名
   ├── aliyun.sms.template-code: 短信模板代码
   ├── ai.tongyi.api-key: 通义千问 API Key
   └── mybatis.configuration.map-underscore-to-camel-case: 开启驼峰映射

   示例配置：
   server:
     port: 8081

   spring:
     datasource:
       driver-class-name: com.mysql.cj.jdbc.Driver
       url: jdbc:mysql://localhost:3306/campusai?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8
       username: root
       password: your_password
     redis:
       host: 127.0.0.1
       port: 6379
       password:
       timeout: 3000

   zookeeper:
     address: 127.0.0.1:2181

   aliyun:
     sms:
       access-key-id: YOUR_ACCESS_KEY_ID
       access-key-secret: YOUR_ACCESS_KEY_SECRET
       sign-name: 校园系统
       template-code: SMS_123456789

   ai:
     tongyi:
       api-key: YOUR_TONGYI_API_KEY

   mybatis:
     configuration:
       map-underscore-to-camel-case: true
       log-impl: org.apache.ibatis.logging.stdout.StdOutImpl

2. spring.xml（campusai-service/src/main/resources/）
   配置项说明：
   ├── 数据源配置（Druid 连接池）
   ├── MyBatis SqlSessionFactory 配置
   ├── Mapper 扫描配置
   ├── Service 扫描配置
   ├── 事务管理配置
   └── Redis 连接配置

3. springmvc.xml（campusai-web/src/main/resources/）
   配置项说明：
   ├── Controller 扫描配置
   ├── MVC 注解驱动
   ├── 文件上传解析器（maxUploadSize）
   ├── 静态资源映射（/upload/**、/images/**）
   └── 权限拦截器配置

4. nginx.conf（Nginx 配置文件）
   配置项说明：
   ├── listen: Nginx 监听端口（8082）
   ├── server_name: 服务器域名
   ├── root: 静态资源根目录
   ├── try_files: 静态文件回退机制
   ├── @tomcat: 动态请求代理到 Tomcat
   ├── proxy_pass: 反向代理地址
   ├── proxy_set_header: 请求头透传
   └── /upload/: 上传文件代理配置

■ 项目构建
  方式一：命令行构建
  cd F:/campusai-parent/campusai-parent
  mvn clean install -DskipTests

  方式二：IDEA 构建
  1. 用 IDEA 打开项目
  2. 右键 pom.xml → Maven → Reload Project
  3. 运行 Maven 命令：clean install
  4. 查看构建结果：BUILD SUCCESS

■ 启动步骤详细流程

开发环境启动流程：
┌──────────────────────────────────────────────┐
│  1. 启动基础服务                              │
│     ├── 启动 MySQL 服务                       │
│     ├── 启动 Redis 服务                       │
│     └── 启动 Zookeeper 服务（可选）            │
├──────────────────────────────────────────────┤
│  2. 配置项目参数                              │
│     ├── 修改 application.yml 数据库连接        │
│     ├── 修改 Redis 连接配置                   │
│     └── 配置第三方服务 API Key                │
├──────────────────────────────────────────────┤
│  3. 构建项目                                  │
│     ├── mvn clean install                     │
│     └── 确保 BUILD SUCCESS                    │
├──────────────────────────────────────────────┤
│  4. 启动 Tomcat                               │
│     ├── IDEA 配置 Tomcat Server               │
│     ├── 部署 campusai-web 模块                │
│     ├── 启动 Tomcat（8081端口）               │
│     └── 查看控制台日志，确认启动成功           │
├──────────────────────────────────────────────┤
│  5. 启动 Nginx（可选，推荐）                   │
│     ├── 修改 nginx.conf 配置                   │
│     ├── nginx -t 测试配置                      │
│     ├── nginx -s reload 重载配置               │
│     └── 确认 Nginx 启动（8082端口）            │
├──────────────────────────────────────────────┤
│  6. 访问系统                                  │
│     ├── 直接访问 Tomcat：                       │
│     │   http://localhost:8081/index.html       │
│     ├── 通过 Nginx 访问（推荐）：               │
│     │   http://localhost:8082/index.html       │
│     ├── 登录页面：                             │
│     │   http://localhost:8082/login.html       │
│     └── 短信登录：                             │
│         http://localhost:8082/sms-login.html   │
└──────────────────────────────────────────────┘

生产环境部署流程：
┌──────────────────────────────────────────────┐
│  1. 准备服务器                                │
│     ├── 安装 JDK 1.8                          │
│     ├── 安装 MySQL 8.0                        │
│     ├── 安装 Redis                            │
│     ├── 安装 Nginx                            │
│     └── 安装 Tomcat                           │
├──────────────────────────────────────────────┤
│  2. 部署数据库                                │
│     ├── 创建数据库                             │
│     ├── 执行 SQL 脚本                          │
│     ├── 导入初始数据                           │
│     └── 验证数据完整性                         │
├──────────────────────────────────────────────┤
│  3. 修改配置文件                              │
│     ├── 修改 application.yml（生产环境配置）   │
│     ├── 修改 nginx.conf（生产环境配置）        │
│     └── 配置 SSL 证书（HTTPS，可选）           │
├──────────────────────────────────────────────┤
│  4. 打包项目                                  │
│     ├── mvn clean package                     │
│     └── 生成 campusai-web-1.0-SNAPSHOT.war    │
├──────────────────────────────────────────────┤
│  5. 部署 WAR 包                               │
│     ├── 复制 WAR 包到 Tomcat webapps 目录      │
│     ├── 启动 Tomcat                            │
│     ├── 自动解压部署                           │
│     └── 检查部署日志                           │
├──────────────────────────────────────────────┤
│  6. 配置 Nginx                                │
│     ├── 修改 server_name 为实际域名            │
│     ├── 配置静态资源路径                       │
│     ├── 配置反向代理                           │
│     └── 重载 Nginx 配置                        │
├──────────────────────────────────────────────┤
│  7. 系统测试                                  │
│     ├── 功能测试                               │
│     ├── 性能测试                               │
│     ├── 安全测试                               │
│     └── 压力测试                               │
└──────────────────────────────────────────────┘

■ 默认账号
  管理员账号：admin / 123456
  （具体以数据库 sys_user 表为准）

【项目架构图】

系统分层架构：
┌─────────────────────────────────────────────────┐
│                   前端展示层                      │
│  (HTML + CSS + JavaScript + Axios + Nginx)      │
└─────────────────────────────────────────────────┘
                        ↓ HTTP/HTTPS
┌─────────────────────────────────────────────────┐
│                   反向代理层                      │
│              (Nginx - 动静分离)                  │
└─────────────────────────────────────────────────┘
                        ↓ 代理转发
┌─────────────────────────────────────────────────┐
│                   Web 应用层                      │
│         (Tomcat + Spring MVC + Controller)      │
└─────────────────────────────────────────────────┘
                        ↓ 调用
┌─────────────────────────────────────────────────┐
│                   业务逻辑层                      │
│              (Service + Impl)                     │
│              (定时任务 + AI服务)                  │
└─────────────────────────────────────────────────┘
                        ↓ 访问
┌─────────────────────────────────────────────────┐
│                   数据访问层                      │
│          (MyBatis Mapper + XML)                  │
└─────────────────────────────────────────────────┘
                        ↓ 存储
┌─────────────────────────────────────────────────┐
│                   数据存储层                      │
│    (MySQL)  (Redis)  (Zookeeper)  (文件系统)     │
└─────────────────────────────────────────────────┘

模块依赖关系：
campusai-web (WAR)
    ↓ 依赖
campusai-service (JAR)
    ↓ 依赖
campusai-common (JAR)

【功能流程图】

1. 用户登录流程
   用户访问登录页 → 选择登录方式 → 输入信息 → 后端验证 → 生成JWT Token → 返回前端 → 跳转首页

   短信验证码登录额外步骤：
   输入手机号 → Redis防刷检查 → 发送验证码 → 输入验证码 → 验证成功 → 生成Token

2. 活动报名流程
   浏览活动列表 → 查看活动详情 → 检查登录状态 → 检查活动状态 → 提交报名 → 后端验证
   → 检查是否重复报名 → 写入数据库 → 扣减名额 → 报名成功 → 发送通知

3. 自习室预约流程
   选择自习室 → 查看座位布局 → 选择可用座位 → 选择预约时间 → 提交预约 → 后端验证
   → 检查座位可用性 → 检查时间冲突 → 创建预约记录 → 更新座位状态 → 预约成功

4. 订单处理流程
   选择套餐 → 确认订单信息 → 提交订单 → 生成订单号 → 写入订单表 → 扣减库存
   → 订单创建成功 → 等待支付 → 支付成功 → 更新订单状态 → 通知商家 → 完成订单

5. 报表导出流程
   选择报表类型 → 设置查询条件 → 点击导出 → 调用报表接口 → 查询数据库 → 数据封装
   → 加载JasperReports模板 → 填充数据 → 配置中文字体 → 生成PDF → 返回文件流 → 浏览器下载

6. AI助手对话流程
   用户输入问题 → 前端发送请求 → 后端接收 → 三层处理（知识库/菜品识别/API）
   → 构建API请求（如需）→ 调用通义千问API → 等待响应
   → 解析AI回复 → 封装响应数据 → 返回前端 → 显示AI回复


【开发规范】

1. 代码规范
   ├── 使用 Lombok 简化实体类（@Data、@Builder 等）
   ├── 统一使用 Result 类封装接口响应
   ├── 分页使用 PageResult 类封装
   └── 遵循阿里巴巴 Java 开发手册

2. Mapper 方法命名约定
   ├── 查询所有：findAll / selectAll
   ├── 根据 ID 查询：findById / selectById
   ├── 条件查询：findByXxx / selectByXxx
   ├── 新增：insert / add
   ├── 修改：update
   └── 删除：delete

3. 数据库规范
   ├── 表名使用小写+下划线（如：order_info）
   ├── 字段名使用小写+下划线（如：user_name）
   ├── 主键统一命名为 id
   └── 开启驼峰映射（map-underscore-to-camel-case: true）

4. 依赖管理
   ├── 所有依赖版本在父工程 pom.xml 统一管理
   ├── 子模块只声明依赖，不指定版本
   ├── 修改 pom.xml 后必须刷新 Maven 依赖
   └── 使用 dependencyManagement 声明，dependencies 引入

5. 报表导出规范
   ├── 使用 JasperReports 生成 PDF 报表
   ├── PDF 内容必须使用中文本地化
   ├── 字体配置使用 STSongStd-Light 或本地字体
   ├── 注意项目使用旧版 iText (com.lowagie) 而非 iTextPDF
   └── JasperReports 依赖需排除默认 itext 后引入指定版本

6. 集成策略
   ├── 遵循最小侵入原则
   ├── 优先新增文件而非修改现有文件
   ├── 保持向后兼容性
   ── 新功能独立模块开发

7. AI 助手开发规范
   ├── 本地知识库优先，减少 API 调用成本
   ├── 营养数据集中管理，便于维护和扩展
   ├── 口味关键词使用枚举或常量定义
   ├── API 调用添加异常处理和降级策略
   ├── System 消息明确 AI 身份和回答边界
   └── 回答格式统一使用 Emoji 增强可读性

【常见问题】

Q1: 修改 pom.xml 后项目报错？
A1: 在 IDEA 中右键 pom.xml → Maven → Reload Project，刷新依赖

Q2: PDF 报表中文显示乱码？
A2: 检查 JasperReports 字体配置，确保使用支持中文的字体（如 STSongStd-Light）

Q3: 编译时提示找不到依赖？
A3: 确保已执行 mvn clean install 构建完整项目，子模块依赖父模块

Q4: 数据库连接失败？
A4: 检查 application.yml 中的数据库配置，确保 MySQL 服务已启动且账号密码正确

Q5: Redis 连接失败？
A5: 检查 Redis 服务是否启动，配置文件中 host 和 port 是否正确

Q6: package 表查询报错？
A6: 注意 package 表没有 image 字段，SQL 查询时不要包含该字段

Q7: 订单查询用户信息显示异常？
A7: 订单查询需要关联 sys_user 表，确保 SQL 中包含正确的 JOIN 语句

Q8: 静态资源（图片）无法访问？
A8: 检查 springmvc.xml 中的资源映射配置，确保 /upload/** 和 /images/** 已正确配置

Q9: 文件上传失败？
A9: 检查 CommonsMultipartResolver 配置，确保上传目录存在且有写权限

Q10: Maven 构建时报错？
A10: 尝试先执行 mvn clean，再执行 mvn install，清理缓存后重新构建

Q11: AI 助手返回"AI 服务异常"？
A11: 检查以下几点：
     ├── 确认 DASHSCOPE_API_KEY 配置正确且未过期
     ├── 检查网络连接是否正常
     ├── 查看控制台日志获取详细错误信息
     ├── 确认通义千问 API 配额是否充足
     └── 验证请求参数格式是否正确

Q12: 菜品营养分析找不到菜品？
A12: 原因及解决方案：
     ├── 菜品名称不完全匹配 → 使用模糊匹配（contains）
     ├── 营养数据库中无该菜品 → 返回默认营养信息
     ├── 检查 dishMapper.findAll() 是否正常返回数据
     └── 可在 nutritionData Map 中添加新菜品数据

Q13: 口味推荐返回结果不准确？
A13: 优化建议：
     ├── 扩展口味关键词数组（如增加"重口味"/"轻食"等）
     ├── 调整关键词匹配逻辑（精确匹配 vs 模糊匹配）
     ├── 为菜品添加口味标签字段（数据库层面）
     └── 使用 AI API 进行语义理解推荐

Q14: AI 对话响应速度慢？
A14: 优化方案：
     ├── 优先使用本地知识库（毫秒级响应）
     ├── 缓存常见问题答案到 Redis
     ├── 设置合理的 API 超时时间（建议 5 秒）
     ├── 前端添加"正在思考..."加载提示
     └── 考虑升级到更快的模型（如 qwen-plus）


【开发建议】

1. 开发环境推荐：
   ├── IDE：IntelliJ IDEA 2021+
   ├── 数据库管理：Navicat / DBeaver
   ├── API 测试：Postman / Apifox
   └── 版本控制：Git

2. 调试建议：
   ├── 开启 MyBatis SQL 日志输出
   ├── 使用 Postman 测试接口
   ├── 前端使用浏览器开发者工具
   └── 查看 Tomcat 日志排查问题

3. 性能优化建议：
   ├── 合理使用 Redis 缓存热点数据
   ├── 数据库查询使用索引优化
   ├── 大数据量查询使用分页
   └── 静态资源使用 CDN 加速

4. Nginx 静态资源访问配置：
   └── 生产环境推荐使用 Nginx 代理静态资源
   ├── 将 upload/ 和 images/ 目录映射到 Nginx
   ├── 动静分离，提升访问性能
   ── 配置示例见下方【Nginx 配置示例】

【Nginx 配置示例】

生产环境推荐使用 Nginx 进行动静分离，配置示例：

server {
    listen       8082;
    server_name  localhost;

    # 1. 静态资源根目录（优先查找本地文件）
    location / {
        root   F:/campusai-parent/campusai-parent/campusai-web/src/main/webapp;
        index  index.html index.htm;

        # 如果本地找不到文件，才转发给 Tomcat（防止 JS/CSS 报 404）
        try_files $uri $uri/ @tomcat;
    }

    # 2. 智能接口代理（所有动态请求统一处理）
    location @tomcat {
        proxy_pass http://127.0.0.1:8081;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;

        # 关键：必须透传 Authorization，否则后端拦截器会拒绝
        proxy_set_header Authorization $http_authorization;
    }

    # 3. 图片上传目录代理（防止上传的图片在 Nginx 找不到）
    location /upload/ {
        proxy_pass http://127.0.0.1:8081/upload/;
    }

    error_page   500 502 503 504  /50x.html;
    location = /50x.html {
        root   html;
    }
}

配置说明：
── listen 8082：Nginx 监听端口（前端访问端口）
├── root：静态资源根目录（指向 webapp 目录）
├── try_files：优先查找本地静态文件，找不到再转发给 Tomcat
├── @tomcat：命名 location，用于回退代理
├── proxy_pass：反向代理到 Tomcat 后端（8081端口）
├── proxy_set_header Authorization：透传 JWT Token，确保权限验证通过
└── /upload/ 代理：上传文件通过 Nginx 代理访问 Tomcat

注意事项：
├── Nginx 端口：8082（前端访问）
├── Tomcat 端口：8081（后端服务）
├── 必须透传 Authorization 头，否则后端 PermissionInterceptor 会拒绝请求
├── 静态页面（HTML/CSS/JS）由 Nginx 直接提供，提升性能
├── 动态请求（API 接口）代理到 Tomcat 处理
└── 上传文件通过代理访问，确保路径一致性

配置步骤：
1. 修改配置文件：F:\nginx-1.24.0\conf\nginx.conf（我的nginx文件位置，实际根据自己的位置配置即可）
2. 测试配置：nginx -t
3. 重载配置：nginx -s reload
4. 访问：http://localhost:8082

登录路径：
├── 账号密码登录：http://localhost:8082/login.html
└── 短信验证码登录：http://localhost:8082/sms-login.html

【API接口说明】

接口设计规范：
── 统一前缀：/api/{module}
├── 统一响应格式：Result<T> { code, message, data }
├── 分页响应格式：PageResult<T> { total, list, pageNum, pageSize }
└── 认证方式：JWT Token（放在请求头 Authorization: Bearer <token>）

主要接口列表：

1. 认证接口 /api/auth
   ├── POST /auth/login           # 账号密码登录
   ├── POST /auth/sms/login       # 短信验证码登录
   ├── POST /auth/send/code       # 发送验证码（需 Redis 防刷）
   └── POST /auth/logout          # 用户登出

2. 活动接口 /api/activity
   ├── GET /activity/list         # 活动列表（分页）
   ├── GET /activity/{id}         # 活动详情
   ├── POST /activity             # 发布活动
   ├── PUT /activity              # 修改活动
   ├── DELETE /activity/{id}      # 删除活动
   ├── POST /activity/register    # 活动报名
   ├── GET /activity/registrations # 我的报名记录
   └── GET /activity/hot          # 热门活动

3. 餐饮接口 /api/dish
   ├── GET /dish/list             # 菜品列表
   ├── GET /dish/{id}             # 菜品详情
   ├── POST /dish                 # 新增菜品
   ├── PUT /dish                  # 修改菜品
   ├── DELETE /dish/{id}          # 删除菜品
   ├── GET /category/list         # 分类列表
   ├── GET /merchant/list         # 商家列表
   └── GET /package/list          # 套餐列表

4. 预约接口 /api/reservation
   ├── GET /studyroom/list        # 自习室列表
   ├── GET /seat/list             # 座位列表
   ├── POST /reservation          # 提交预约
   ├── GET /reservation/record    # 预约记录
   └── DELETE /reservation/{id}   # 取消预约

5. 订单接口 /api/order
   ├── GET /order/list            # 订单列表
   ├── GET /order/{id}            # 订单详情
   └── GET /order/stat            # 订单统计

6. 报表接口 /api/report
   ├── GET /report/activity       # 活动报名报表
   ├── GET /report/monthly        # 月度运营报表
   └── POST /report/export/pdf    # 导出 PDF 报表

7. 统计接口 /api/stat
   ├── GET /stat/dish             # 菜品统计
   ├── GET /stat/dashboard        # 数据看板
   └── GET /stat/operation        # 运营数据

8. AI 助手接口 /api/ai
   ├── POST /ai/ask               # 智能问答
   ├── GET /ai/recommend-dish     # 个性化菜品推荐
   ├── POST /ai/recommend-by-taste # 按口味推荐菜品
   ├── POST /ai/nutrition-dish    # 单菜品营养分析
   ├── GET /ai/nutrition-analysis # 个人营养报告
   ├── POST /ai/check-conflict    # 预约冲突检测
   └── GET /ai/activity-summary/{id} # 活动智能摘要


【开发流程】

新增功能开发步骤：
1. 需求分析
   ├── 确定功能模块
   ├── 设计数据库表结构（如需要）
   └── 设计 API 接口

2. 数据库设计（如需要）
   ├── 创建表结构（在 campusai.sql 中维护）
   ├── 编写实体类（entity 包）
   └── 注意驼峰映射和字段类型

3. 后端开发
   ├── Mapper 接口（遵循命名约定）
   ├── Mapper XML（编写 SQL）
   ├── Service 接口 + 实现类
   ├── Controller（统一使用 Result 封装）
   └── 测试接口（Postman/Apifox）

4. 前端开发
   ├── 创建 HTML 页面
   ├── 编写 Axios 请求
   ├── 处理 JWT Token（localStorage）
   └── 页面样式设计

5. 联调测试
   ├── 接口联调
   ├── 功能测试
   ├── 边界测试
   └── 性能测试

6. 代码提交
   ├── 遵循 Git 提交规范（见下方）
   ├── 代码审查
   └── 合并到主分支

【Git 提交规范】

提交格式：
<type>(<scope>): <subject>

type 类型：
├── feat: 新功能（feature）
├── fix: 修复 bug
├── docs: 文档更新
├── style: 代码格式调整（不影响功能）
├── refactor: 代码重构（不新增功能、不修复 bug）
├── test: 测试相关
└── chore: 构建/工具/依赖变更

scope 范围（可选）：
├── auth: 认证模块
├── activity: 活动模块
├── dish: 餐饮模块
├── reservation: 预约模块
├── order: 订单模块
├── report: 报表模块
├── stat: 统计模块
├── ai: AI 助手模块
└── common: 公共模块

示例：
├── feat(activity): 添加活动报名功能
├── fix(dish): 修复菜品图片上传失败问题
├── docs: 更新 README 文档
├── refactor(auth): 重构 JWT 认证逻辑
└── feat(report): 支持 PDF 报表导出

注意事项：
├── 提交前确保代码可编译通过
├── 提交信息使用中文描述
├── 一个提交只做一件事
└── 避免提交敏感信息（密码、密钥等）

【Redis 使用规范】

Redis 键名规范：
├── 使用 RedisKeyConstant 类统一管理键名
├── 格式：模块:功能:标识（如：auth:code:{phone}）
└── 避免键名冲突

验证码防刷机制：
├── 发送频率限制：同一手机号 60 秒内只能发送一次
├── 每日发送上限：同一手机号每天最多发送 5 次
├── 验证码有效期：5 分钟
├── 错误次数限制：连续错误 5 次锁定 30 分钟
└── 使用 Redis 计数器实现

JWT Token 管理：
├── Token 有效期：7 天
├── 使用 Redis 存储 Token（可选，用于强制下线）
├── 登出时清除 Redis 中的 Token
└── 拦截器验证 Token 有效性

缓存使用建议：
├── 热点数据：菜品列表、活动列表
├── 字典数据：分类、商家信息
├── 统计数据：销售统计、运营数据
└── 设置合理的过期时间，避免缓存雪崩

【定时任务说明】

定时任务列表：
├── ActivityStatusUpdateTask：活动状态自动更新
│   ├── 执行时间：每天凌晨 0 点
│   ├── 功能：自动更新已结束的活动状态
│   └── 逻辑：根据结束时间更新 status 字段
│
└── ImageCleanupTask：图片自动清理
    ├── 执行时间：每周日凌晨 3 点
    ├── 功能：清理未使用的上传文件
    ├── 逻辑：删除数据库中无关联的文件
    └── 注意：谨慎操作，建议先备份

定时任务配置：
├── 使用 Spring @Scheduled 注解
├── 在配置类中启用 @EnableScheduling
├── 可通过 cron 表达式调整执行时间
└── 生产环境建议添加任务执行日志

【部署架构】

开发环境：
┌──────────┐        ┌──────────┐
│  浏览器   │ ────→  │  Tomcat  │
│          │        │  (8081)  │
└──────────┘        └──────────┘
                         ↓
                    ┌──────────┐
                    │  MySQL   │
                    │  Redis   │
                    │Zookeeper │
                    └──────────┘

生产环境：
┌──────────┐        ┌──────────┐        ┌──────────┐
│  浏览器   │ ────→  │  Nginx   │ ────→  │  Tomcat  │
│          │        │  (8082)  │        │  (8081)  │
└──────────┘        └──────────┘        └──────────┘
                             ↓                ↓
                        ┌──────────┐    ┌──────────
                        │  静态资源 │     │  MySQL   │
                        │  上传文件 │     │  Redis   │
                        └──────────┘    │Zookeeper │
                                        └──────────┘

【安全建议】

1. 密码安全
   ├── 密码必须加密存储（使用 BCrypt）
   ├── 敏感信息不在日志中打印
   └── 定期更换数据库密码

2. 接口安全
   ├── 所有接口必须通过 JWT 认证（除登录接口）
   ├── 使用参数校验（@Validated）
   ├── 防止 SQL 注入（使用 MyBatis 参数绑定）
   └── 防止 XSS 攻击（前端转义）

3. 数据安全
   ├── 敏感数据脱敏（手机号、身份证）
   ├── 数据库定期备份
   ├── 重要操作记录日志
   └── 使用 HTTPS（生产环境）

4. 访问控制
   ├── 基于角色的权限控制（RBAC）
   ├── 越权访问检查
   ├── IP 白名单（可选）
   └── 请求频率限制

【版本历史】

v1.0.0 (2026-04)
├── 基础框架搭建
├── 用户认证功能
├── 活动管理功能
├── 餐饮管理功能
├── 预约管理功能
├── 订单管理功能
├── 报表导出功能
├── 数据统计功能
├── AI 助手功能
└── 权限管理功能

【项目特点】

✓ 经典分层架构，层次清晰，易于维护
✓ 统一的响应结果封装，接口规范一致
✓ JWT 无状态认证，支持分布式部署
✓ Redis 缓存支持，提升系统性能
✓ 定时任务自动更新活动状态，减少人工干预
✓ JasperReports 报表引擎，支持复杂报表导出
✓ FreeMarker 模板引擎，Nginx 动静分离，支持页面静态化
✓ 集成 AI 助手，提供智能问答服务
✓ 完整的权限管理体系（RBAC）
✓ 前后端分离，便于独立开发
✓ 完善的 Redis 防刷机制，保障系统安全
✓ Nginx 反向代理，提升访问性能
✓ 三层 AI 问答架构，平衡成本与体验
✓ 24+菜品营养数据库，支持个性化健康分析
✓ 智能口味推荐算法，精准匹配用户偏好
✓ 活动智能摘要生成，提升信息获取效率


【技术支持】

如有问题或建议，请联系 DT-rui
邮箱：3199927787@qq.com

================================================================================
                         CampusAI - 让校园生活更智能
================================================================================
