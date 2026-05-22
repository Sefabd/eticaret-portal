<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${empty sessionScope.loggedInUser or sessionScope.loggedInUser.role != 'ADMIN'}">
    <c:redirect url="/login"/>
</c:if>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>${product != null ? 'Ürün Güncelle' : 'Yeni Ürün Ekle'}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5 mb-5">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow">
                    <div class="card-header bg-success text-white">
                        <h4>${product != null ? 'Ürünü Düzenle' : 'Yeni Ürün Ekle'}</h4>
                    </div>
                    <div class="card-body">
                        
                        <c:if test="${not empty errorMessage}">
                            <div class="alert alert-danger">${errorMessage}</div>
                        </c:if>

                        <form action="${pageContext.request.contextPath}/admin/products" method="post">
                            <c:if test="${product != null}">
                                <input type="hidden" name="id" value="${product.id}">
                            </c:if>

                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="form-label">Ürün Adı *</label>
                                    <input type="text" class="form-control" name="name" value="${product.name}" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Kategori *</label>
                                    <select class="form-select" name="categoryId" required>
                                        <option value="">Seçiniz...</option>
                                        <c:forEach var="cat" items="${categories}">
                                            <option value="${cat.id}" ${product != null && product.categoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </div>

                            <div class="row mb-3">
                                <div class="col-md-4">
                                    <label class="form-label">Fiyat (₺) *</label>
                                    <input type="number" step="0.01" min="0.01" class="form-control" name="price" value="${product.price}" required>
                                </div>
                                <div class="col-md-4">
                                    <label class="form-label">Stok Miktarı *</label>
                                    <input type="number" min="0" class="form-control" name="stock" value="${product.stock}" required>
                                </div>
                                <div class="col-md-4">
                                    <label class="form-label">Görsel URL (İsteğe Bağlı)</label>
                                    <input type="url" class="form-control" name="imageUrl" value="${product.imageUrl}">
                                </div>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Ürün Açıklaması</label>
                                <textarea class="form-control" name="description" rows="4">${product.description}</textarea>
                            </div>

                            <div class="mb-3 form-check">
                                <input type="checkbox" class="form-check-input" id="isActive" name="isActive" 
                                       ${(product == null) or (product != null and product.active) ? 'checked' : ''}>
                                <label class="form-check-label" for="isActive">Ürün Satışa Açık Mı?</label>
                            </div>

                            <div class="d-flex justify-content-between mt-4">
                                <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-secondary">İptal</a>
                                <button type="submit" class="btn btn-success">Kaydet</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>