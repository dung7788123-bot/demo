<%-- 
    Document   : form
    Created on : Jun 23, 2026, 11:49:04 AM
    Author     : ADMIN
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm col-md-8 mx-auto border-0">
    <div class="card-header ${isEdit ? 'bg-warning text-dark' : 'bg-info text-dark'} py-3 fw-bold">
        <h5 class="mb-0"><i class="bi bi-person-vcard-fill me-2"></i> ${isEdit ? 'Cập Nhật Hồ Sơ Sinh Viên' : 'Khai Báo Hồ Sơ Sinh Viên Mới'}</h5>
    </div>
    <div class="card-body p-4">
        <form:form action="${pageContext.request.contextPath}/students/${isEdit ? 'update' : 'save'}" method="post" modelAttribute="student">
            <div class="mb-3">
                <label class="form-label fw-semibold">Mã Số Sinh Viên (MSSV)</label>
                <form:input path="studentId" class="form-control" readonly="${isEdit}" placeholder="Ví dụ: 2100001234"/>
                <form:errors path="studentId" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Họ và Tên Sinh Viên</label>
                <form:input path="fullName" class="form-control" placeholder="Nhập đầy đủ họ tên sinh viên..."/>
                <form:errors path="fullName" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Chuyên Ngành Đào Tạo</label>
                <form:input path="major" class="form-control" placeholder="Ví dụ: Công nghệ thông tin, Quản trị kinh doanh"/>
                <form:errors path="major" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Email Sinh Viên (UEF)</label>
                <form:input path="email" type="email" class="form-control" placeholder="Ví dụ: dunglm21@st.uef.edu.vn"/>
                <form:errors path="email" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Số Điện Thoại Liên Lạc</label>
                <form:input path="phoneNumber" class="form-control" placeholder="Nhập số điện thoại..."/>
                <form:errors path="phoneNumber" cssClass="text-danger small d-block mt-1"/>
            </div>
            <hr class="my-4">
            <div class="d-flex gap-2 justify-content-end">
                <button type="submit" class="btn ${isEdit ? 'btn-warning fw-bold' : 'btn-info fw-bold'} px-4">
                    <i class="bi bi-check-circle-fill me-1"></i> Xác Nhận Lưu
                </button>
                <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary px-4">Hủy Bỏ</a>
            </div>
        </form:form>
    </div>
</div>