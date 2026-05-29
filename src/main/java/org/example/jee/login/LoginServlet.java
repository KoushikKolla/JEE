package org.example.jee.login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import static java.awt.SystemColor.text;
import static javax.swing.text.html.parser.DTDConstants.ID;

public class LoginServlet extends HttpServlet {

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

        String username=req.getParameter("username");
        String password=req.getParameter("password");


        try{
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            stmp=con.prepareStatement(query);
            stmp.setString(1,username);
            stmp.setString(2,password);
            res=stmp.executeQuery();

            if(res.next()){
                req.getRequestDispatcher("/drive").forward(req,resp);
            }
            else{
              RequestDispatcher rd=req.getRequestDispatcher("/invalidlogin.html");
              rd.forward(req,resp);
            }
        }
        catch (Exception E){
            E.printStackTrace();
        }
    }

    @Override
    public void destroy() {
        try{
            res.close();
            stmp.close();
            con.close();
        }catch (Exception E){
            E.printStackTrace();
        }

    }
}
