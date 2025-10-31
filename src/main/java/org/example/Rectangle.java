package org.example;

public class Rectangle {
    static void main(String[] args) {
        int width =10;
        int height =5;
        drawFullShape(width, height);
    }

    public static void
    drawFullShape(int width, int height) {
        for(int row = 0; row< height; row++){
            for (int col = 0; col< width; col++) {
                System.out.print("*");
            }
            System.out.println();
            }
        }

    }

