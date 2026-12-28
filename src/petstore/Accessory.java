
package petstore;


public abstract class Accessory extends Item{
    private String brand;

    public Accessory() {
        this("",0,"",0.0);
    }


    public Accessory(String brand, int ID, String description, double price) {
        super(ID, description, price);
        setBrand(brand);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    
  @Override
public String toString(){
    return super.toString()+String.format("\nBrand: %s",brand);
}  
    
}
