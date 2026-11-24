package com.bank.web;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@WebServlet(name = "WelcomeServlet", urlPatterns = {"/welcome"})
public class WelcomeServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy 'at' HH:mm:ss");
        String formattedDateTime = LocalDateTime.now().format(myFormatObj);

        try (PrintWriter writer = resp.getWriter()) {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang='en'>");
            writer.println("<HEAD>");
            writer.println("<title>Welcome - Banking Application</title>");
            writer.println("<link rel='stylesheet' href='css/style.css'>");
            writer.println("</HEAD>");
            writer.println("<body>");
            writer.write("<h1> Welcome to Banking Application</h1>");
            writer.println("<div class='card'>");
            writer.println("<p> Hello!</p>");
            writer.println("<p>" + formattedDateTime + "</p>");
            writer.println("</div>");
            writer.println("<ul>");
            writer.println("<nav>");
            writer.println("<li><a href='index.html'>Home Page</a></li>");
            writer.println("<li><a href='clients'>View All Clients</a></li>");
            writer.println("<li><a href='add-client.html'>Add New Client</a></li>");
            writer.println("</ul>");
            writer.println("</nav>");
            writer.println("</body>");
            writer.println("</HTML>");
        }
    }

    @Override
    public String getServletInfo() {
        return "Welcome Servlet";
    }

}
