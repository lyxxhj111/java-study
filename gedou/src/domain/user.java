package domain;

import java.util.Random;

public class user {
//    属性：id、用户名、密码、状态
    private String id;
    private String username;
    private String password;
    private Boolean status;
    private String phone;

    public user() {
    id=createID();
    status=true;
    }

    public user(String password, String username,String phone) {
        this.password = password;
        this.username = username;
        this.phone=phone;
    }

    public String createID(){
        StringBuilder sb=new StringBuilder("heima");
        Random r=new Random();
        for(int i=0;i<5;i++){
            int num=r.nextInt(10);
            sb.append(num);
        }
        return sb.toString();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
