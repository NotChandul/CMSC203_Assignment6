public class Lion implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Lion(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void makeSound() {
    	System.out.println("Roar!");
    }

    @Override
    public void move() {
    	System.out.println("Prowls around.\n");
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
    	return String.format("Lion [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }


}

