<%-- 
    Document   : list
    Created on : Jun 23, 2026, 11:49:36 AM
    Author     : ADMIN
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm border-0">
    <div class="card-header bg-warning text-dark d-flex justify-content-between align-items-center py-3 fw-bold">
        <h5 class="mb-0 fw-bold"><i class="bi bi-calendar-check-fill me-2"></i> Lịch Sử Quyết Định Phân Công Cố Vấn</h5>
        <a href="${pageContext.request.contextPath}/assignments/add" class="btn btn-dark btn-sm fw-bold shadow-sm">
            <i class="bi bi-plus-square-fill me-1"></i> Tạo Quyết Định Mới
        </a>
    </div>
    <div class="card-body p-4">
        <div class="table-responsive">
            <table class="table table-bordered table-striped table-hover align-middle mb-0">
                <thead class="table-dark">
                    <tr>
                        <th width="80" class="text-center">ID</th>
                        <th>Tên Câu Lạc Bộ</th>
                        <th>Giảng Viên Phụ Trách Cố Vấn</th>
                        <th>Ngày Quyết Định Phân Công</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="as" items="${assignments}">
                        <tr>
                            <td class="text-center text-muted fw-bold">${as.id}</td>
                            <td>
                                <span class="badge bg-primary me-2">${as.clubCode}</span> 
                                <span class="fw-semibold">${as.clubName}</span>
                            </td>
                            <td>
                                <span class="badge bg-success me-2">${as.advisorId}</span> 
                                <span class="fw-semibold">${as.advisorName}</span>
                            </td>
                            <td class="text-secondary"><i class="bi bi-clock me-1"></i> ${as.assignmentDate}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
