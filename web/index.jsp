<%@ include file = "header.jsp" %>
    
        <form method="post" action="LoginForm">

            <p>ENTER username</p>
            <input type="text" name="username">
            <p>ENTER password</p>
            <input type="password" name="password">
            
            <p> </p>
            <input type="submit" name="submit" value="submit">
        </form>
        <a href="newjsp3.jsp">new user</a>
        <a href="FPW.jsp">Forgot password</a>
           
    


      <%@ include file = "footer.jsp" %>