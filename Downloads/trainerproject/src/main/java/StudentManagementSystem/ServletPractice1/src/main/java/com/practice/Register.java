package com.practice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Register")
public class Register extends HttpServlet {
       
   	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		String name = request.getParameter("username");
		
		String email = request.getParameter("email");
		
		int age = Integer.parseInt(request.getParameter("age"));
		
		PrintWriter out = response.getWriter();
		
		out.println("<h1>Student Registration</h1>");
		out.println("<h1> Name : " + name + "</h1>");
		out.println("<h1> Email : " + email + "</h1>");
		out.println("<h1> Age : " + age + "</h1>");
		
			
	}
}
