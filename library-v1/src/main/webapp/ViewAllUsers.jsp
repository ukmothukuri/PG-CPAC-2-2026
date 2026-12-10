<%@ page import="in.cdac.pgcpac.dao.DBOperations" %>
<%@ page import="in.cdac.pgcpac.dto.UserDetails, java.util.List" %>

        <% DBOperations dbops=new DBOperations(); 
        List<UserDetails> users = dbops.getAllUserDetails();
            %>

            <%@ include file="MainHeader.jsp" %>
                <hr>
                <br>
                <center>
                    <div style="margin-top: 10%;">

                        <table border="1">
                            <thead>
                                <td>Name</td>
                                <td>Email</td>
                                <td>Mobile</td>
                            </thead>

                            <% for(UserDetails user : users) { %>
                                <tr>
                                    <td>
                                        <%=user.getUserName()%>
                                    </td>
                                    <td>
                                        <%=user.getUserEmail()%>
                                    </td>
                                    <td>
                                        <%=user.getUserMobile()%>
                                    </td>
                                </tr>
                                <% } %>
                        </table>
                    </div>
                </center>
                <br>
                <%@ include file="Footer.jsp" %>