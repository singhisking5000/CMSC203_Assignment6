import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
        //Student Code
    void testSetSize() {
    	arena.setSize(10.0, 10.0);
    	assertEquals(10.0, arena.getLength());
    	assertEquals(10.0, arena.getWidth());
    }

    @Test
	//testSetColor()
        //Student Code
    void testSetcolor() {
    	arena.setColor("Red");
    	assertEquals("Red", arena.getColor()); 
    }
    
    @Test
	//testSetBuildingType()
        //Student Code
    void testSetBuildingType() {
    	arena.setBuildingType("Colleseum");
    	assertEquals("Colleseum", arena.getBuildingType()); 
    }
      
    @Test
	//testToString()
        //Student Code
    void testToString() {
    	assertEquals("Arena (Blue) - 100.00' x 50.00'", arena.toString());
    	//"%s (%s) - %.2f' x %.2f'", buildingType, color, length, width
    }
    
    
}
