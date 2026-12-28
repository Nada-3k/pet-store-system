
package petstore;

public class Order implements Printable,Calculation {
  private final int ID;
    private String status;
    private Owner owner;
    private Item[] items;
    private static int count;

    public Order() {
      this(null,null);  
    }

    
    public Order(Owner owner, Item[] items) {
       this.ID = (int)(Math.random()*1000)+1;
        this.status = "Pending"; //means new
        this.owner = owner;
        this.items = items;
       count++;
    }

    public int getID() {
        return ID;
    }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Item[] getItems() {
        return items;
    }

    public void setItems(Item[] items) {
        this.items = items;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Order.count = count;
    }
    
   @Override //for calc total with VAT
     public double calcPrice(){
     double total=0;
     
       for (int i = 0; i < items.length; i++) {
          if(items[i]!=null) {  
            total+= items[i].calcPrice(); 
          }  
       }
      total+=total*VAT;
     return total;
       }

     
     
      @Override
  public void print(){
          System.out.println("===Order Details===");
          System.out.println(toString());
          System.out.println("==Items==");
          for (Item item : items) {
              System.out.println(item);
              System.out.println("*********");
          }
          System.out.println("The Total Price (Including VAT): "+calcPrice()+" SAR");
  }
     
  
  @Override
  public String toString(){
  return String.format( "ID: %d\nStatus: %s\n==Owner Information==\n%s",ID,status,owner);
  }
     
}
