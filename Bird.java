
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Bird class to create instances of a bird in our circus, which is a child of the Animal abstract class
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
    	System.out.println("A bird flies");
    } 
    
    @Override
	//makeSound()
        //Student Code

    public void makeSound() {
    	System.out.println("A bird chirps");
    }
    
    @Override
	//getName()
        //Student Code
    public String getName() {
    	return name;
    }

    @Override
        //getAge()
        //Student Code
    public int getAge() {
    	return age;
    }
    
    public String getSpecies() {
    	return species;
    }
	
    public String getColor() {
    	return color;
    }
    
    
	//equals()
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality
        //Student Code
    @Override
    public boolean equals(Object obj) {
    	if (obj != null && obj instanceof Bird) {
    		Bird ref = (Bird) obj;
	    	if(ref == this) {
	    		return true;
	    	} else if(ref.getName().equals(name) && ref.age == age && ref.getSpecies().equals(species) && ref.getColor().equals(color)) {
	    		return true;
	    	} else {
	    		return false;
	    	}
    	} else {
    		return false;
    	}
    }
	
    
	//toString()   
        //Student Code
    @Override
    public String toString() {
    	return String.format("%s - A %s %s - %d y/o", name, color, species, age);
    }
  
}
