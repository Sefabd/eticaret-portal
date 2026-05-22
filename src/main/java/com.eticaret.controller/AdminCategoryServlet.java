package com.eticaret.controller;

import com.eticaret.dao.CategoryDAO;
import com.eticaret.model.Category;
import com.eticaret.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/categories")
public class AdminCategoryServlet extends HttpServlet {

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
        if (action == null) {
            action = "list";
        }

        if (action.equals("new")) {
            // Yeni kategori ekleme formunu göster
            request.getRequestDispatcher("/admin/category-form.jsp").forward(request, response);
        } else if (action.equals("edit")) {
            // Güncellenecek kategoriyi bul ve forma gönder
            int id = Integer.parseInt(request.getParameter("id"));
            Category category = categoryDAO.getCategoryById(id);
            request.setAttribute("category", category);
            request.getRequestDispatcher("/admin/category-form.jsp").forward(request, response);
        } else if (action.equals("delete")) {
            // Kategoriyi pasif yap (Soft Delete) 
            int id = Integer.parseInt(request.getParameter("id"));
            categoryDAO.deleteCategory(id);
            response.sendRedirect(request.getContextPath() + "/admin/categories");
        } else {
            // Varsayılan: Tüm kategorileri listele 
            List<Category> categories = categoryDAO.getAllCategories();
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/admin/categories.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        boolean isActive = request.getParameter("isActive") != null; // Checkbox seçiliyse true

        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        category.setActive(isActive);

        if (idParam == null || idParam.isEmpty()) {
            // Yeni Kategori Ekleme 
            categoryDAO.addCategory(category);
        } else {
            // Mevcut Kategoriyi Güncelleme 
            category.setId(Integer.parseInt(idParam));
            categoryDAO.updateCategory(category);
        }

        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }
}