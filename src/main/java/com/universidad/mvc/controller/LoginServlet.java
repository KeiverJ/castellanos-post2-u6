package com.universidad.mvc.controller;

import com.universidad.mvc.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

/**
 * Controlador de autenticación. Maneja el login y logout de usuarios.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Usuarios en memoria (en producción se consulta la BD)
    private static final Map<String, String> CREDS = Map.of(
            "admin", "Admin123!",
            "viewer", "View456!");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Si ya hay sesión activa, redirigir directamente al inventario
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("usuarioActual") != null) {
            resp.sendRedirect(req.getContextPath() + "/productos");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user != null && CREDS.containsKey(user) && CREDS.get(user).equals(pass)) {
            // Credenciales correctas: crear sesión y guardar usuario
            HttpSession session = req.getSession(true);
            String rol = "admin".equals(user) ? "ADMIN" : "VIEWER";
            session.setAttribute("usuarioActual",
                    new Usuario(user, user + "@universidad.edu", rol));
            session.setMaxInactiveInterval(1800);
            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            // Credenciales incorrectas: mostrar error en el mismo formulario
            req.setAttribute("errorLogin", "Credenciales incorrectas. Intente de nuevo.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}