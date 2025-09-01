package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;
import service.UserServiceImpl;

import java.io.IOException;

@WebServlet(urlPatterns = {"/forgot-password"})
public class ForgotPasswordController extends HttpServlet {
    private final UserService userService = new UserServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Show form
        req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String newPassword = req.getParameter("newPassword");
        String confirm = req.getParameter("confirmPassword");

        // Validate cơ bản
        if (email == null || email.trim().isEmpty()
                || newPassword == null || newPassword.trim().isEmpty()
                || confirm == null || confirm.trim().isEmpty()) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ thông tin.");
            req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
            return;
        }
        if (!newPassword.equals(confirm)) {
            req.setAttribute("error", "Mật khẩu xác nhận không khớp.");
            req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
            return;
        }
        if (newPassword.length() < 6) {
            req.setAttribute("error", "Mật khẩu tối thiểu 6 ký tự.");
            req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
            return;
        }

        // Cập nhật
        boolean ok = userService.updatePassword(email.trim(), newPassword);
        if (ok) {
            req.setAttribute("message", "Đổi mật khẩu thành công. Vui lòng đăng nhập lại.");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Email không tồn tại trong hệ thống.");
            req.getRequestDispatcher("/views/forgot-password.jsp").forward(req, resp);
        }
    }
}
