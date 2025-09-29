/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brian;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Student
 */
public class LabAct4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        //problem1
        System.out.println("print a number");
        int number = input.nextInt();

        for (int i = 0; i <= 10; i++) {
            System.out.println(number * i);
        }

        //problem2
        System.out.println("enter a number");
        int N = input.nextInt();
        int sum = 0;
        int a = 1;
        while (a <= N) {
            sum += a;
            a++;
        }
        System.out.println("Sum =" + sum);

        //problem3
        System.out.println("enter a number");
        int n = input.nextInt();

        int i = 1;
        long factorial = 1;

        do {
            factorial *= i;
            i++;
        } while (i <= n);
        System.out.println("factorial =" + factorial);

        //problem4
        System.out.print("enter a number");
        int b = input.nextInt();

        System.out.println("even numbers");
        for (int y = 1; y <= b; y++) {
            if (y % 2 == 0) {
                System.out.println(y + " ");
            }
        }
        System.out.print("odd numbers ");
        for (int y = 1; y <= b; y++) {
            if (y % 2 != 0) {
                System.out.println(y + " ");
            }
        }
        //problem5
        System.out.println("enter a number");
        int number1 = input.nextInt();
        int reversed = 0;

        while (number1 != 0) {
            int digit = number1 % 10;
            reversed = reversed * 10 + digit;
            number1 = number1 / 10;
        }

        System.out.println("Reversed: " + reversed);
    }
}
