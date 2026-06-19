/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adodd;

/**
 *
 * @author adodd
 */
public class DrinkItem {

    private String itemName;
    private double costPrice;
    private double sellPrice;
    public static final int MARK_UP = 250;

    public DrinkItem(String inIN, double inCP) {
        itemName = inIN;
        costPrice = inCP;
        sellPrice = costPrice * (100 + MARK_UP) / 100.0;
    }

    public String getItemName() {
        return itemName;
    }

    public double getSellPrice() {
        return sellPrice;
    }

    public String toString() {
        return itemName + " (R" + sellPrice + ")";
    }
}
