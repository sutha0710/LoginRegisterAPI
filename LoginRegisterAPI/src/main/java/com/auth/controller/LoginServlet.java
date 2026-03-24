package com.auth.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.auth.model.User;
import com.google.gson.Gson;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Gson gson = new Gson();
        User user = gson.fromJson(request.getReader(), User.class);
        response.setContentType("application/json");

        // ONLY this specific user is allowed
        if ("suthamathi.2405150@srec.ac.in".equals(user.getEmail()) && "1234".equals(user.getPassword())) {
            response.getWriter().write("{\"status\":\"success\", \"message\":\"Welcome!\"}");
        } else if (!"suthamathi.2405150@srec.ac.in".equals(user.getEmail())) {
            response.getWriter().write("{\"status\":\"error\", \"message\":\"User not registered.\"}");
        } else {
            response.getWriter().write("{\"status\":\"error\", \"message\":\"Incorrect Password.\"}");
        }
    }
}