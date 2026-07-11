package bankmanagementsystem.login;

import java.sql.*;

public class Conn{
    
    Connection c;
    Statement s;
    public Conn(){
        try{
            //c = DriverManager.getConnection("jdbc:mysql://localhost:3306");
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "323892Force@");
            s = c.createStatement();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
            
    public static void main(String[] args){
        
    }
}

//JDBC connection
// step1: Register the Driver
// step2: Create connection
// step3: Create Statement
// step4: Execute Query
// step5: Close Connection