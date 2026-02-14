<%-- 
    Document   : sum1
    Created on : Sep 9, 2025, 7:10:46 AM
    Author     : Admin
--%>

<%@page import="java.sql.SQLException"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<html>
    <head>
        <title>MY REGISTRATION PAGE</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>
        <%
            
            if(request.getParameter("submit")!=null)
            {
                String un=  request.getParameter("un");
                String pw =  request.getParameter("pw");
                 
                out.println("USERNAME="+un+ " PASSWORD="+pw);

                    Connection con=null;
                    Statement stmt=null;
                    
                
                try
                {
                    
                
                Class.forName("org.apache.derby.jdbc.ClientDriver");
                con = DriverManager.getConnection("jdbc:derby://localhost:1527/tushar","tushar","tushar");
                }
                catch(SQLException ex)
                {
                    
                }
                try
                {
                    stmt = con.createStatement();
                    int x = stmt.executeUpdate("insert into userinfo values('"+un+"','"+pw+"')");
                }
                catch(Exception ex)
                {
                    out.println("ERROR="+ex);
                }
                
            }
            
        %>
        <form method="post" action="">
            <p>ENTER USERNAME</p>
            <P><INPUT type="text" name="un"></P>
            <p>ENTER PASSWORD</p>
            <P><INPUT type="text" name="pw"></P>
            
                        <p> </p>
            <P><INPUT type="submit" name="submit" value="submit"></P>
            <a href="newjsp3.jsp">newjsp3>
            </a>
 
        </form>
        <a href="LoginForm1.jsp">Login</a>
    </body>
</html>