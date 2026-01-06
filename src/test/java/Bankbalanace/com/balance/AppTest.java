package Bankbalanace.com.balance;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class AppTest {

    Balance acc;

    @Before
    public void beforeeach() {
        acc = new Balance(1000);
    }

    @Test
    public void testDeposit() {
        acc.deposit(500);
        assertEquals(1500, acc.getbalance());
    }

    @Test
    public void testWithdraw() {
        acc.withdraw(300);
        assertEquals(700, acc.getbalance());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDepositException() {
        acc.deposit(-100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInsufficientBalanceException() {
        acc.withdraw(5000);
    }
}
