<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>新增借阅</title></head>
<body>
<h2>新增借阅记录</h2>
<!-- 增加这一行，用于显示 Service 抛出的错误信息 -->
<p style="color:red">${error}</p>

<form action="${pageContext.request.contextPath}/borrow" method="post">
    书名：<input type="text" name="bookName"><br>
    借阅人：<input type="text" name="borrower"><br>
    时间：<input type="datetime-local" name="borrowDate"><br>
    <button type="submit">提交</button>
</form>
</body>
</html>