import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Locale TR = Locale.forLanguageTag("tr-TR");

    record Product(String name, BigDecimal price, BigDecimal rate) {
        Product {
            if (name.isBlank() || price.signum() < 0 || rate.signum() < 0)
                throw new IllegalArgumentException("Geçersiz ürün");
            price = price.setScale(2, RoundingMode.UNNECESSARY);
        }

        BigDecimal vat() {
            // Round each line before summing so the total matches the printed amounts.
            return price.multiply(rate).movePointLeft(2).setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal total() { return price.add(vat()); }
    }

    static BigDecimal amount(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = in.nextLine().trim().replace(',', '.');
            if (value.matches("[0-9]+([.][0-9]{1,2})?")) return new BigDecimal(value);
            System.out.println("Sıfır veya daha büyük, en fazla iki ondalık basamaklı bir sayı girin.");
        }
    }

    public static void main(String[] args) {
        var products = new ArrayList<Product>();
        try (Scanner in = new Scanner(System.in)) {
            do {
                String name;
                do {
                    System.out.print("Ürün adı: ");
                    name = in.nextLine().trim();
                } while (name.isEmpty());
                products.add(new Product(name, amount(in, "Fiyat (TL): "), amount(in, "KDV (%): ")));
                System.out.print("Başka ürün eklemek ister misiniz? (Evet/Hayır): ");
            } while (in.hasNextLine() && in.nextLine().trim().equalsIgnoreCase("Evet"));
        }
        System.out.printf("%n%-22s %10s %8s %10s %12s%n", "Ürün", "Fiyat", "KDV %", "KDV", "Toplam");
        BigDecimal grandTotal = BigDecimal.ZERO;
        for (Product p : products) {
            System.out.printf(TR, "%-22s %10.2f %8.2f %10.2f %12.2f%n",
                p.name(), p.price(), p.rate(), p.vat(), p.total());
            grandTotal = grandTotal.add(p.total());
        }
        System.out.printf(TR, "Toplam Tutar: %.2f TL%n", grandTotal);
    }
}
