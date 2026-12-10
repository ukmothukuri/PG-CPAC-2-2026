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
    <!-- content-->
    <div>
        <h2>Welcome to Library Mgmt System</h2>
        <form action="./register" method="post">
            UserName: <input type="text" name="userName" id="userName"/>
            Email: <input type="email" name="email" id="userEmail"/>
            Mobile: <input type="text" name="userMobile" id="userMobile"/>
            Password: <input type="password" name="userPassword" id="userPassword"/>
            <input type="submit" value="Login" onclick="validateFields()"/>            
        </form>
    </div>
    <hr>
    <%@ include file="Footer.jsp" %>
</html>