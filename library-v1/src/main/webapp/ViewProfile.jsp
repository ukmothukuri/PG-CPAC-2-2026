<%@ page import="in.cdac.pgcpac.dao.DBOperations" %>
<%@ page import="in.cdac.pgcpac.dto.UserDetails" %>

<%
 String email = null;
 UserDetails user = null;

 email = (String)session.getAttribute("email");
 
 DBOperations dbops = new DBOperations();
 user = dbops.getUserDetailsByEmail(email);
%>

<%@ include file="MainHeader.jsp"%>
<hr>
<br>
<center>
<div style="margin-top: 10%;">
        UserName: <input type="text" value="<%=user.getUserName()%>"> <br>
        UserEmail: <input type="text" value="<%=user.getUserEmail()%>"> <br>
        Mobile : <input type="text" value="<%=user.getUserMobile()%>"> <br>   
</div>
</center>
<br>
<%@ include file="Footer.jsp"%>
