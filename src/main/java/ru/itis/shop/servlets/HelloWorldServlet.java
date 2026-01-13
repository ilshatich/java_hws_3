package ru.itis.shop.servlets;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HelloWorldServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String query = request.getParameter("q");

        if (query != null) {
            response.setContentType("text/html");
            response.getWriter().println("<h1>Query:</h1>");
            response.getWriter().println("<h2>" + query + "</h2>");
            response.getWriter().println("<h3> Bye Bye </h3>");
        }

    }
}
