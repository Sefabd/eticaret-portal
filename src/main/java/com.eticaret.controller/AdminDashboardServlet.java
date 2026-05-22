package com.eticaret.controller;

import com.eticaret.dao.CategoryDAO;
import com.eticaret.dao.OrderDAO;
import com.eticaret.dao.ProductDAO;
import com.eticaret.dao.UserDAO;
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

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();
    private UserDAO userDAO = new UserDAO();
    private OrderDAO orderDAO = new OrderDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        // Güvenlik Kontrolü: Kullanıcı giriş yapmamışsa veya rolü ADMIN değilse engelle
        if (loggedInUser == null || !"ADMIN".equals(loggedInUser.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Veritabanından tüm kayıtları çek
        int totalProducts = productDAO.getAllProducts().size();
        int totalCategories = categoryDAO.getAllCategories().size();
        int totalUsers = userDAO.getAllUsers().size();
        
        List<Order> allOrders = orderDAO.getAllOrders();
        int totalOrders = allOrders.size();
        
        // Bekleyen siparişleri hesapla
        int pendingOrders = 0;
        for (Order order : allOrders) {
            if ("Beklemede".equals(order.getStatus())) {
                pendingOrders++;
            }
        }

        // JSP'ye verileri gönder
        request.setAttribute("totalProducts", totalProducts);
        request.setAttribute("totalCategories", totalCategories);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalOrders", totalOrders);
        request.setAttribute("pendingOrders", pendingOrders);

        request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
    }
}