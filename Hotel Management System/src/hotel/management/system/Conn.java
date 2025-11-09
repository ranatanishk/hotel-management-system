
package hotel.management.system;

import java.sql.*;

public class Conn {
    
    Connection C;
    Statement s;
    Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            C = DriverManager.getConnection("jdbc:mysql:///hotelmanagementsystem","root", "ranvijay123");
            s = C.createStatement();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
