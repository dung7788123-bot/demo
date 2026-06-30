<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="card content-card shadow-sm max-width-form mx-auto">
    <div class="card-header ${isEdit ? 'bg-warning text-dark' : 'bg-success text-white'} py-3 fw-bold">
        <h5 class="mb-0"><i class="bi bi-file-earmark-text-fill me-2"></i> ${isEdit ? 'Cập Nhật Thông Tin Câu Lạc Bộ' : 'Đăng Ký Thành Lập Câu Lạc Bộ Mới'}</h5>
    </div>
    <div class="card-body p-4">
        <form:form action="${pageContext.request.contextPath}/clubs/${isEdit ? 'update' : 'save'}" method="post" modelAttribute="club">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Mã Câu Lạc Bộ</label>
                    <form:input path="clubCode" class="form-control" readonly="${isEdit}" placeholder="Ví dụ: CLB_IT"/>
                    <form:errors path="clubCode" cssClass="text-danger small d-block mt-1"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Tên Câu Lạc Bộ</label>
                    <form:input path="clubName" class="form-control" placeholder="Nhập tên CLB..."/>
                    <form:errors path="clubName" cssClass="text-danger small d-block mt-1"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Phân Loại Danh Mục</label>
                    <form:select path="category" class="form-select">
                        <form:option value="Academic" label="Học thuật & Nghiên cứu"/>
                        <form:option value="Sports" label="Thể dục thể thao"/>
                        <form:option value="Arts" label="Văn hóa nghệ thuật"/>
                    </form:select>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Ngày Thành Lập</label>
                    <form:input path="establishmentDate" type="date" class="form-control"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Giới Hạn Thành Viên</label>
                    <form:input path="maxMembers" type="number" class="form-control"/>
                    <form:errors path="maxMembers" cssClass="text-danger small d-block mt-1"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label fw-semibold d-block">Trạng Thái Hoạt Động</label>
                    <div class="mt-2">
                        <div class="form-check form-check-inline">
                            <form:radiobutton path="status" value="Open" class="form-check-input" id="statusOpen"/>
                            <label class="form-check-label" for="statusOpen">Mở đăng ký (Open)</label>
                        </div>
                        <div class="form-check form-check-inline">
                            <form:radiobutton path="status" value="Closed" class="form-check-input" id="statusClosed"/>
                            <label class="form-check-label" for="statusClosed">Tạm khóa (Closed)</label>
                        </div>
                    </div>
                </div>
                <div class="col-12">
                    <label class="form-label fw-semibold">Mô Tả Hoạt Động</label>
                    <form:textarea path="description" class="form-control" rows="3" placeholder="Tóm tắt tôn chỉ hoạt động..."/>
                </div>
            </div>
            <hr class="my-4">
            <div class="d-flex gap-2 justify-content-end">
                <button type="submit" class="btn ${isEdit ? 'btn-warning fw-bold' : 'btn-success'} px-4">
                    <i class="bi bi-save-fill me-1"></i> Lưu Dữ Liệu
                </button>
                <a href="${pageContext.request.contextPath}/clubs" class="btn btn-secondary px-4">Hủy bỏ</a>
            </div>
        </form:form>
    </div>
</div>