package org.example.jee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class HelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String designation = req.getParameter("designation");
        String[] skills = req.getParameterValues("skills");

        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);

        if (skills != null) {
            System.out.println("Tech Skills:");
            for (String skill : skills) {
                System.out.println(skill);
            }
        }

        resp.setContentType("text/html");

        PrintWriter writer = resp.getWriter();

        writer.println(
                "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<title>Response</title>" +
                        "</head>" +
                        "<body>" +
                        "<h3>Thank you for your response " + name + "</h3>" +
                        "</body>" +
                        "</html>"
        );
    }
}