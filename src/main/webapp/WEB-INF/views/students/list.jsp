<%-- 
    Document   : list
    Created on : Jun 23, 2026, 11:48:49 AM
    Author     : ADMIN
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm border-0">
    <div class="card-header bg-info text-dark d-flex justify-content-between align-items-center py-3 fw-bold">
        <h5 class="mb-0 fw-bold"><i class="bi bi-people-fill me-2"></i> Quản Lý Danh Sách Sinh Viên</h5>
        <a href="${pageContext.request.contextPath}/students/add" class="btn btn-dark btn-sm fw-bold shadow-sm">
            <i class="bi bi-plus-circle-fill me-1"></i> Thêm Sinh Viên Mới
        </a>
    </div>
    <div class="card-body p-4">
        <div class="table-responsive">
            <table class="table table-hover table-striped table-bordered align-middle mb-0">
                <thead class="table-dark">
                    <tr>
                        <th>MSSV</th>
                        <th>Họ Và Tên</th>
                        <th>Chuyên Ngành Học</th>
                        <th>Email Sinh Viên</th>
                        <th>Số Điện Thoại</th>
                        <th class="text-center" width="100">Hành Động</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="s" items="${students}">
                        <tr>
                            <td><strong class="text-info">${s.studentId}</strong></td>
                            <td class="fw-semibold">${s.fullName}</td>
                            <td>${s.major}</td>
                            <td>${s.email}</td>
                            <td>${s.phoneNumber}</td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/students/edit/${s.studentId}" class="btn btn-warning btn-sm fw-bold">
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
