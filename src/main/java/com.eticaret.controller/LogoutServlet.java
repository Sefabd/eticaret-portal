package com.eticaret.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Mevcut oturumu al (yoksa yeni oluşturma)
        HttpSession session = request.getSession(false);
        
        // Eğer açık bir oturum varsa, içindeki tüm verilerle (kullanıcı bilgisi, sepet vb.) birlikte imha et
        if (session != null) {
            session.invalidate();
        }
        
        // Çıkış işlemi bittikten sonra ana sayfaya yönlendir
        response.sendRedirect(request.getContextPath() + "/home");
    }
}