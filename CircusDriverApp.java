import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Driver app to run use and create a digital circus using our Circus data manager class
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
			  // Student Code
                    	choice = validateInput(scanner);
                    	validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.toString());
                        System.out.println("Retry an option please: ");
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
             // Student Code
        	int choice = scanner.nextInt();
        	scanner.nextLine();
        	return choice;
        } catch (InputMismatchException e) {
            // Student Code
        	scanner.nextLine();
            throw new CustomInputMismatchException();// Student Code;
        }
    }
    
    // handleAddAnimal()
    // Student Code
    
    public static void handleAddAnimal(Circus c, Scanner scan) {
    	try {
    		System.out.println("Select the animal to add: "
    					   + "\n	1. Dog"
    					   + "\n	2. Bird"
    					   + "\n	3. Horse"
    					   + "\n	4. Lion");
    		
    		System.out.println("\nChoose an option: ");
    		int choice = validateInput(scan);
    		Animal animal;
    		
    		if(choice < 1 || choice > 4) {
    			throw new CustomInputMismatchException(choice);
    		}
    		
    		System.out.println("Enter a name: ");
    		String name = scan.nextLine();
    		
    		System.out.println("Enter an age: ");
    		int age = validateInput(scan);
    		
    		System.out.println("Enter a species: ");
    		String species = scan.nextLine();
    		
    		System.out.println("Enter a color: ");
    		String color = scan.nextLine();
    		
    		switch(choice) {
	    		case 1:
	    			animal = new Dog(name, age, species, color);
	    			break;
	    		case 2:
	    			animal = new Bird(name, age, species, color);
	    			break;
	    		case 3:
	    			animal = new Horse(name, age, species, color);
	    			break;
	    		case 4:
	    			animal = new Lion(name, age, species, color);
	    			break;
	    		default: // this is unreachable, but it is to make sure it is initialized to something
	    				// before it is added
	    			animal = new Dog(name, age, species, color);
    		}
    		
    		c.addAnimal(animal);
    		System.out.println(String.format("Successfully added %s to the circus!", name));
    	} catch (CustomInputMismatchException e) {
    		System.out.println(e.getMessage());
    	}
    }
	
    // handleAddPerson()
    // Student Code
    
    public static void handleAddPerson(Circus c, Scanner scan) {
    	try {
    		System.out.println("Please select this person's job: "
    					   + "\n	1. Clerk"
    					   + "\n	2. Acrobatic");
    		
    		System.out.println("\nChoose an option: ");
    		int choice = validateInput(scan);
    		Person person;
    		
    		if(choice < 1 || choice > 2) {
    			throw new CustomInputMismatchException(choice);
    		}
    		
    		System.out.println("Enter a name: ");
    		String name = scan.nextLine();
    		
    		System.out.println("Enter an age: ");
    		int age = validateInput(scan);
    		
    		System.out.println("Enter years worked: ");
    		int yearsWorked = validateInput(scan);
    		
    		System.out.println("Enter a job: ");
    		String job = scan.nextLine();
    		
    		switch (choice) {
    			case 1:
    				person = new Clerk(name, age, yearsWorked, job);
    				break;
    			case 2:
    				person = new Acrobatic(name, age, yearsWorked, job);
    				break;
    			default: // same as before, just need to be initialized
    				person = new Clerk(name, age, yearsWorked, job);
    				break;
    		}
    		
    		c.addPerson(person);
    		System.out.println(String.format("Successfully added %s!", name));
    	} catch (CustomInputMismatchException e) {
    		System.out.println(e.getMessage());
    	}
    }
	
    // handleAddBuilding()
    // Student Code
    
    public static void handleAddBuilding(Circus c, Scanner scan) {
    	try {
    		System.out.println("Please select a building type: "
    					   + "\n	1. Arena"
    					   + "\n	2. Ticketing Office");
    		
    		System.out.println("\nChoose an option: ");
    		
    		int choice = validateInput(scan);
    		Building building;
    		
    		if(choice < 1 || choice > 2) {
    			throw new CustomInputMismatchException(choice);
    		}
    		
    		System.out.println("Enter color: ");
    		String color = scan.nextLine();
    		
    		System.out.println("Enter length: ");
    		double length = scan.nextDouble();
    		scan.nextLine();
    		
    		System.out.println("Enter width: ");
    		double width = scan.nextDouble();
    		scan.nextLine();
    		
    		switch (choice) {
    			case 1:
    				building = new Arena(color, length, width);
    				break;
    			case 2:
    				building = new TicketingOffice(color, length, width);
    				break;
    			default: // same as before, just need to be initialized
    				building = new Arena(color, length, width);
    				break;
    		}
    		
    		
    		c.addBuilding(building);
    		System.out.println("Successfully added your building!");
    	} catch (CustomInputMismatchException e) {
    		System.out.println(e.getMessage());
    	} catch (InputMismatchException e) {
    		System.out.println(new CustomInputMismatchException().getMessage());
    	}
    }

    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();
            if(seatLocation < 1 || seatLocation >3) {
            	System.out.println("Invalid seat location, please try agian: ");
            	continue;
            }

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            // Student Code
            double totalDiscounts = seatDiscount + customerDiscount + dayDiscount;
            double pricePer = basePrice * seatMultiplier * (1 - totalDiscounts);
            double batchTotal = pricePer * numberOfTickets;

            // Add to total amount
            // Student Code
            totalAmount += batchTotal;

            // Append details of this batch to the ticket details
            // Student Code
            // surrounded by -x- means it can be excluded possibly
            // Form: 23 Child(10% off) ticket(s) for $12.34 - Sunday(10.0% off)
            ticketDetails.append(String.format("%d %s", numberOfTickets, customerTypeName));
            
            if(customerDiscount > 0) {
            	ticketDetails.append(String.format("(%.2f%% off)", customerDiscount * 100));
            }
            
            ticketDetails.append(String.format(" ticket(s) for $%.2f - %s", batchTotal, selectedDay));
            
            if (dayDiscount > 0) {
            	ticketDetails.append(String.format("(%.2f%% off)", dayDiscount * 100));
            }
            ticketDetails.append("\n");
            

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }   
}
