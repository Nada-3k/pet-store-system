
package petstore;


public final class Toy extends Accessory{
 private boolean safe;

    public Toy() {
        this(false,"",0,"",0.0);
    }

    public Toy(boolean safe, String brand, int ID, String description, double price) {
        super(brand, ID, description, price);
        setSafe(safe);
    }

    public boolean isSafe() {
        return safe;
    }

    public void setSafe(boolean safe) {
        this.safe = safe;
        }
     

   @Override
   public double calcPrice(){
   if(safe){
   return super.getPrice()+25;
   }else {
   return super.getPrice();
   }
    
   }
    
        @Override
    public String toString(){
    return super.toString()+String.format("\nSafe: %s",safe);
    }
    
    
}

    
  

