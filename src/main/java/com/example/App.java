
package com.example;

public class App {

    public static int calculateArea(int side) {
        if (side < 0) {
            throw new IllegalArgumentException(
                "Side cannot be negative"
            );
        }

        return side * side;
    }

    public static void main(String[] args) {

        int side = 5;
        int area = calculateArea(side);

        System.out.println("Area of Square = " + area);
    }
}
