package org.example.jee.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class Drive extends HttpServlet {
    Connection con=null;
    PreparedStatement stmp= null;
    ResultSet res= null;
    String url= "jdbc:mysql://localhost:3306/studentdb";
    String un="root";
    String pass="2004";
    @Override
    public void init() throws ServletException {
        try {
            // 1. Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create database connection
            con = DriverManager.getConnection(url, un, pass);

            System.out.println("Database connection established");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        resp.setContentType("text/html");
        PrintWriter writer=resp.getWriter();

        try{
            String query2 = "SELECT * FROM drives";
            Statement s1 = con.createStatement();
            ResultSet res2 = s1.executeQuery(query2);

            writer.println("<table border='2'>");
            writer.println("<tr><th>ID</th><th>Name</th></tr>");
            while(res2.next()){
                int id = res2.getInt("id");
                String name = res2.getString("name");

                System.out.println(id + " " + name); // debug

                writer.println("<tr>");
                writer.println("<td>" + id + "</td>");
                writer.println("<td>" + name + "</td>");
                writer.println("</tr>");
            }

            writer.println("</table>");

        }
        catch(Exception E){
            E.printStackTrace();
        }
    }
    }

