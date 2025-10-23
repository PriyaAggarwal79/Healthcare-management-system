
package Healthcare.Login;

import java.sql.*;

public class DBConnection {
    
    public Connection con;
   public Statement st;
    
   public DBConnection(){
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Healthcare","root","Priya2003_25");
            st=con.createStatement();
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
    }
   public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/Healthcare","root","Priya2003_25");
    }
    public static void main(String[] args){
        
        new DBConnection();
    }
            
}
