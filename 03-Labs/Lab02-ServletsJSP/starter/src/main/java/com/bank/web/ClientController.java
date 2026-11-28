package com.bank.web;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import com.bank.model.Client;
import com.bank.model.Account;
import com.bank.service.ClientService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import static java.rmi.server.LogStream.log;
/*
NO contenu with filters ( cuz doFilter not in each? no)
yes contenu without filters
 */



/**
 * Controller servlet for managing clients.
 * Handles all client-related HTTP requests.
 * Uses JavaBeans pattern (no CDI).
 *
 * TODO: Implement the MVC controller pattern:
 * 1. Complete init() method
 * 2. Implement doGet() routing
 * 3. Implement doPost() form handling
 * 4. Add helper methods for each action
 */
@WebServlet(
    name = "ClientController",
    urlPatterns = {"/clients", "/client"},
    loadOnStartup = 1
)
public class ClientController extends HttpServlet {

    private ClientService clientService;

    // Configuration properties (read from ServletContext init parameters)
    private int defaultPageSize;
    private boolean deletionEnabled;
    private String appName;
    private static Logger logger = Logger.getLogger(String.valueOf(ClientController.class));

    /**
     * Initialize the servlet.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Create ClientService instance (JavaBean)
     * 2. Read configuration from ServletContext init parameters
     * 3. Add some sample data for testing
     * 4. Log initialization message
     */
    @Override
    public void init() throws ServletException {
        super.init();

        // TODO: Initialize clientService (JavaBean)
        clientService = new ClientService();

        // TODO: Read configuration from ServletContext
        // Example:
        // servlet context?
        String pageSizeParam = getServletContext().getInitParameter("web.pagination.default.size");
        defaultPageSize = (pageSizeParam != null) ? Integer.parseInt(pageSizeParam) : 10;
        String deletionParam = getServletContext().getInitParameter("feature.client.deletion.enabled");
        deletionEnabled = deletionParam == null || Boolean.parseBoolean(deletionParam);
        // app name
        appName = getServletContext().getInitParameter("app.name");
        if (appName == null) {
            appName = "Banking app";
        }
        // TODO: Add sample data
        // Create 3-5 sample clients with accounts
        clientService.initializeSampleData();
        log("ClientController initialized successfully");
    }

    /**
     * Handle GET requests.
     * come form query string
     * GET /myapp/client?action=v   HTTP/1.1
     * Routes to appropriate handler based on action parameter.
     * TODO: Implement routing logic
     * Actions:
     * - null or "list": show client list
     * - "view": show client details
     * - "new": show empty form
     * - "edit": show form with client data
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String path = req.getServletPath();
        try {
            // message="created" est dans l'objet requete, moyen de simple de passer une valuer du contexte d'une requte au contexte d'une autre requte
            // on parle de memoire qui fonctionne dans le cycle de vie d'une requete
            if ("/clients".equals(path)) {
                listClients(req, resp);
            } else if ("/client".equals(path)) {
                if ("list".equals(action)) {
                    // sendRedirect?
                    resp.sendRedirect(req.getContextPath() + "/clients");
                } else if ("view".equals(action)) {
                    viewClient(req, resp);
                } else if ("new".equals(action)) {
                    showForm(req, resp, null);
                } else if ("edit".equals(action)) {
                    editClient(req, resp);
                } else {
                    // Status code (400) indicating the request sent by the client was syntactically incorrect.
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action: " + action);
                }
            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            log("Error in doGet", e);
            req.setAttribute("error", "An error occurred: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }

    }


    /**
     * Handle POST requests.
     * Processes form submissions.
     * come from request body, like a form
     * POST /myapp/client HTTP/1.1
     * TODO: Implement form handling
     * Actions:
     * - "create": create new client
     * - "update": update existing client
     * - "delete": delete client
     * Use PRG pattern (Post-Redirect-Get) ?
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        // TODO: Implement form handling
        try {
            if ("create".equals(action)) {
                createClient(req, resp);
            } else if (action.equals("update")) {
                updateClient(req, resp);
            } else if (action.equals("delete")) {
                deleteClient(req, resp);
            } else {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action: " + action);
            }
        } catch (Exception e) {
            log("Error in doPost", e);
            req.setAttribute("error", "An error occurred: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }


    }

    /**
     * Display list of all clients.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Get all clients from service
     * 2. Set clients as request attribute
     * 3. Set other attributes (appName, deletionEnabled)
     * 4. Forward to client-list.jsp
     */
    private void listClients(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // TODO: Get clients from service
        var clients = clientService.findAll();

        // TODO: Set attributes
        // what setting attributes does?
        // attribut rajouté à la requete mais dans la requete ya message=created
        // je l'ai passé en parametre
        req.setAttribute("clients", clients);
        req.setAttribute("appName", appName);
        req.setAttribute("deletionEnabled", deletionEnabled);
        // TODO: Forward to JSP
        // Forwards a request from a servlet to another resource, what this do?
        req.getRequestDispatcher("/WEB-INF/views/client-list.jsp").forward(req, resp);
    }

    /**
     * Display details of a specific client.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Get id parameter
     * 2. Find client by ID
     * 3. If not found, send 404 error
     * 4. Set client as request attribute
     * 5. Forward to client-details.jsp
     */
    private void viewClient(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // TODO: Get id parameter and parse to Long
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Client ID is required");
            return;
        }
        try {
            // TODO: Find client
            Long id = Long.parseLong(idParam);
            var client = clientService.findById(id);
            // TODO: Check if found
            if(client == null){
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client not found");
                return;
            }
            // TODO: Set attribute and forward
            req.setAttribute("client", client);
            req.getRequestDispatcher("/WEB-INF/views/client-details.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid client ID");
        }

    }
    /**
     * Show form for editing a client.
     * from solution since it's not in the enoncé
     */
    private void editClient(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        var idParam = req.getParameter("id");

        if (idParam == null || idParam.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Client ID is required");
            return;
        }
        try {
            var id = Long.parseLong(idParam);
            var client = clientService.findById(id);

            if (client == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client not found");
                return;
            }
            showForm(req, resp, client);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid client ID");
        }
    }
    /**
     * Show form for creating/editing client.
     *
     * TODO: Implement this method
     * Steps:
     * 1. If editing, get id and find client
     * 2. Set client as attribute (null for new)
     * 3. Forward to client-form.jsp
     */
    private void showForm(HttpServletRequest req, HttpServletResponse resp, Client client)
            throws ServletException, IOException {

        req.setAttribute("client", client);
        req.getRequestDispatcher("/WEB-INF/views/client-form.jsp").forward(req, resp);

    }

    /**
     * Create a new client.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Get form parameters (name, email)
     * 2. Validate input
     * 3. Create Client object
     * 4. Save using service
     * 5. Redirect to list with success message (PRG pattern)
     */
    private void createClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        //  Get parameters
        var name = req.getParameter("name");
        var email = req.getParameter("email");
        // Validate
        if (name == null || name.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/client?action=new&error=name_required");
            return;
        }
        if (email == null || email.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/client?action=new&error=email_required");
            return;
        }

        //  Create and save
        Client client = new Client(name.trim(), email.trim());
        clientService.create(client);

        //  Redirect (PRG pattern)
        // ? how to know to redirect towards what
        resp.sendRedirect(req.getContextPath() + "/clients?message=created");

    }

    /**
     * Update an existing client.
     * redirect where
     *
     * TODO: Implement this method
     * Similar to createClient but:
     * 1. Get id parameter
     * 2. Find existing client
     * 3. Update fields
     * 4. Save using service
     * 5. Redirect to list
     */
    private void updateClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        // TODO: Get id parameter and parse to Long
        var idParam = req.getParameter("id");
        var name = req.getParameter("name");
        var email = req.getParameter("email");

        // from correction
        var errors = validateUpdateInput(idParam, name, email);
        if (!errors.isEmpty()) {
            handleValidationErrors(req, resp, "edit", idParam, errors);
            return;
        }
        // TODO: Find client
        var id = Long.parseLong(idParam);
        var client = clientService.findById(id);

        // TODO: Check if found
        if(client == null){
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client not found");
            return;
        }

        //Update client
        client.setName(name.trim());
        client.setEmail(email.trim());
        clientService.update(client);

        // Redirect where?
        resp.sendRedirect(req.getContextPath() + "/clients?message=created");

        var params = new HashMap<String, String>();
        params.put("message", "updated");
        // "/client?action="view"&id=42&message=updated
        resp.sendRedirect(buildRedirectUrl(req.getContextPath(), "view", id, params));

    }

    private Map<String, String> validateUpdateInput(String idParam, String name, String email) {
        Map<String, String> errors = new HashMap<>();

        if (idParam == null || idParam.trim().isEmpty()) {
            errors.put("id", "required");
        }
        if (name == null || name.trim().isEmpty()) {
            errors.put("name", "required");
        }
        if (email == null || email.trim().isEmpty()) {
            errors.put("email", "required");
        }

        return errors;
    }

    private void handleValidationErrors(HttpServletRequest req, HttpServletResponse resp, String action, String id, Map<String, String> errors) throws IOException {

        if (errors.containsKey("id")) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Client ID is required");
            return;
        }

        var params = new HashMap<String, String>();
        for (var entry : errors.entrySet()) {
            params.put("error", entry.getKey() + "_" + entry.getValue());
        }

        resp.sendRedirect(buildRedirectUrl(req.getContextPath(), action,
                id != null ? Long.parseLong(id) : null, params));
    }

    // from solution since the enoncé does not specify how to write the path
    private String buildRedirectUrl(String contextPath, String action, Long id, Map<String, String> params) {
        var url = new StringBuilder(contextPath);
        url.append("/client?action=").append(action);
        if (id != null) {
            url.append("&id=").append(id);
        }
        for (var entry : params.entrySet()) {
            url.append("&").append(entry.getKey()).append("=").append(entry.getValue());
        }
        return url.toString();
    }
    /**
     * Delete a client.
     *
     * TODO: Implement this method
     * Steps:
     * 1. Check if deletion is enabled (deletionEnabled)
     * 2. Get id parameter
     * 3. Delete using service
     * 4. Redirect to list
     */
    private void deleteClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        // TODO: Implement delete logic
        if (!deletionEnabled) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Client deletion is disabled");
            return;
        }

        var idParam = req.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Client ID is required");
            return;
        }

        //delete
        var id = Long.parseLong(idParam);
        var deleted = clientService.delete(id);
        if (deleted) {
            resp.sendRedirect(req.getContextPath() + "/clients?message=deleted");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Client not found");
        }
    }

    /**
     * Cleanup resources.
     */
    @Override
    public void destroy() {
        super.destroy();
    }
}

