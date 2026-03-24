package com.auth.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.auth.model.User;
import com.google.gson.Gson;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Gson gson = new Gson();
        User user = gson.fromJson(request.getReader(), User.class);
        response.setContentType("application/json");

        if (user.getEmail() != null && user.getEmail().contains("@")) {
            response.getWriter().write("{\"status\":\"success\", \"message\":\"Registration Successful\"}");
        } else {
            response.getWriter().write("{\"status\":\"error\", \"message\":\"Invalid Email format\"}");
        }
    }
}