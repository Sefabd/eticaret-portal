<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<c:if test="${empty sessionScope.loggedInUser or sessionScope.loggedInUser.role != 'ADMIN'}">
    <c:redirect url="/login"/>
</c:if>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Ürün Yönetimi</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Ürün Yönetimi</h2>
            <div>
                <a href="${pageContext.request.contextPath}/admin/products?action=new" class="btn btn-success">➕ Yeni Ürün Ekle</a>
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary">⬅ Panele Dön</a>
            </div>
        </div>

        <table class="table table-striped table-bordered shadow-sm align-middle">
            <thead class="table-dark">
                <tr>
                    <th>Görsel</th>
                    <th>Ürün Adı</th>
                    <th>Fiyat</th>
                    <th>Stok</th>
                    <th>Durum</th>
                    <th>İşlemler</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${products}">
                    <tr>
                        <td style="width: 80px;">
                            <c:if test="${not empty p.imageUrl}">
                                <img src="${p.imageUrl}" alt="${p.name}" style="height: 50px; object-fit: contain;">
                            </c:if>
                        </td>
                        <td>${p.name}</td>
                        <td>
                            <fmt:formatNumber value="${p.price}" type="currency" currencySymbol="₺" maxFractionDigits="2"/>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${p.stock > 10}"><span class="badge bg-success">${p.stock} Adet</span></c:when>
                                <c:when test="${p.stock > 0}"><span class="badge bg-warning text-dark">${p.stock} Adet (Kritik)</span></c:when>
                                <c:otherwise><span class="badge bg-danger">Tükendi</span></c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <span class="badge ${p.active ? 'bg-primary' : 'bg-secondary'}">${p.active ? 'Aktif' : 'Pasif'}</span>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/products?action=edit&id=${p.id}" class="btn btn-sm btn-primary">Düzenle</a>
                            <a href="${pageContext.request.contextPath}/admin/products?action=delete&id=${p.id}" class="btn btn-sm btn-danger" onclick="return confirm('Emin misiniz?');">Pasif Yap</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>