package com.rakesh.selfstudy.SelfStudy.dsa;

import java.util.Scanner;

public class StackUI {

    private static final int MAX_SIZE = 4;
    private static int top = -1;
    private static int[] stack = new int[MAX_SIZE];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n=== Stack Menu ===");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter option: ");
            option = scan.nextInt();

            switch (option) {
                case 1 -> push(scan);
                case 2 -> pop();
                case 3 -> display();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option!");
            }

        } while (option != 4);

        scan.close();
    }

    private static void push(Scanner scan) {
        if (top == MAX_SIZE - 1) {
            System.out.println("Stack overflow!");
        } else {
            System.out.print("Enter number to push: ");
            int num = scan.nextInt();
            top++;
            stack[top] = num;
            System.out.println(num + " pushed to stack.");
            
            display();
        }
    }

    private static void pop() {
        if (top == -1) {
            System.out.println("Stack underflow! Stack is empty.");
        } else {
            int num = stack[top];
            top--;
            System.out.println(num + " popped from stack.");
            display();
        }
    }

    private static void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements: ");
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }
}
