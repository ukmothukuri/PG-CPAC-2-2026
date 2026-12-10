package in.cdac.pgcpac.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.cdac.pgcpac.dto.UserDetails;

public class DBOperations {

    public Connection getDBConnection()
    {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymgmt", "root", "cdac123");
            System.out.println("DB Connection is successful");
        } catch (ClassNotFoundException e) {        
            e.printStackTrace();
        } catch(SQLException sqlException){
            sqlException.printStackTrace();
        }
        return con;
    }

    public boolean checkUserLoginDetails(String email, String password)
    {
          Connection con = null;
          String originalPassword = null;
          String query = "select userpassword from userdetails where useremail=?";
          try{
                con = getDBConnection();
                PreparedStatement pStatement = con.prepareStatement(query);
                pStatement.setString(1, email);

                ResultSet rs = pStatement.executeQuery();
                while(rs.next()){
                     originalPassword = rs.getString("userpassword");                     
                }
                if(password.equals(originalPassword)){
                    // user exits in the db
                  return true;
                }                
          }
          catch(SQLException sqlException){
             sqlException.printStackTrace();
          }
          finally{
            if(con != null)
            {
                try {
                    con.close();
                } catch (SQLException e) {                
                    e.printStackTrace();
                }
            }
          }
          return false;


    }

    public void saveUserDetails(){

    }

    public UserDetails getUserDetailsByEmail(String email){
          Connection con = null;          
          String query = "select * from userdetails where useremail=?";
          UserDetails user = null;
          try{
                con = getDBConnection();
                PreparedStatement pStatement = con.prepareStatement(query); 
                pStatement.setString(1, email);       
                ResultSet rs = pStatement.executeQuery();
                
                while(rs.next())
                {
                    user = new UserDetails();
                    user.setUserName(rs.getString("username")); 
                    user.setUserEmail(rs.getString("useremail"));
                    user.setUserMobile(rs.getString("usermobile"));

                    System.out.println(user.toString());
                }                                
          }
          catch(SQLException sqlException){
             sqlException.printStackTrace();
          }
          finally{
            if(con != null)
            {
                try {
                    con.close();
                } catch (SQLException e) {                
                    e.printStackTrace();
                }
            }
          }
          return user;
    }


    public List<UserDetails> getAllUserDetails(){
          Connection con = null;          
          String query = "select * from userdetails";
          List<UserDetails> users = null;
          try{
                con = getDBConnection();
                PreparedStatement pStatement = con.prepareStatement(query);        
                ResultSet rs = pStatement.executeQuery();
                users = new ArrayList<>();
                while(rs.next())
                {
                    
                    UserDetails user = new UserDetails();
                    user.setUserName(rs.getString("username")); 
                    user.setUserEmail(rs.getString("useremail"));
                    user.setUserMobile(rs.getString("usermobile"));
                      
                    System.out.println(user.toString());
                    users.add(user);
                }                                
          }
          catch(SQLException sqlException){
             sqlException.printStackTrace();
          }
          finally{
            if(con != null)
            {
                try {
                    con.close();
                } catch (SQLException e) {                
                    e.printStackTrace();
                }
            }
          }
          return users;
    }


    public static void main(String[] args) {
        DBOperations dOperations = new DBOperations();
        // dOperations.getAllUserDetails();
        dOperations.getUserDetailsByEmail("abc@cdac.in");
    }
}
