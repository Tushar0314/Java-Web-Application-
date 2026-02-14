/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tushar.NewClass;

/**
 *
 * @author tusharbhaliya
 */
public class NewServlet2 extends HttpServlet {

  
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            out.println("Welcome");
            int userid= Integer.parseInt( request.getParameter("userid"));
            
            String name= request.getParameter("name");
            String emailid= request.getParameter("email");
            String contactinfo= request.getParameter("contactinfo");
            String username= request.getParameter("username");
            String password= request.getParameter("password");
            
           
       
            
                         NewClass obj = new NewClass();
    
 

                     obj.transaction("insert into userinfo1 values("+userid+",'"+name+"','"+emailid+"','"+contactinfo+"','"+username+"','"+password+"')");
                     response.sendRedirect("newjsp3.jsp");
                }
           
        }
}