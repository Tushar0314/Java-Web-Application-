
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import tushar.NewClass;

public class FPW extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
                  
          
            String username= request.getParameter("username");
            String email= request.getParameter("email");
            int flag=0;
           
       
            
                         NewClass obj = new NewClass();
                         ResultSet rs = null;
        try{
            
                     rs=obj.fetchall("select * from userinfo1");
                     while(rs.next())
                     {
                       if(rs.getString("username").equals(username))
                       {
                           if(rs.getString("emailid").equals(email))
                           {
                             out.println("Your Password is"+rs.getString("password"));
                             flag=1;
                              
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