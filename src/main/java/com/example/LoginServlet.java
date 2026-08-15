package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Cookie;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserRepository repository = new UserRepository();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            boolean success = repository.login(username, password);

            response.setContentType("text/html");

            if (success) {

                request.getSession().setAttribute("username", username);

                Cookie cookie = new Cookie("username", username);

                response.addCookie(cookie);

                response.getWriter().println(
                        "Login successful!"
                );


            } else {

                response.getWriter().println(
                        "Invalid username or password!"
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                    "Database error!"
            );
        }
    }
}