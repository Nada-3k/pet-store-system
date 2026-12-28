
package petstore;

public final class Dog extends Pet {
    private String sensititviyLevel;
    private boolean trained;

    public Dog() {
        this("",false,' ',"",0,false,0,"",0.0);
    }

    public Dog(String sensititviyLevel, boolean trained, char Gender, String furColor, int age, boolean vaccinated, int ID, String description, double price) {
        super(Gender, furColor, age, vaccinated, ID, description, price);
        setSensitivityLevel(sensititviyLevel);
         setTrained(trained);
          calcPrice();
    }

    public void setSensitivityLevel(String sensititviyLevel) {
        this.sensititviyLevel = sensititviyLevel;
    }

    public void setTrained(boolean trained) {
        this.trained = trained;
    }

    public String getSensitivityLevel() {
        return sensititviyLevel;
    }

    public boolean isTrained() {
        return trained;
    }
    
    @Override
    public double calcPrice(){
    double newpPrice=super.getPrice();
    if(isTrained()){
    newpPrice+=100;
    }
    if(getSensitivityLevel().equals("Low")){
    newpPrice+=50;
    }
   
    return newpPrice;
    }

    @Override
    public String toString() {
   
        return String.format("%s\nSesitivity Level: %s\nTrained: %s",super.toString(),getSensitivityLevel(),isTrained());
    }
    
}