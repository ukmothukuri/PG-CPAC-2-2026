<html>
    <script>
      function validateFields(){
        var userEmail = document.getElementById("userEmail").value;
        var userPassword = document.getElementById("userPassword").value;
        if(userEmail === "" || userEmail.length() === 0){
          alert("Please enter the email");
          return false;
        }
        else if(userPassword === "" || userPassword.length() === 0){
           alert("Please enter the password");
           return false;
        }
        else{
             return true;
        }
      }

    </script>
    <%@ include file="Header.jsp" %>
    <hr>

    <%
        String errorMessage = "";
        if(request.getAttribute("errormsg") != null){
            errorMessage = (String)request.getAttribute("errormsg");
        }
    %>
    
    <%@ include file="Banner.jsp"%>
    <!-- content-->
    <br>
     <div>
        <center>              
        User Login
      <span style="color:red;"><%=errorMessage %> </span>
        <form action="./login" method="post">
            Email: <input type="email" name="email" id="userEmail"/> <br> <br>
            Password: <input type="password" name="userPassword" id="userPassword"/><br>
            <input type="submit" value="Login" onclick="validateFields()"/>            
        </form>
        </center>
    </div>
    <hr>
    <%@ include file="Footer.jsp" %>
</html>