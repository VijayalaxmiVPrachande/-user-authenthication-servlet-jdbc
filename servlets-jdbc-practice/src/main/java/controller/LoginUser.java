package controller;

import java.io.IOException;

import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.UserService;
@WebServlet("/login-user")
public class LoginUser extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserService service = new UserService();

        try {
            
            User user = service.getUser(email, password, getServletContext());

            if (user != null) {

                HttpSession session = req.getSession();
                session.setAttribute("user", user);

                
                resp.sendRedirect(req.getContextPath() + "/dashboard");

            } else {
                resp.sendRedirect("login.html");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("login.html");
        }
    }
}