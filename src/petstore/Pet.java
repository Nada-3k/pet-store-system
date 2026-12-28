
package petstore;


public abstract  class Pet extends Item {
    private final char Gender;
    private String furColor;
    private int age;
    private boolean vaccinated;
    private static int count;

    public Pet() {
        this(' ',"",0,false,0,"",0.0);
    }

    public Pet(char Gender, String furColor, int age, boolean vaccinated, int ID, String description, double price) {
        super(ID, description, price);
        this.Gender = Gender;
        setFurColor(furColor);
        setAge(age);
        setVaccinated(vaccinated);
        count++;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public static void setCount(int count) {
        Pet.count = count;
    }

    public char getGender() {
        return Gender;
    }

    public String getFurColor() {
        return furColor;
    }

    public int getAge() {
        return age;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public static int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return String.format("%s\nGender: %s\nFur color: %s\nAge: %d\nVaccinated: %s",super.toString(),getGender(),getFurColor(),getAge(),isVaccinated());
    }
    
    
    
}