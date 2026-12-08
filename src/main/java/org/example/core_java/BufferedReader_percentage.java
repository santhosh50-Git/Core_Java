package org.example.core_java;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReader_percentage {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("enter maths marker :");
        int maths = Integer.parseInt(br.readLine());
        System.out.print("enter english marks :");
        int english = Integer.parseInt(br.readLine());
        int total = maths + english;
        double percentage = (total/200.0)*100;
        System.out.println(percentage);
        br.close();

    }


}
