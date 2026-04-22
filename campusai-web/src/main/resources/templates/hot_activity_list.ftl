<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>热门活动列表</title>
    <style>
        body { font-family: 'Microsoft YaHei', Arial, sans-serif; background: #f5f5f5; margin: 0; padding: 20px; }
        h1 { text-align: center; color: #333; margin-bottom: 30px; }
        .activity-card {
            background: #fff;
            border: 1px solid #eee;
            padding: 15px;
            margin: 15px auto;
            border-radius: 8px;
            max-width: 800px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            display: flex;
            gap: 15px;
        }
        .activity-card img {
            width: 200px;
            height: 120px;
            object-fit: cover;
            border-radius: 4px;
        }
        .activity-info { flex: 1; }
        .activity-info h3 { margin: 0 0 10px 0; color: #333; }
        .activity-info p { margin: 5px 0; color: #666; }
        .btn-detail {
            display: inline-block;
            background: #409eff;
            color: #fff;
            padding: 6px 16px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
            margin-top: 10px;
        }
        .btn-detail:hover { background: #66b1ff; }
    </style>
</head>
<body>
    <h1>🔥 热门活动</h1>
    <#if activities??>
        <#list activities as act>
            <div class="activity-card">
                <img src="${act.coverImage!''}" alt="封面" onerror="this.src='data:image/svg+xml,%3Csvg xmlns=%22http://www.w3.org/2000/svg%22 width=%22200%22 height=%22120%22%3E%3Crect width=%22200%22 height=%22120%22 fill=%22%23ddd%22/%3E%3Ctext x=%2250%25%22 y=%2250%25%22 text-anchor=%22middle%22 fill=%22%23999%22%3E暂无图片%3C/text%3E%3C/svg%3E'">
                <div class="activity-info">
                    <h3>${act.name}</h3>
                    <p>📌 类型：<#if act.type==1>讲座<#elseif act.type==2>比赛<#else>社团活动</#if></p>
                    <p>📅 开始时间：${act.startTime!'未设置'}</p>
                    <p>⏰ 报名截止：${act.endTime!'未设置'}</p>
                    <#if act.status==2>
                        <span style="color:#67c23a; font-size:12px;">✅ 报名中</span>
                    <#elseif act.status==3>
                        <span style="color:#909399; font-size:12px;">❌ 已结束</span>
                    </#if>
                    <br>
                    <a href="http://localhost:8082/activity/detail_${act.id}.html" class="btn-detail">查看详情</a>
                    <#if act.status==2>
                        <button class="btn-detail" style="background:#67c23a; margin-left:10px;" onclick="quickRegister(${act.id}, '${act.name}')">快速报名</button>
                    </#if>
                </div>
            </div>
        </#list>
    <#else>
        <p style="text-align:center; color:#999; padding:50px;">暂无热门活动</p>
    </#if>

    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script>
        function quickRegister(activityId, activityName) {
            const token = localStorage.getItem('campusai_token');
            if (!token) {
                if (confirm('请先登录！\n点击确定跳转到登录页面')) {
                    window.location.href = 'http://localhost:8082/login.html';
                }
                return;
            }

            if (!confirm('确认报名活动: ' + activityName + '？')) {
                return;
            }

            axios.post('/activity/register?activityId=' + activityId, null, {
                headers: { 'Authorization': token }
            }).then(res => {
                if (res.data.code === 200) {
                    alert(res.data.msg);
                } else {
                    alert(res.data.msg);
                }
            }).catch(err => {
                alert('报名失败：' + (err.response?.data?.msg || err.message));
            });
        }
    </script>
</body>
</html>
