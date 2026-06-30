<%-- 
    Document   : form
    Created on : Jun 23, 2026, 11:49:51 AM
    Author     : ADMIN
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm col-md-8 mx-auto border-0">
    <div class="card-header bg-dark text-white py-3 fw-bold">
        <h5 class="mb-0"><i class="bi bi-link-45deg me-1"></i> Thiết Lập Cặp Phân Công Cố Vấn</h5>
    </div>
    <div class="card-body p-4">
        <form:form action="${pageContext.request.contextPath}/assignments/save" method="post" modelAttribute="assignment">
            <div class="mb-3">
                <label class="form-label fw-semibold">Chọn Câu Lạc Bộ</label>
                <form:select path="clubCode" class="form-select">
                    <form:option value="" label="-- Click chọn Câu Lạc Bộ cần gán --"/>
                    <c:forEach var="c" items="${clubs}">
                        <form:option value="${c.clubCode}" label="${c.clubName} (${c.clubCode})"/>
                    </c:forEach>
                </form:select>
                <form:errors path="clubCode" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Chọn Giảng Viên Cố Vấn</label>
                <form:select path="advisorId" class="form-select">
                    <form:option value="" label="-- Click chọn Giảng viên phụ trách --"/>
                    <c:forEach var="a" items="${advisors}">
                        <form:option value="${a.advisorId}" label="${a.fullName} [${a.department}]"/>
                    </c:forEach>
                </form:select>
                <form:errors path="advisorId" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Ngày Bắt Đầu Hiệu Lực</label>
                <form:input path="assignmentDate" type="date" class="form-control"/>
                <form:errors path="assignmentDate" cssClass="text-danger small d-block mt-1"/>
            </div>
            <hr class="my-4">
            <div class="d-flex gap-2 justify-content-end">
                <button type="submit" class="btn btn-success fw-bold px-4">
                    <i class="bi bi-check-lg me-1"></i> Ký Quyết Định
                </button>
                <a href="${pageContext.request.contextPath}/assignments" class="btn btn-secondary">Hủy</a>
            </div>
        </form:form>
    </div>
</div>