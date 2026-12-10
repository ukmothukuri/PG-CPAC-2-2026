package in.cdac.pgcpac.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;

import in.cdac.pgcpac.dao.DBOperations;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        String message = null;
        boolean loginStatus = false;
        PrintWriter out;
        String userEmail = request.getParameter("email");
        String userPassword = request.getParameter("userPassword");

        out = response.getWriter();
        //serverside validation
        if(userEmail == null || userEmail.isBlank()){
                message = "Email cannot be empty";
        }
        // else if(userEmail){ // regex to check the email pattern

        // }
        if(userPassword == null || userPassword.isBlank()){
                message = "Password cannot be empty";
        }
        // else if(userPassword){ // regex to check the password pattern

        // }

        // check with the database
        // if(userEmail.equals("abc@cdac.in") && userPassword.equals("cdac@1234")){
        //     loginStatus = true;
        // }

        DBOperations dbops = new DBOperations();
        loginStatus = dbops.checkUserLoginDetails(userEmail, userPassword);
                
        if(loginStatus)
        {
            //this is the place the session is getting created
            HttpSession session = request.getSession(true);
            out.print("Login is successful");
            out.print(session.getId());
            session.setAttribute("email", userEmail);
            response.sendRedirect("./welcome");

        } else
        {            
           request.setAttribute("errormsg", "Invalid Credentials");
           request.getRequestDispatcher("./Login.jsp").forward(request, response);
           // out.print("Invalid login details. Please try again.");
        }

    }

}
