package com.eticaret.controller;

import com.eticaret.dao.ProductDAO;
import com.eticaret.model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/product")
public class ProductDetailServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        
        // Eğer URL'de bir ID varsa o ürünü veritabanından çek
        if (idParam != null && !idParam.isEmpty()) {
            int productId = Integer.parseInt(idParam);
            Product product = productDAO.getProductById(productId);
            
            // Ürün bulunduysa detay sayfasına (JSP'ye) yönlendir
            if (product != null) {
                request.setAttribute("product", product);
                request.getRequestDispatcher("product-detail.jsp").forward(request, response);
                return;
            }
        }
        
        // Ürün bulunamazsa veya ID yoksa ana sayfaya geri at
        response.sendRedirect(request.getContextPath() + "/home");
    }
}