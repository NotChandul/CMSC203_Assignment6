import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }
    /**
     * 
     * Extra methods
     */
    public List<Animal> getAnimals() {
    	return animals;
   }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }
    //-----------------------------------------------------------
        
    // Add building
    public void addBuilding(Building building) {
    	if (building != null) {
    		buildings.add(building);
    	}
    }
    
    // Display all buildings
    public void displayAllBuildings() {
    for (Building b : buildings) {
    	System.out.println(b.toString());
    	}
    }
    
    // Add person
    public void addPerson(Person person) {
    	if (person != null) {
    		persons.add(person);
    	}
    }

    // Display all persons
    public void displayAllPersons() {
    	for (Person p : persons) {
    		System.out.println(p.toString());
    	}
    }
    
    // Add animal
    public void addAnimal(Animal animal) {
    	if (animal != null) {
    		animals.add(animal);
    	}
    }
    
    // Display all animals
    public void displayAllAnimals() {
    	for (Animal a : animals) {
    		System.out.println(a.toString());
    		a.makeSound();
    		a.move();
    	}
    }

    // Selection sort to sort animals by age
    public void sortAnimalsByAge() {
    	for (int i = 0; i < animals.size() - 1; i++) {
    		int minIndex = i;
    		for (int j = i + 1; j < animals.size(); j++) {
    			if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
    				minIndex = j;
    			}
    		}
    		if (minIndex != i) {
    			Animal temp = animals.get(i);
    			animals.set(i, animals.get(minIndex));
    			animals.set(minIndex,  temp);
    		}
    	}
    }
    
    // Selection sort to sort animals by name
    public void sortAnimalsByName() {
    	for (int i = 0; i < animals.size() - 1; i++) {
    		int minIndex = i;
    		for(int j = i + 1; j < animals.size(); j++) {
    			String nameJ = animals.get(j).getName();
    			String nameM = animals.get(minIndex).getName();
    			if (nameJ != null && nameM != null && nameJ.compareToIgnoreCase(nameM) < 0) {
    				minIndex = j;
    			}
    		}
    		if (minIndex != i) {
    			Animal temp = animals.get(i);
    			animals.set(i, animals.get(minIndex));
    			animals.set(minIndex,  temp);
    		}
    	}
    }

    // Search for an animal by name
    public Animal searchAnimalByName(String name) {
    	if (name ==null) {
    		return null;
    	}
    	for (Animal a: animals) {
    		if (a.getName() != null && a.getName().equalsIgnoreCase(name.trim())) {
    			return a;
    		}
    	}
    	return null;
    }
}