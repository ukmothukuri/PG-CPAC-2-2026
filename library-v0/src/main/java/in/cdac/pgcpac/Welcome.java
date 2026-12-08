package in.cdac.pgcpac;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/welcome")
public class Welcome extends HttpServlet 
{
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException{
        PrintWriter out = response.getWriter();
        
        String userEmail = request.getParameter("email");
        out.println("Hi "+userEmail);
        out.println("Welcome to our Library.");
    }

     public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException{
        PrintWriter out = response.getWriter();
        String userEmail = request.getParameter("email");
        out.println("Hi "+userEmail);
        out.println("Welcome to our Library.");
    }

}
