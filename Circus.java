
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Data manager class that is used in the CircusDriverApp, provides basic data functions related to a circus, including buildings, animals, and people
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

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

    // Add building
    // Student Code
    public void addBuilding(Building building) {
    	buildings.add(building);
    }


    // Display building
    // Student Code
    public void displayBuilding(Building building) {
//    	System.out.println(building.toString());
    	System.out.println(String.format("%s (%s) - %.2f' x %.2f'", building.getBuildingType(), building.getColor(), building.getLength(), building.getWidth()));
    }
    
    public void displayAllBuildings() {
    	for (Building building : buildings) {
    		System.out.println(String.format("%s (%s) - %.2f' x %.2f'", building.getBuildingType(), building.getColor(), building.getLength(), building.getWidth()));
    	}
    }


    // Add person
    // Student Code
    public void addPerson(Person person) {
    	persons.add(person);
    }


    // Display person
    // Student Code
    public void displayPerson(Person person) {
    	System.out.println(String.format("%s (%d y/o) - Worked for %d years", person.getName(), person.getAge(), person.getYearsWorked()));
    }
    
    public void displayAllPersons() {
    	for (Person person : persons) {
    		System.out.println(String.format("%s (%d y/o) - Worked for %d years", person.getName(), person.getAge(), person.getYearsWorked()));
    	}
    }


    // Add animal
    // Student Code
    public void addAnimal(Animal animal) {
    	animals.add(animal);
    }


    // Display animal using toString() method
    // Student Code
    public void displayAnimal(Animal animal) {
    	System.out.println(animal.toString());
    }
    
    public void displayAllAnimals() {
    	for (Animal animal : animals) {
    		System.out.println(animal.toString());
    	}
    }


    // Selection sort to sort animals by age
    // Student Code
    public void sortAnimalsByAge() {
    	for(int i = 0; i < animals.size() - 1; i++) { // i is our current comparison selection
    		int currentMin = i;
    		
    		for(int j = i + 1; j < animals.size(); j++) {
    			if(animals.get(j).getAge() < animals.get(currentMin).getAge()) {
    				currentMin = j;
    			}
    		}
    		
    		//only swap once we are sure, this reduces our swaps, so we only compare, not swap all the time
    		Animal old = animals.get(i);
    		animals.set(i, animals.get(currentMin));
    		animals.set(currentMin, old);
    	}
    }
    

    // Selection sort to sort animals by name
    // Student Code
    public void sortAnimalsByName() {
    	for(int i = 0; i < animals.size() - 1; i++) {
    		int currentMin = i;
    		
    		for(int j = i + 1; j < animals.size(); j++) {
    			if(animals.get(j).getName().compareToIgnoreCase(animals.get(currentMin).getName()) < 0) {
    				currentMin = j;
    			}
    		}

    		Animal old = animals.get(i);
    		animals.set(i, animals.get(currentMin));
    		animals.set(currentMin, old);
    	}
    }

    // Search for an animal by name
    // Student Code
    public Animal searchAnimalByName(String name) {
    	for(Animal a : animals) {
    		if(a.getName().equals(name)) {
    			return a;
    		}
    	}
    	
    	return null;
    }
    
    public List<Animal> getAnimals() {
    	return animals;
    }
}