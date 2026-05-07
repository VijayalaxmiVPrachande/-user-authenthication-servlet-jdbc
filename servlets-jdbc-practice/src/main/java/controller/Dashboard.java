package controller;

import java.io.IOException;

import entity.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class Dashboard extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);

        // 🔒 session check
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        resp.setContentType("text/html");

        resp.getWriter().println(
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "<meta charset='UTF-8'>" +
            "<title>Dashboard</title>" +

            "<style>" +
            "body{" +
            "font-family:Arial;" +
            "background:linear-gradient(to right,#74ebd5,#ACB6E5);" +
            "display:flex;" +
            "justify-content:center;" +
            "align-items:center;" +
            "height:100vh;" +
            "margin:0;" +
            "}" +

            ".container{" +
            "background:white;" +
            "padding:30px;" +
            "width:350px;" +
            "border-radius:10px;" +
            "box-shadow:0 0 10px gray;" +
            "text-align:center;" +
            "}" +

            ".box{" +
            "background:#f2f2f2;" +
            "padding:12px;" +
            "margin:10px 0;" +
            "border-radius:5px;" +
            "}" +

            "</style>" +
            "</head>" +

            "<body>" +
            "<div class='container'>" +

            "<h2>Dashboard</h2>" +

            "<div class='box'>Name: " + user.getUsername() + "</div>" +
            "<div class='box'>Email: " + user.getEmail() + "</div>" +
            "<div class='box'>User ID: " + user.getId() + "</div>" +

            // 🔥 BUTTONS SECTION
            "<div style='margin-top:20px;'>" +

            "<a href='index.html' " +
            "style='display:inline-block;margin-right:10px;padding:10px;" +
            "background:#2196F3;color:white;text-decoration:none;border-radius:5px;'>" +
            "Back to Home</a>" +

            "<a href='logout' " +
            "style='display:inline-block;padding:10px;" +
            "background:#f44336;color:white;text-decoration:none;border-radius:5px;'>" +
            "Logout</a>" +

            "</div>" +

            "</div>" +
            "</body>" +
            "</html>"
        );
    }
}