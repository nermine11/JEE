package com.bank.web;

import com.bank.model.Client;

import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


import static java.awt.Color.green;


@WebServlet(name = "ClientListServlet", urlPatterns = {"/clients"})
public class ClientListServlet extends HttpServlet{
    private final List<Client> clients = new CopyOnWriteArrayList<>();
    // plusierus instances peuvent acceder à la liste au meme temps
    Logger logger = Logger.getLogger(ClientListServlet.class.getName());
    public void init() throws ServletException {
        super.init();
        clients.add(new Client(1L, "John Smith", "john.smith@email.com", "+1-555-0101"));
        clients.add(new Client(2L, "Emma Johnson", "emma.j@email.com", "+1-555-0102"));
        clients.add(new Client(3L, "Michael Brown", "m.brown@email.com", "+1-555-0103"));
        clients.add(new Client(4L, "Sarah Davis", "sarah.davis@email.com", "+1-555-0104"));
        clients.add(new Client(5L, "James Wilson", "james.w@email.com", "+1-555-0105"));
    }

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try (PrintWriter writer = resp.getWriter()) {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang='en'>");
            writer.println("<HEAD>");
            writer.println("<title>Client Management</title>");
            writer.println("<link rel='stylesheet' href='css/style.css'>");
            writer.println("</HEAD>");
            writer.println("<body>");
            writer.write("<h1> Total Clients:" + clients.size()+ "</h1>");
            var message = req.getParameter("message");
            if(message.equals("success")) {
                writer.println("<div class='message success'>Client added successfully!</div>");
            }
            writer.println("<li><a href='add-client.html'>Add New Client</a></li>");
            writer.println("<table>");
            writer.println("<thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th></tr></thead>");
            writer.println("<tbody>");
            // List is empty, no client is found
            if(clients.isEmpty()) {
                writer.println("<div class='message info'>No client found</div>");
            }else {
                for (var client : clients) {
                    writer.println("<thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th></tr></thead>");
                    writer.write("<th> " + client.getId() + "</th>");
                    writer.write("<th> " + escapeHtml(client.getName()) + "</th>");
                    writer.write("<th> " + escapeHtml(client.getEmail()) + "</th>");
                    writer.write("<th> " + escapeHtml(client.getPhone()) + "</th>");
                }
            }
            writer.println("</tbody>");
            writer.println("</table>");
            writer.println("</body>");
            writer.println("</HTML>");
        }
    }

    private String escapeHtml(String text) {
        if (text == null){
            return "";
        }else{
            return text.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
        }
    }



    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        if (name == null  || email == null || phone == null || name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            resp.sendRedirect("add-client.html?error=missing");
            return;
        }else{
            var newId = clients.stream().mapToLong(Client::getId).max().orElse(0L) + 1L;
            var newClient = new Client(newId, name.trim(), email.trim(), phone.trim());
            clients.add(newClient);
            log("New client: " + newClient);
            resp.sendRedirect("clients?message=success");
        }
    }


    @Override
    public String getServletInfo() {
        return "ClientList Servlet";
    }

}

