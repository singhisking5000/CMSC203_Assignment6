
/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Dog class extends animal, and represents dogs in our circus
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

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
    	System.out.println("A dog walks");
    }
    
    @Override
	//makeSound()
        //Student Code

    public void makeSound() {
    	System.out.println("A dog barks");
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
    
    
    @Override
	//clone()
        //Student Code
    protected Dog clone() throws CloneNotSupportedException {
    	return new Dog(this.name, this.age, this.species, this.color);
    }

    @Override
	//equals()
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality
        //Student Code
    public boolean equals(Object obj) {
    	if (obj != null && obj instanceof Dog) {
    		Dog ref = (Dog) obj;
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

    @Override
	//toString() 
    public String toString() {
    	return String.format("%s - A %s %s - %d y/o", name, color, species, age);
    }
    
}    
