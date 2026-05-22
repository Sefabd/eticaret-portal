package com.eticaret.controller;

import com.eticaret.dao.OrderDAO;
import com.eticaret.model.CartItem;
import com.eticaret.model.Order;
import com.eticaret.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAO();

    // Siparişlerim sayfasını göstermek için
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        // Giriş yapmamışsa login sayfasına at
        if (loggedInUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Kullanıcının eski siparişlerini DB'den çek ve JSP'ye gönder
        List<Order> myOrders = orderDAO.getOrdersByUserId(loggedInUser.getId());
        request.setAttribute("myOrders", myOrders);
        request.getRequestDispatcher("my-orders.jsp").forward(request, response);
    }

    // Siparişi Onayla butonuna basıldığında
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        // 1. Giriş yapmamışsa hata verme, sadece login sayfasına gönder
        if (loggedInUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // 2. Sepet boşsa ana sayfaya gönder
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        // 3. Sepetin toplam tutarını hesapla
        double totalAmount = 0;
        for (CartItem item : cart) {
            totalAmount += item.getSubTotal();
        }

        // 4. Sipariş nesnesini oluştur
        Order newOrder = new Order();
        newOrder.setUserId(loggedInUser.getId());
        newOrder.setTotalAmount(totalAmount);

        // 5. DAO üzerinden veritabanına kaydet (Transaction başlar: Sipariş eklenir, stoklar düşer)
        boolean success = orderDAO.createOrder(newOrder, cart);

        if (success) {
            // Başarılıysa sepeti boşalt ve siparişlerim sayfasına yönlendir
            session.removeAttribute("cart");
            response.sendRedirect(request.getContextPath() + "/order?success=true");
        } else {
            // Hata olursa sepete geri dön
            request.setAttribute("errorMessage", "Sipariş oluşturulurken bir hata oluştu.");
            request.getRequestDispatcher("cart.jsp").forward(request, response);
        }
    }
}