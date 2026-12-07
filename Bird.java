public class Bird implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Bird(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void makeSound() {
    	System.out.println("Chirp!");
    }

    @Override
    public void move() {
    	System.out.println("Flies around. \n");
    }

    @Override
    public String getName() {
    	return name;
    }

    @Override
    public int getAge() {
    	return age;
    }

    @Override
    public String getSpecies() {
    	return species;
    }

    @Override
    public String getColor() {
    	return color;
    }

    @Override
    public String getImagePath() {
    	return imagePath;
    }

    @Override
    public String toString() {
    	return String.format("Bird [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }

}
