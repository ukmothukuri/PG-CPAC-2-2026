package in.cdac.pgcpac.dto;

public class UserDetails {
    private String userName;
    private String userEmail;
    private String userMobile;  
        

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserMobile() {
        return userMobile;
    }

    public void setUserMobile(String userMobile) {
        this.userMobile = userMobile;
    }

    // public UserDetails(String name, String email, String mobile){
    //     userName = name;
    //     userEmail = email;
    //     userMobile = mobile;
    // }

    @Override
    public String toString() {
        return "UserDetails [userName=" + userName + ", userEmail=" + userEmail + ", userMobile=" + userMobile + "]";
    }

}
