<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>系统登录</title></head>
<body>
<h2>登录</h2>
<p style="color:red">${error}</p>
<form action="${pageContext.request.contextPath}/login" method="post">
    用户名：<input type="text" name="username" value="admin"><br>
    密码：<input type="password" name="password" value="123456"><br>
    <button type="submit">登录</button>
</form>
</body>
</html>