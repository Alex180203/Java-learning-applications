package lab.template;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * @author mihai.hulea
 */
public class ExampleTest {

    @Test
    public void testAdd(){
        assertEquals("Should add 2 numbers", 30, Example.add(10,20));
        assertEquals("Should add 2 numbers", 18, Example.add(-2,20));
        assertEquals("Should add 2 numbers", -2, Example.add(-2,0));
    }

    @Test
    public void testSubstract(){
        assertEquals("Should substract 2 numbers", 5, Example.substract(15,10));
    }
   @Test
    public void testMultiply(){
        assertEquals("Should multiply 2 numbers",0, Example.multiply(0,10));
        assertEquals("Should multiply 2 numbers",-20, Example.multiply(-2,10));
        assertEquals("Should multiply 2 numbers",100, Example.multiply(10,10));
    }
}
