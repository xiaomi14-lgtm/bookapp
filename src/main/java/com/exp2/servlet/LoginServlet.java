package com.exp2.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("admin".equals(username) && "123456".equals(password)) {
            req.getSession().setAttribute("currentUser", username);
            // 写入角色，供 RoleFilter 判断权限（管理员）
            req.getSession().setAttribute("currentRole", "ADMIN");
            // 修改点：跳转到你真实的 Servlet 路径
            resp.sendRedirect(req.getContextPath() + "/borrow?action=list");
        } else if ("reader".equals(username) && "123456".equals(password)) {
            req.getSession().setAttribute("currentUser", username);
            // 写入角色，供 RoleFilter 判断权限（读者）
            req.getSession().setAttribute("currentRole", "READER");
            resp.sendRedirect(req.getContextPath() + "/borrow?action=list");
        } else {

            req.setAttribute("error", "用户名或密码错误");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}