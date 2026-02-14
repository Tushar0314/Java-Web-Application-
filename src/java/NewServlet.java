 

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class NewServlet extends HttpServlet {

 
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
      
        try (PrintWriter out = response.getWriter()) {
         out.println("Welcome");
        int n1=Integer.parseInt(request.getParameter("n1"));
         int n2=Integer.parseInt(request.getParameter("n2"));
         int sum=n1+n2;
         out.println("sum of two values="+sum);
         
         
        }
    }

  

}
