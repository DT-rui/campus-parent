<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>${act.name!''} - 活动详情</title>
    <style>
        .detail-wrap { max-width:800px; margin:0 auto; padding:20px; }
        .detail-wrap img { width:100%; height:300px; object-fit:cover; }
        .btn-register { background:#409eff; color:#fff; padding:8px 16px; border:none; border-radius:3px; cursor:pointer; }
        .btn-register:hover { background:#66b1ff; }
        .btn-register:disabled { background:#ccc; cursor:not-allowed; }
    </style>
</head>
<body>
    <div class="detail-wrap">
        <h1>${act.name}</h1>
        <img src="${act.coverImage!''}" alt="封面">
        <p>活动类型：<#if act.type==1>讲座<#elseif act.type==2>比赛<#else>社团活动</#if></p>
        <p>开始时间：${act.startTime!'未设置'}</p>
        <p>报名截止：${act.endTime!'未设置'}</p>
        <div>${act.content!''}</div>
        <#if act.status==2>
            <button id="registerBtn" class="btn-register" onclick="registerActivity(${act.id})">立即报名</button>
        <#elseif act.status==3>
            <p style="color:#999; margin-top:10px;">活动已结束，感谢关注</p>
        </#if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
    <script>
        function registerActivity(activityId) {
            const token = localStorage.getItem('campusai_token');
            if (!token) {
                if (confirm('请先登录！\n点击确定跳转到登录页面')) {
                    window.location.href = 'http://localhost:8082/login.html';
                }
                return;
            }

            const btn = document.getElementById('registerBtn');
            btn.disabled = true;
            btn.textContent = '报名中...';

            axios.post('/activity/register?activityId=' + activityId, null, {
                headers: { 'Authorization': token }
            }).then(res => {
                if (res.data.code === 200) {
                    alert(res.data.msg);
                    btn.textContent = '已报名';
                } else {
                    alert(res.data.msg);
                    btn.disabled = false;
                    btn.textContent = '立即报名';
                }
            }).catch(err => {
                alert('报名失败：' + (err.response?.data?.msg || err.message));
                btn.disabled = false;
                btn.textContent = '立即报名';
            });
        }
    </script>
</body>
</html>
