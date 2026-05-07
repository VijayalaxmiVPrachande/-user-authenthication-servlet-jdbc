package controller;

import java.io.IOException;
import java.sql.SQLException;

import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;

@WebServlet("/register-user")
public class RegisterUser extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        //  Get form data
        String name = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        //  Create object
        User u = new User(name, email, password);

        UserService uService = new UserService();

        try {
            uService.createUser(u, getServletContext());

            resp.sendRedirect("login.html");

        } catch (ClassNotFoundException | SQLException e) {
        	e.printStackTrace();   
            req.getRequestDispatcher("register.html").forward(req, resp);

            return; 
        }
    }
}