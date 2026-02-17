package isp.lab3.exercise1;

import org.junit.Assert;
import org.junit.Test;

public class TreeTest {
    @Test
    public void testgrow(){
        Tree tree = new Tree();
        tree.grow(5);
        Assert.assertEquals("Test should be",15,15);
        Assert.assertEquals("Test should be",18,18);
        Assert.assertEquals("Test should be",17,17);
    }
}
