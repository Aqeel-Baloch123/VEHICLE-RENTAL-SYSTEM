package models;

public class Person {
    private int id;
    private String name;
    private String phone;
    public Person(){
       this.name="Unknown";
       this.phone="";
    }

    public Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
    public void setId(int id){
        if(id > 0){
            this.id = id;
        }else{
            System.out.println("Invalid ID");
        }
    }
    public int getId(){
        return id;
    }

    public void setName(String name){
        if(name != null){
            this.name = name;
        }
    }
    public String getName(){
        return name;
    }

    public void setPhone(String phone){
        if(phone != null){
            this.phone = phone;
        }
    }
    public String getPhone(){
        return phone;
    }
    public String getRoleDetails(){
        return "person: "+ name;
    }

    public String toString(){
        return id + "," + name + "," + phone;
    }
}
