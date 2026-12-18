
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.InputStream;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 
    //Student Code
    void testAddBird() {
    	Bird bird = new Bird("Tweety", 2, "Cartoon Bird", "Yellow");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    //testDisplayAnimals() 
    //Student Code
    void testDisplayAnimals() {
    	Bird bird = new Bird("Tweety", 2, "Cartoon Bird", "Yellow");
        circus.addAnimal(bird);
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream temp = new ByteArrayOutputStream();
        System.setOut(new PrintStream(temp));
        try {
        	circus.displayAllAnimals();
        } finally {
        	System.setOut(originalOutput);
        }
        
        String response = temp.toString();
        assertTrue(response.contains("Tweety") && response.contains("Shila"));
    }

    @Test
    //testSortAnimalsByAge() 
    //Student Code
    void testSortAnimalsByAge() {
    	Bird bird = new Bird("Tweety", 20, "Cartoon Bird", "Yellow");
        circus.addAnimal(bird);
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        Horse horse = new Horse("Roxy", 12, "Stallion", "Brown");
        circus.addAnimal(horse);
        
        circus.sortAnimalsByAge();
        
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream temp = new ByteArrayOutputStream();
        System.setOut(new PrintStream(temp));
        try {
        	circus.displayAllAnimals();
        } finally {
        	System.setOut(originalOutput);
        }
        
        String response = temp.toString();
        assertTrue((response.indexOf("Shila") < response.indexOf("Roxy")) && (response.indexOf("Roxy") < response.indexOf("Tweety")));
    }

    @Test
    //testSortAnimalsByName()
    //Student Code
    void testSortAnimalsByName() {
    	Bird bird = new Bird("Tweety", 20, "Cartoon Bird", "Yellow");
        circus.addAnimal(bird);
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        Horse horse = new Horse("Roxy", 12, "Stallion", "Brown");
        circus.addAnimal(horse);
        
        circus.sortAnimalsByName();
        
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream temp = new ByteArrayOutputStream();
        System.setOut(new PrintStream(temp));
        try {
        	circus.displayAllAnimals();
        } finally {
        	System.setOut(originalOutput);
        }
        
        String response = temp.toString();
        assertTrue((response.indexOf("Roxy") < response.indexOf("Shila")) && (response.indexOf("Shila") < response.indexOf("Tweety")));
    }
    
    @Test
    //testSearchAnimalByName() 
    //Student Code
    void testSearchAnimalByName() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        
    	assertTrue((circus.searchAnimalByName("Shila").getAge() == 3));
    	assertNull(circus.searchAnimalByName("nobody"));
    }

     @Test
    //testAddAndDisplayTickets() 
    //Student Code
     void testAddAndDisplayTickets() {
    	 InputStream input = System.in;
    	 PrintStream originalOutput = System.out;
    	 ByteArrayOutputStream temp = new ByteArrayOutputStream();
    	 String output;
    	 try {
    		 System.setIn(new ByteArrayInputStream(("4\n20\n1\n1\n1\n2\ny\n3\n2\n2\n2\nn\n11\n").getBytes()));
    		 System.setOut(new PrintStream(temp));
    		 
    		 CircusDriverApp.main(new String[0]);
    		 output = temp.toString();
    	 } finally {
    		 System.setIn(input);
    		 System.setOut(originalOutput);
    	 }
    	 
    	 assertTrue(output.contains("Regular ticket price") && output.contains("Final Total Amount: $96.00"));
     }
}



