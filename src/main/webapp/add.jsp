<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>新增借阅记录</title></head>
<body>
<h2>新增借阅记录</h2>
<!-- 显示错误信息 -->
<p style="color:red">${error}</p>
<form action="${pageContext.request.contextPath}/borrow" method="post">
    书名：<input type="text" name="bookName" required><br><br>
    借阅人：<input type="text" name="borrower" required><br><br>
    借阅时间：<input type="datetime-local" name="borrowDate" required><br><br>
    <input type="submit" value="提交">
</form>
<br>
<a href="${pageContext.request.contextPath}/borrow?action=list">返回列表</a>
</body>
</html>