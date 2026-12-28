
package petstore;


public abstract class Item  implements Calculation {
 
        
    private final int ID;
    private String description;
    private double price;
    private static int count;
    
    public Item(){
      this(0,"",0.0);
    }

    public Item(int ID, String description, double price) {
        this.ID = ID;
        setDescription(description);
        setPrice(price);
        count++;
    }

    public int getID() {
        return ID;
    }
  
    
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
       
       this.price = price;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Item.count = count;
    }
    
@Override
    public String toString(){
    return String.format("ID: %d\nDescription: %s\nPrice (VAT not included): %.2f SAR",ID,description,price); //price without VAT
        
    }
    
    
    

}
