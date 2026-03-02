/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javamethods;

/**
 *
 * @author lab_services_student
 */
public class JavaMethods {

    public static void showCollage(){
    System.out.println("Emeris");
    }
    
    public static void calculateSum(int num1, int num2){
    int sum = num1 + num2;
    System.out.println("The sum of: " + num1 + "and" + num2 + "is:" + sum);
    }
    
    public static int multiplyNumbers(int a, int b) {
    return a * b;
    }
    
    
    
    public static void main(String[] args) {
        showCollage(); //shows first result
        calculateSum(10,10); //shows second result
        int result = multiplyNumbers(3, 4); //shows third result
        System.out.println("The Multiplication result is: " + result);
        
    }
}
