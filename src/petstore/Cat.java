
package petstore;


public final class Cat extends Pet {
    private boolean playful;

    public Cat() {
        this(false,' ',"",0,false,0,"",0.0);
    }
    

    public Cat(boolean playful, char Gender, String furColor, int age, boolean vaccinated, int ID, String description, double price) {
        super(Gender, furColor, age, vaccinated, ID, description, price);
         setPlayful(playful);
          calcPrice();
    }

    public void setPlayful(boolean playful) {
        this.playful = playful;
    }

    public boolean isPlayful() {
        return playful;
    }

    @Override
    public double calcPrice(){
    if(playful){return super.getPrice()+50;
    }return super.getPrice(); 
    }
    
    @Override
    public String toString() {
        return String.format("%s\nPlayful: %s",super.toString(),isPlayful());
    }
    
}