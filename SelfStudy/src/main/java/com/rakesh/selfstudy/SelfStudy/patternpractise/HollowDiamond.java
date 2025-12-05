package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class HollowDiamond {

    public static void main(String[] args) {
        hollowDiamond(5);   // height of upper half
    }

    static void hollowDiamond(int n) {

        // Upper part
        for (int i = 1; i <= n; i++) {
            // leading spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // stars & spaces
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1))
                    System.out.print("*");  // edges
                else
                    System.out.print(" ");  // hollow part
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 1; i >= 1; i--) {

            // leading spaces
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // stars & spaces
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1))
                    System.out.print("*");  // edges
                else
                    System.out.print(" ");  // hollow
            }
            System.out.println();
        }
    }
}
