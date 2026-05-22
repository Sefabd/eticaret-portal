package com.eticaret.controller;

import com.eticaret.dao.UserDAO;
import com.eticaret.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    // Sadece giriş sayfasını göstermek için
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // Kullanıcı giriş formunu doldurup gönderdiğinde
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Veritabanında bu e-posta ve şifreye sahip kullanıcı var mı?
        User user = userDAO.login(email, password);

        if (user != null) {
            // Kullanıcı bulundu! Session (Oturum) başlat ve kullanıcıyı içine at
            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", user);

            // Eğer giren kişi ADMIN ise admin paneline, MÜŞTERİ ise ana sayfaya yönlendir
            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp"); // Admin paneli ileride eklenecek
            } else {
                response.sendRedirect(request.getContextPath() + "/home");
            }
        } else {
            // Kullanıcı bulunamadı, hata mesajı ile giriş sayfasına geri gönder
            request.setAttribute("errorMessage", "E-posta veya şifre hatalı!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}