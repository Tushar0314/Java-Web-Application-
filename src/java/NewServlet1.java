

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tushar.NewClass;

public class NewServlet1 extends HttpServlet { 

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
           String un=request.getParameter("n1");
           String pw=request.getParameter("n2");          
           NewClass obj = new NewClass();
           out.println("USERNAME="+un+"PASSWORD="+pw);
           obj.transaction("insert into userinfo values('"+un+"','"+pw+"')");
       response.sendRedirect("newjsp1.jsp");           
        }
    } 
}
