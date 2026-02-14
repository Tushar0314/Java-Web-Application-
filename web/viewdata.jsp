<%-- 
    Document   : viewdata
    Created on : Sep 24, 2025, 7:05:59 AM
    Author     : Admin
--%>

<%@page import="java.sql.ResultSet"%>
<%@page import="tushar.NewClass"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
       <%
          NewClass obj = new NewClass();
          ResultSet rs = null;
          rs = obj.fetchall("select * from userinfo");
          while(rs.next())
          {
           out.println("Username ="+rs.getString(1));
           out.println("Password ="+rs.getString(2));
           
          }

       %>
       <%
           
          rs = obj.fetchall("select * from userinfo");
          %>
          <table border="1" bgcolor="pink"><tr><td>USERNAME</td><TD>PASSWORD</TD></tr>
              
          <%
              while(rs.next())
          {
          %>
          <TR><TD><%=rs.getString(1)%></TD><Td><%=rs.getString(2)%></Td></TR>
           <%
          }
%>

          </table>
       
    </body>
</html>