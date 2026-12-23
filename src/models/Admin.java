package models;
public class Admin extends Person{
    private String username;
    private String password;
    public Admin(){
        super();
    }
    public Admin(int id, String name, String phone, String username, String password) {
        super(id, name, phone);
        this.username = username;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }
    public boolean checkLogin(String username,String password){
        if(this.username.equals(username)&&this.password.equals(password)){
            return true;
        }
        else{
            return false;
        }
    }
    @Override
    public String getRoleDetails(){
        return "Admin: " + getName() + " | Username: " + username;
    }
}


