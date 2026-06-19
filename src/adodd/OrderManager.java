/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adodd;

/**
 *
 * @author adodd
 */
import java.util.Scanner;
import java.io.File;

public class OrderManager {

    private Order[] oArr;
    private int size;

    public OrderManager() {
        oArr = new Order[100];
        size = 0;

        try {
            Scanner sc = new Scanner(new File("src/resources/CartData.txt"));

            while (sc.hasNextLine()) {
                String custName = sc.nextLine();
                String timePurchased = sc.nextLine();
                String drink1Str = sc.nextLine();
                String drink2Str = sc.nextLine();
                String paymentMethod = sc.nextLine();

                String[] parts1 = drink1Str.split("#");
                DrinkItem d1 = new DrinkItem(parts1[0], Double.parseDouble(parts1[1]));

                Order order;
                if (drink2Str.equals("-")) {
                    order = new Order(custName, timePurchased, d1, paymentMethod);
                } else {
                    String[] parts2 = drink2Str.split("#");
                    DrinkItem d2 = new DrinkItem(parts2[0], Double.parseDouble(parts2[1]));
                    order = new Order(custName, timePurchased, d1, d2, paymentMethod);
                }

                oArr[size] = order;
                size++;
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < size; i++) {
            result += oArr[i].toString();
            if (i < size - 1) {
                result += "\n\n";
            }
        }
        return result;
    }

    public void sortByTime() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                if (oArr[j].getTimePurchased().compareTo(oArr[j + 1].getTimePurchased()) > 0) {
                    Order temp = oArr[j];
                    oArr[j] = oArr[j + 1];
                    oArr[j + 1] = temp;
                }
            }
        }
    }

    public String generateReport() {
        double cashSales = 0;
        double otherSales = 0;

        for (int i = 0; i < size; i++) {
            if (oArr[i].getPaymentMethod().equalsIgnoreCase("Cash")) {
                cashSales += oArr[i].getOrderTotal();
            } else {
                otherSales += oArr[i].getOrderTotal();
            }
        }

        String report = "SALES REPORT:\n";
        report += "\tTotal Drinks Sold = " + Order.numDrinks + "\n";
        report += "\tTotal Cash Sales = R" + cashSales + "\n";
        report += "\tOther = R" + otherSales;
        return report;
    }

    public double totalItemSales(String itemName) {
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += oArr[i].orderItemSales(itemName);
        }
        return total;
    }
}
