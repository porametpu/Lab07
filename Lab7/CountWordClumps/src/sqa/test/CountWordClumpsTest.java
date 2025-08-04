package sqa.test;
// Poramet Puttongsri 663380606-7
import org.junit.Test;
import static org.junit.Assert.*;

import sqa.main.CountWordClumps;

public class CountWordClumpsTest {

    @Test
    public void testCountClumps() {
        //TC01
        assertEquals(0, CountWordClumps.countClumps(null));
        //TC02
        assertEquals(0, CountWordClumps.countClumps(new int[]{}));
        //TC03
        assertEquals(0, CountWordClumps.countClumps(new int[]{1}));
        //TC04
        assertEquals(1, CountWordClumps.countClumps(new int[]{1, 1}));
        //TC05
        assertEquals(1, CountWordClumps.countClumps(new int[]{1, 1, 2}));
    }
}
