import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
	//setUp()
        //Student Code
    void setUp() {
    	office = new TicketingOffice("Blue", 100.0, 50.0);
    }
    
    @Test
    //testConstructor
    	//Student Code
    void testConstructor() {
        assertEquals("Blue", office.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }

    void testSetSize() {
    	office.setSize(10.0, 10.0);
    	assertEquals(10.0, office.getLength());
    	assertEquals(10.0, office.getWidth());
    }

    @Test
	//testSetColor()
        //Student Code
    void testSetcolor() {
    	office.setColor("Red");
    	assertEquals("Red", office.getColor()); 
    }
    
    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	office.setBuildingType("Colleseum");
    	assertEquals("Colleseum", office.getBuildingType()); 
    }
      
    @Test
	//testToString()
        //Student Code
    void testToString() {
    	assertEquals("Ticketing Office (Blue) - 100.00' x 50.00'", office.toString());
    }
}
