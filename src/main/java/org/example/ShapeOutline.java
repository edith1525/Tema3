package org.example;

public class ShapeOutline {
    static void main(String[] args) {
        int width = 10;
        int height = 5;

        drawShapeOutline(width, height);
    }

    public static void drawShapeOutline(int width, int height) {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (row == 0 || row == height - 1) {
                    System.out.print("*");
                } else {
                    if (col == 0 || col == width - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }

    }

}






