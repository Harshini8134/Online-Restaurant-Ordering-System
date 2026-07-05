<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String contextPath = request.getContextPath();
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(contextPath + "/login");
    } else {
        response.sendRedirect(contextPath + "/cart");
    }
%>
