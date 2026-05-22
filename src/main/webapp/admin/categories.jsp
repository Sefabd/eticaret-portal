<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${empty sessionScope.loggedInUser or sessionScope.loggedInUser.role != 'ADMIN'}">
    <c:redirect url="/login"/>
</c:if>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Kategori Yönetimi</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Kategori Yönetimi</h2>
            <div>
                <a href="${pageContext.request.contextPath}/admin/categories?action=new" class="btn btn-success">➕ Yeni Kategori Ekle</a>
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary">⬅ Panele Dön</a>
            </div>
        </div>

        <table class="table table-striped table-bordered shadow-sm">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Kategori Adı</th>
                    <th>Açıklama</th>
                    <th>Durum</th>
                    <th>İşlemler</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cat" items="${categories}">
                    <tr>
                        <td>${cat.id}</td>
                        <td>${cat.name}</td>
                        <td>${cat.description}</td>
                        <td>
                            <c:choose>
                                <c:when test="${cat.active}">
                                    <span class="badge bg-success">Aktif</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge bg-danger">Pasif</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/categories?action=edit&id=${cat.id}" class="btn btn-sm btn-primary">Düzenle</a>
                            <a href="${pageContext.request.contextPath}/admin/categories?action=delete&id=${cat.id}" class="btn btn-sm btn-danger" onclick="return confirm('Bu kategoriyi pasif yapmak istediğinize emin misiniz?');">Sil (Pasif Yap)</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty categories}">
                    <tr>
                        <td colspan="5" class="text-center">Sistemde henüz kategori bulunmamaktadır.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>