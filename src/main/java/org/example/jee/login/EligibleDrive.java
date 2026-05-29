package org.example.jee.login;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;

public class EligibleDrive extends HttpServlet {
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
        String username=req.getParameter("username");
        String password= req.getParameter("password");
        try {
        String query="SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement stmp2=con.prepareStatement(query);
            stmp2.setString(1,username);
            stmp2.setString(2,password);
            ResultSet res1=stmp2.executeQuery();
            res1.next();




        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
