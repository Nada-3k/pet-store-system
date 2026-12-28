
package petstore;


public class Food extends Accessory{// not final because someday it coud be wet/dry food
   private int size; //in kg

    public Food() {
        this(0,"",0,"",0.0);
    }

    public Food(int size, String brand, int ID, String description,double price) {
        super(brand, ID, description, price);
        setSize(size);
         calcPrice();
    }

    public double getSize() {
        return size;
    }

    public void setSize(int size) {
        if (size==5 || size==10 || size==15 || size==20){
        this.size = size;
        }else {
            this.size=0;
    }
        
    }
   
   @Override
   public double calcPrice(){
switch (size){

    case 5:
        super.setPrice(34);
        return super.getPrice();
        
    case 10:
          super.setPrice(56);
     return super.getPrice();
     
     case 15:
        super.setPrice(89);   
        return super.getPrice();

    case 20:
          super.setPrice(105);
        return super.getPrice();

    default :
            return 0;
}
        
} 
   
   
   @Override
   public String toString(){
    
       
   return super.toString()+String.format("\nFood Bag Size: %d Kg",size);
   }
   }
