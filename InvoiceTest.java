import java.math.BigDecimal;

public class InvoiceTest {
    static void check(String price, String rate, String expected) {
        var item = new Main.Product("Test", new BigDecimal(price), new BigDecimal(rate));
        if (!item.total().equals(new BigDecimal(expected))) throw new AssertionError(item);
    }

    public static void main(String[] args) {
        check("100", "20", "120.00");
        check("0.05", "10", "0.06");
        check("9.99", "0", "9.99");
        check("12.50", "1.5", "12.69");
        System.out.println("4 checks passed");
    }
}
