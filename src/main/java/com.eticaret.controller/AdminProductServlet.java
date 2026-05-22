package com.eticaret.controller;

import com.eticaret.dao.CategoryDAO;
import com.eticaret.dao.ProductDAO;
import com.eticaret.model.Category;
import com.eticaret.model.Product;
import com.eticaret.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/products")
public class AdminProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null || !"ADMIN".equals(loggedInUser.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        if (action.equals("new")) {
            // Formda dropdown için kategorileri gönder [cite: 86]
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/admin/product-form.jsp").forward(request, response);
        } else if (action.equals("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("product", productDAO.getProductById(id));
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/admin/product-form.jsp").forward(request, response);
        } else if (action.equals("delete")) {
            // Ürünü pasif yap [cite: 81]
            int id = Integer.parseInt(request.getParameter("id"));
            Product p = productDAO.getProductById(id);
            if (p != null) {
                p.setActive(false);
                productDAO.updateProduct(p);
            }
            response.sendRedirect(request.getContextPath() + "/admin/products");
        } else {
            request.setAttribute("products", productDAO.getAllProducts());
            request.getRequestDispatcher("/admin/products.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String categoryIdParam = request.getParameter("categoryId");
        String description = request.getParameter("description");
        String priceParam = request.getParameter("price");
        String stockParam = request.getParameter("stock");
        String imageUrl = request.getParameter("imageUrl");
        boolean isActive = request.getParameter("isActive") != null;

        // Sunucu Tarafı Doğrulama (Server-side Validation) 
        if (name == null || name.trim().isEmpty() || categoryIdParam == null || categoryIdParam.isEmpty() || priceParam == null || stockParam == null) {
            request.setAttribute("errorMessage", "Lütfen tüm zorunlu alanları doldurun.");
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/admin/product-form.jsp").forward(request, response);
            return;
        }

        double price = Double.parseDouble(priceParam);
        int stock = Integer.parseInt(stockParam);

        // Özel kurallar [cite: 86]
        if (price <= 0 || stock < 0) {
            request.setAttribute("errorMessage", "Fiyat 0'dan büyük olmalı, stok miktarı ise negatif olamaz.");
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/admin/product-form.jsp").forward(request, response);
            return;
        }

        Product product = new Product();
        product.setName(name);
        product.setCategoryId(Integer.parseInt(categoryIdParam));
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setImageUrl(imageUrl);
        product.setActive(isActive);

        if (idParam == null || idParam.isEmpty()) {
            productDAO.addProduct(product);
        } else {
            product.setId(Integer.parseInt(idParam));
            productDAO.updateProduct(product);
        }

        response.sendRedirect(request.getContextPath() + "/admin/products");
    }
}