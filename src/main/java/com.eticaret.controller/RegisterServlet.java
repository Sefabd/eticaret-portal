package com.eticaret.controller;

import com.eticaret.dao.UserDAO;
import com.eticaret.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();

    // GET isteği: Sadece kayıt formunu (sayfasını) görüntülemek için
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    // POST isteği: Kullanıcı formu doldurup "Kayıt Ol" butonuna bastığında çalışır
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Formdan gelen verileri al
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // Validasyon: E-posta sistemde kayıtlı mı?
        if (userDAO.isEmailExists(email)) {
            request.setAttribute("errorMessage", "Bu e-posta adresi sistemde zaten kayıtlı!");
            // Hata mesajıyla birlikte tekrar kayıt formuna geri gönder
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Yeni kullanıcı nesnesi oluştur (id 0 çünkü veritabanı otomatik verecek, role ise varsayılan müşteri)
        User newUser = new User(0, fullName, email, password, phone, address, "CUSTOMER", null);
        
        // Veritabanına kaydet
        boolean isRegistered = userDAO.registerUser(newUser);

        if (isRegistered) {
            // Başarılıysa giriş yapma sayfasına yönlendir
            response.sendRedirect(request.getContextPath() + "/login?success=registered");
        } else {
            // Bir hata oluştuysa uyarı ver
            request.setAttribute("errorMessage", "Kayıt sırasında beklenmeyen bir hata oluştu.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}