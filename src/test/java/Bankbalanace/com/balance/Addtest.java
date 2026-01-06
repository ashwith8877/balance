package Bankbalanace.com.balance;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class Addtest {

    @Test
    public void testAdd() {
        Addtest1 ad = new Addtest1();
        int result = ad.add(2, 3);
        assertEquals(5, result);
    }
}

