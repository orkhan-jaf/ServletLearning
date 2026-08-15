package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    private final StudentRepository repository = new StudentRepository();


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        try {
            HttpSession session = request.getSession(false);

            if (session == null || session.getAttribute("username") == null){
                response.sendRedirect("login.jsp");
                return;
            }

            Cookie[] cookies = request.getCookies();

            if (cookies != null) {

                for (Cookie cookie : cookies) {

                    if ("username".equals(cookie.getName())) {

                        System.out.println(
                                "Cookie username = " + cookie.getValue()
                        );
                    }
                }
            }

            List<Student> students = repository.getAll();

            request.setAttribute("students", students);

            request.getRequestDispatcher("/students.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println("Database error!");
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        String ageParam = request.getParameter("age");

        if (name == null || ageParam == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Name and age are required");
            return;
        }

        int age = Integer.parseInt(ageParam);

        Student student = new Student(name, age);

        try {
            repository.save(student);

            response.setContentType("text/html");

            response.getWriter().println(
                    "Name: " + student.getName() + "<br>" +
                            "Age: " + student.getAge()
            );

        } catch (SQLException e) {
            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println("Database error!");
        }
    }
    @Override
    protected void doPut(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String age = request.getParameter("age");

        int studentId = Integer.parseInt(id);
        int studentAge = Integer.parseInt(age);

        Student student = new Student(studentId, name, studentAge);

        try {
            repository.update(student);

            response.setContentType("text/html");
            response.getWriter().println("Student updated!");

        } catch (SQLException e) {
            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println("Database error!");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException {

        String id = request.getParameter("id");

        int studentId = Integer.parseInt(id);

        try {
            repository.delete(studentId);

            response.setContentType("text/html");
            response.getWriter().println("Student deleted!");

        } catch (SQLException e) {
            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println("Database error!");
        }
    }

}

