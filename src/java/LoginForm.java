
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.sql.ResultSet;
import tushar.NewClass;

public class LoginForm extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
  
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            int flag=0;
           
                         NewClass obj = new NewClass();
                         ResultSet rs = null;
        try{
                     rs=obj.fetchall("select * from userinfo1");
                     while(rs.next())
                     {
                       if(rs.getString("username").equals(username))
                       {
                           if(rs.getString("password").equals(password))
                           {
                             out.println("Successfully login");
                             
                             flag=1;
                               HttpSession session = request.getSession( );
                               session.setAttribute("User",username);
                               response.sendRedirect("ForgotPassword.jsp");
                           }
                       }
                     }
                          if(flag==0)
                           {
                               out.println("Invalid info");
                           }
                       }
              
        catch(Exception e)
        {
                        
        }
           
        }
    }
}