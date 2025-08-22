package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        int sum = 0;
        for (int i = 1; i <= num; i++){
            if ( i % 2 == 0) {
                sum = sum + i;
            }
        }
        input.close();
        System.out.println("Sum: " + sum);
    }
}
