<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head><title>借阅列表</title></head>
<body>
<h2>欢迎你，${sessionScope.currentUser}！
    <a href="${pageContext.request.contextPath}/logout">退出登录</a>
</h2>

<a href="${pageContext.request.contextPath}/borrow?action=toAdd">新增记录</a>
<hr>

<table border="1">
    <tr>
        <th>ID</th><th>书名</th><th>借阅人</th><th>借阅时间</th>
    </tr>
    <!-- JSTL 改造核心：去掉了脚本片段 -->
    <c:forEach var="record" items="${records}">
        <tr>
            <td>${record.id}</td>
            <td>${record.bookName}</td>
            <td>${record.borrower}</td>
            <td><fmt:formatDate value="${record.borrowDate}" pattern="yyyy-MM-dd HH:mm"/></td>
        </tr>
    </c:forEach>
    <c:if test="${empty records}">
        <tr><td colspan="4">暂无数据</td></tr>
    </c:if>
</table>
</body>
</html>