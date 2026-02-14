package tushar;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

 
public class NewClass {
        Connection con=null;
                  Statement stmt=null;
                  ResultSet rs=null;          
    public NewClass()
    {
                try
                {
                    
                Class.forName("org.apache.derby.jdbc.ClientDriver");
                con = DriverManager.getConnection("jdbc:derby://localhost:1527/tushar","tushar","tushar");
                }
                catch(Exception ex)
                {
                    
                }
    }
    
    public void transaction(String str)    // insert, update, delete
    {
                        try
                {
                    stmt = con.createStatement();
                    int x = stmt.executeUpdate(str);
                }
                catch(Exception ex)
                {
                   System.out.println(ex); 
                }
    } 
    public ResultSet fetchall(String str) throws SQLException
            
    {
                        try
                {
                    stmt = con.createStatement();
                    rs = stmt.executeQuery(str);   // SELECT QUERY 
                }
                catch(Exception ex)
                {
                    
                }
                        return rs;

    }
    
}