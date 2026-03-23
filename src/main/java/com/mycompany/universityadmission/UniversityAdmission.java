  package com.mycompany.universityadmission;

import java.util.Scanner;

public class UniversityAdmission
{
    public static void main(String[] args)
    {
        System.out.print("NAME: ");
        Scanner nameScanner = new Scanner(System.in);
        String name = nameScanner.next();
        
        System.out.print("AGE: ");
        Scanner ageScanner = new Scanner(System.in);
        int age = ageScanner.nextInt();
        
        System.out.print("AVERAGE: ");
        Scanner averageScanner = new Scanner(System.in);
        double average = averageScanner.nextDouble();
        
        System.out.print("MATHS PASSED: ");
        Scanner mathsPassedScanner = new Scanner(System.in);
        boolean mathPassed = mathsPassedScanner.nextBoolean();
        
        System.out.println();
        
        Calculator calculator = new Calculator();
        
        System.out.println("RESULT: " + calculator.CaculateAverage(name, age, average, mathPassed));
        
        nameScanner.close();
        ageScanner.close();
        averageScanner.close();
        mathsPassedScanner.close();
    }
}