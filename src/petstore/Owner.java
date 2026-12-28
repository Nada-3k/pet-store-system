
package petstore;

public class Owner {
    private final int ID;
    private String name;
    private String phone;
    
    public Owner(){
        this("","");
    }

    public Owner( String name, String phone) {
        this.ID = (int)(Math.random()*100)+1;
       setName(name);
       setPhone(phone);
    }
 
    public int getID() {
        return ID;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
   
    @Override
    public String toString(){
        return String.format("ID: %d\nName: %s\nPhone: %s",ID,name,phone);
    }
    
    
}