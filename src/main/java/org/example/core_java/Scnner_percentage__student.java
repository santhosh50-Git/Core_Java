package org.example.core_java;
import java.util.Scanner;

public class Scnner_percentage__student {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter english marks :");
        int english = sc.nextInt();
        System.out.println("enter maths marks :");
        int maths = sc.nextInt();
        System.out.println("enter computer marks :");
        int computer = sc.nextInt();
        int total = english+maths+computer;
        double percentage = (total/300.0)*100;
        System.out.println("percentage :" + percentage + "%");

    }


    }


