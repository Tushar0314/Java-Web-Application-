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
public class Changepassword extends HttpServlet {



    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) 
        {
       String un= request.getParameter("un");
       String opw=request.getParameter("opw");
           String npw=request.getParameter("npw");
           out.println(un+" "+opw+" "+npw);
                   
           NewClass obj = new NewClass();
           obj.transaction("update userinfo1 set password='"+npw+"' where username = '"+un+"' and password='"+opw+"'");
       }
    }   
}
