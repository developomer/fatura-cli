# Fatura CLI

Calculate itemized VAT and invoice totals in a Turkish-language terminal. This Java 17 example uses only the standard library.

## Run and test

~~~sh
javac -encoding UTF-8 Main.java InvoiceTest.java
java InvoiceTest
java Main
~~~

Enter the product name, net price and tax percentage. Use either a comma or a dot for decimals. Type **Evet** to add another product or **Hayır** to print the table.

| Product | Net (TL) | VAT rate | VAT (TL) | Total (TL) |
| --- | ---: | ---: | ---: | ---: |
| Kalem | 100.00 | 20% | 20.00 | 120.00 |
| Defter | 12.50 | 1.5% | 0.19 | 12.69 |
| **Total** | | | | **132.69** |

Each line uses BigDecimal and rounds VAT to two decimal places with HALF_UP before summing. Rates are user input. This is a programming example and does not issue official invoices.
