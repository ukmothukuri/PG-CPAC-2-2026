package in.cdac.pgcpac.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/welcome")
public class Welcome extends HttpServlet {
    // public void doPost(HttpServletRequest request, HttpServletResponse response)
    //         throws ServletException, IOException {
    //     PrintWriter out = response.getWriter();

    //     HttpSession session = request.getSession(false);
    //     if (session == null) {
    //         out.println("Your session is expired. Please login.");
    //     } else {
    //         String userEmail = (String) session.getAttribute("email");
    //         out.println("Hi " + userEmail);
    //         out.println("Welcome to our Library.");
    //     }
    // }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        HttpSession session = request.getSession();
        if (session == null || session.getAttribute("email") == null) {
            out.print("Your session is expired.");
        } else {
            request.getRequestDispatcher("./Welcome.jsp").include(request, response);
        }
    }

}
