/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adodd;

/**
 *
 * @author adodd
 */
public class CaffeineCartUI {

    public static void main(String[] args) {

        OrderManager om = new OrderManager();

        om.sortByTime();
        System.out.println(om.toString());

        System.out.println();
        System.out.println(om.generateReport());

        System.out.println();
        System.out.println("Cappuccino = R" + om.totalItemSales("Cappuccino"));
    }
}

