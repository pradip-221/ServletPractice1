package com.practice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class practice1
 */
@WebServlet(description = "this is practice program", urlPatterns = { "/welcome" })

public class practice1 extends HttpServlet {

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		out.println("<h1>Welcome to servlet</h1>");
		out.println("<h1>Name: Pardip</>");
		out.println("<h1>Course: java full stack developer</h1>");
		out.println("<h1>Technology: java</h1>");
		
	}

}
