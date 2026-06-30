<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Hệ Thống Quản Lý Câu Lạc Bộ Sinh Viên</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
              rel="stylesheet">

        <style>
            body{
                background:#f8f9fa;
            }

            .page-title{
                font-weight:600;
                margin-bottom:20px;
            }

            .card{
                border-radius:12px;
                box-shadow:0 2px 8px rgba(0,0,0,.08);
            }

            .navbar-brand{
                font-weight:bold;
            }

            .table th{
                background:#f1f3f5;
            }

            .footer{
                margin-top:30px;
                padding:15px;
                text-align:center;
                color:#6c757d;
                border-top:1px solid #dee2e6;
                background:white;
            }
        </style>
    </head>

    <body>

        <jsp:include page="header.jsp"/>

        <div class="container mt-4">
            <jsp:include page="${body}"/>
        </div>

        <div class="