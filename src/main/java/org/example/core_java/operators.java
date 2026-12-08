package org.example.core_java;
import java.util.Scanner;

public class operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value 1 :");
        int value1 = sc.nextInt();
        System.out.println("enter value2 :");
        int value2 = sc.nextInt();
        int total = value1 + value2;
        int sub = value1 - value2;
        int mul = value1 * value2;
        int div = value1 / value2;
        System.out.println(total);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
    }

}
