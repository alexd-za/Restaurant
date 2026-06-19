/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adodd;

/**
 *
 * @author adodd
 */
public class Order {

    private String custName;
    private String timePurchased;
    private DrinkItem normalItem;
    private DrinkItem specialItem;
    private double orderTotal;
    private String paymentMethod;
    private boolean isSpecial;
    public static int numDrinks = 0;

    public Order(String inCN, String inTP, DrinkItem inD1, String inPM) {
        custName = inCN;
        timePurchased = inTP;
        normalItem = inD1;
        paymentMethod = inPM;
        isSpecial = false;
        specialItem = null;
        orderTotal = inD1.getSellPrice();
        numDrinks += 1;
    }

    public Order(String inCN, String inTP, DrinkItem inD1, DrinkItem inD2, String inPM) {
        custName = inCN;
        timePurchased = inTP;
        paymentMethod = inPM;
        isSpecial = true;

        if (inD1.getSellPrice() >= inD2.getSellPrice()) {
            normalItem = inD1;
            specialItem = inD2;
        } else {
            normalItem = inD2;
            specialItem = inD1;
        }

        orderTotal = normalItem.getSellPrice() + 0.5 * specialItem.getSellPrice();
        numDrinks += 2;
    }

    public double getOrderTotal() {
        return orderTotal;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTimePurchased() {
        return timePurchased;
    }

    public double orderItemSales(String itemName) {
        double total = 0;
        if (normalItem.getItemName().equals(itemName)) {
            total += normalItem.getSellPrice();
        }
        if (specialItem != null && specialItem.getItemName().equals(itemName)) {
            total += 0.5 * specialItem.getSellPrice();
        }
        return total;
    }

    public String toString() {
        String result = timePurchased + " - " + custName + " (" + paymentMethod + ")\n";
        result += "\t" + normalItem.toString() + "\n";
        if (isSpecial) {
            result += "\t" + specialItem.toString() + " (@ 1/2 price)\n";
        }
        result += "TOTAL = R" + orderTotal;
        return result;
    }
}
