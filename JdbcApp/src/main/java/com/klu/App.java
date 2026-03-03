package com.klu;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )throws Exception
    {
    	 Class.forName("com.mysql.cj.jdbc.Driver");  //step-1 load driver class
    	 // String url = "jdbc:mysql://localhost:3306/sec51";
    	  //String username = "root";
    	  //String pwd = "Sai@30169";
    	  
    	  Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sec51","root","Sai@30169"); //step-2 Get the connection
    	  
    	  if(con != null) System.out.println("Connected....");
    	  else System.out.println("Not Connected...");
    	  String s2="insert into student values(30495,'naresh','naresh@gmail.com')";
    	  Statement smt=con.createStatement();
    	  int n=smt.executeUpdate(s2);
    	  System.out.println("values : "+n);

    }
}
