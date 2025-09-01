<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Quên mật khẩu</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f5f5f5; }
        .box {
            width: 400px; margin: 60px auto; padding: 20px;
            background: white; border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,.1);
        }
        .row { margin: 10px 0; }
        input[type="email"], input[type="password"] {
            width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 6px;
        }
        button { width: 100%; padding: 10px; border: 0; border-radius: 6px; background: #007bff; color: #fff; }
        button:hover { background: #0056b3; }
        .alert { color: #c00; margin: 8px 0; }
        .ok { color: #0a8; margin: 8px 0; }
        a { text-decoration: none; }
    </style>
</head>
<body>
<div class="box">
    <h2>Quên mật khẩu</h2>

    <c:if test="${not empty error}">
        <div class="alert">${error}</div>
    </c:if>
    <c:if test="${not empty message}">
        <div class="ok">${message}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/forgot-password" method="post">
        <div class="row">
            <label>Email</label>
            <input type="email" name="email" required />
        </div>
        <div class="row">
            <label>Mật khẩu mới</label>
            <input type="password" name="newPassword" minlength="6" required />
        </div>
        <div class="row">
            <label>Nhập lại mật khẩu mới</label>
            <input type="password" name="confirmPassword" minlength="6" required />
        </div>
        <button type="submit">Đổi mật khẩu</button>
    </form>

    <p style="margin-top:12px">
        <a href="${pageContext.request.contextPath}/login">← Quay lại đăng nhập</a>
    </p>
</div>
</body>
</html>
