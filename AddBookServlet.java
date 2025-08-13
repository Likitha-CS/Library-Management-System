package com.example.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {
    private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String USER = "root"; // change if needed
    private static final String PASS = "cslikitha"; // change if needed

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String title = request.getParameter("title");
        String author = request.getParameter("author");
        int year = Integer.parseInt(request.getParameter("year"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String sql = "INSERT INTO books (title, author, year) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, year);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                out.println("<html><body>");
                out.println("<h2>Book Added Successfully!</h2>");
                out.println("<a href='addbook.html'>Add Another</a> | <a href='index.html'>Home</a>");
                out.println("</body></html>");
            } else {
                out.println("<html><body><h2>Failed to Add Book</h2></body></html>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
