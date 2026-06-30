<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm col-md-8 mx-auto border-0">
    <div class="card-header ${isEdit ? 'bg-warning text-dark' : 'bg-success text-white'} py-3 fw-bold">
        <h5 class="mb-0"><i class="bi bi-file-earmark-person me-2"></i> ${isEdit ? 'Cập Nhật Hồ Sơ Giảng Viên' : 'Thêm Mới Hồ Sơ Giảng Viên'}</h5>
    </div>
    <div class="card-body p-4">
        <form:form action="${pageContext.request.contextPath}/advisors/${isEdit ? 'update' : 'save'}" method="post" modelAttribute="advisor">
            <div class="mb-3">
                <label class="form-label fw-semibold">Mã Số Giảng Viên</label>
                <form:input path="advisorId" class="form-control" readonly="${isEdit}" placeholder="Ví dụ: GV001"/>
                <form:errors path="advisorId" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Họ và Tên Giảng Viên</label>
                <form:input path="fullName" class="form-control" placeholder="Nhập đầy đủ họ tên..."/>
                <form:errors path="fullName" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Khoa Quản Lý</label>
                <form:input path="department" class="form-control" placeholder="Ví dụ: Khoa Công nghệ thông tin"/>
                <form:errors path="department" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Email Cơ Quan (UEF)</label>
                <form:input path="email" type="email" class="form-control" placeholder="tên@uef.edu.vn"/>
                <form:errors path="email" cssClass="text-danger small d-block mt-1"/>
            </div>
            <div class="mb-3">
                <label class="form-label fw-semibold">Số Điện Thoại</label>
                <form:input path="phoneNumber" class="form-control" placeholder="Nhập số điện thoại di động..."/>
                <form:errors path="phoneNumber" cssClass="text-danger small d-block mt-1"/>
            </div>
            <hr class="my-4">
            <div class="d-flex gap-2 justify-content-end">
                <button type="submit" class="btn ${isEdit ? 'btn-warning fw-bold' : 'btn-success'} px-4">
                    <i class="bi bi-save2-fill me-1"></i> Lưu Thông Tin
                </button>
                <a href="${pageContext.request.contextPath}/advisors" class="btn btn-secondary px-4">Quay lại</a>
            </div>
        </form:form>
    </div>
</div>