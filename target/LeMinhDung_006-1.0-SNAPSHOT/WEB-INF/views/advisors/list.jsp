<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm border-0">
    <div class="card-header bg-success text-white d-flex justify-content-between align-items-center py-3">
        <h5 class="mb-0 fw-bold"><i class="bi bi-person-badge-fill me-2"></i> Danh Sách Giảng Viên Cố Vấn</h5>
        <a href="${pageContext.request.contextPath}/advisors/add" class="btn btn-light btn-sm text-success fw-bold shadow-sm">
            <i class="bi bi-plus-circle-fill me-1"></i> Thêm Cố Vấn Mới
        </a>
    </div>
    <div class="card-body p-4">
        <div class="table-responsive">
            <table class="table table-striped table-hover table-bordered align-middle mb-0">
                <thead class="table-dark">
                    <tr>
                        <th>Mã Giảng Viên</th>
                        <th>Họ và Tên Cố Vấn</th>
                        <th>Khoa Phụ Trách</th>
                        <th>Email Liên Hệ</th>
                        <th>Số Điện Thoại</th>
                        <th class="text-center" width="100">Thao Tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="a" items="${advisors}">
                        <tr>
                            <td><strong class="text-success">${a.advisorId}</strong></td>
                            <td class="fw-bold">${a.fullName}</td>
                            <td><span class="badge bg-light text-dark border">${a.department}</span></td>
                            <td><a href="mailto:${a.email}" class="text-decoration-none">${a.email}</a></td>
                            <td>${a.phoneNumber}</td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/advisors/edit/${a.advisorId}" class="btn btn-warning btn-sm fw-bold">
                                    <i class="bi bi-pencil-square"></i> Sửa
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>