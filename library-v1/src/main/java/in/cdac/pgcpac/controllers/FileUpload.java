package in.cdac.pgcpac.controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/fileupload", 
        initParams = {
            @WebInitParam(name = "allowedFileSize", value = "20"),
            @WebInitParam(name = "allowedFileTypes", value="png, jpg")
        })
public class FileUpload extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException{
        PrintWriter out = response.getWriter();

        ServletConfig sconfig = getServletConfig();
        Integer fileSize = Integer.parseInt(sconfig.getInitParameter("allowedFileSize"));
        String allowedfileTypes =sconfig.getInitParameter("allowedFileTypes");
        System.out.println("Allowed File Size : "+fileSize);
        System.out.println("Allowed File Types : "+allowedfileTypes);
    }
}
