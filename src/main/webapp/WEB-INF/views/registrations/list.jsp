<%-- 
    Document   : list
    Created on : Jun 23, 2026, 11:50:12 AM
    Author     : ADMIN
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm border-0">
    <div class="card-header bg-danger text-white d-flex justify-content-between align-items-center py-3 fw-bold">
        <h5 class="mb-0 fw-bold"><i class="bi bi-file-earmark-check-fill me-2"></i> Thẩm Định Đơn Đăng Ký Gia Nhập CLB</h5>
    </div>
    <div class="card-body p-4">
        <div class="table-responsive">
            <table class="table table-bordered table-hover align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th class="text-center" width="70">ID Đơn</th>
                        <th>Sinh Viên Ứng Tuyển</th>
                        <th>Câu Lạc Bộ Đăng Ký</th>
                        <th>Cấp Bậc Mong Muốn</th>
                        <th>Ngày Nộp Đơn</th>
                        <th>Trạng Thái</th>
                        <th class="text-center" width="180">Hành Động Xét Duyệt</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${registrations}">
                        <tr>
                            <td class="text-center text-muted fw-bold">${r.registrationId}</td>
                            <td><strong class="text-dark">${r.studentName}</strong> <small class="text-muted d-block">${r.studentId}</small></td>
                            <td class="fw-semibold text-primary">${r.clubName}</td>
                            <td><span class="badge bg-light text-dark border">${r.membershipType}</span></td>
                            <td>${r.registrationDate}</td>
                            <td>
                                <span class="badge ${r.status == 'Approved' ? 'bg-success' : (r.status == 'Rejected' ? 'bg-danger' : 'bg-warning text-dark')}">
                                    ${r.status}
                                </span>
                            </td>
                            <td class="text-center">
                                <c:if test="${r.status == 'Pending'}">
                                    <div class="d-flex gap-1 justify-content-center">
                                        <form action="${pageContext.request.contextPath}/registrations/admin/approve" method="post" class="d-inline">
                                            <input type="hidden" name="id" value="${r.registrationId}">
                                            <input type="hidden" name="status" value="Approved">
                                            <button type="submit" class="btn btn-success btn-sm fw-bold shadow-sm">Duyệt</button>
                                        </form>
                                        <form action="${pageContext.request.contextPath}/registrations/admin/approve" method="post" class="d-inline">
                                            <input type="hidden" name="id" value="${r.registrationId}">
                                            <input type="hidden" name="status" value="Rejected">
                                            <button type="submit" class="btn btn-danger btn-sm fw-bold shadow-sm">Từ chối</button>
                                        </form>
                                    </div>
                                </c:if>
                                <c:if test="${r.status != 'Pending'}">
                                    <span class="text-muted small fw-semibold"><i class="bi bi-lock-fill me-1"></i>Hồ sơ đã đóng</span>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>