/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coremathlibrary;

/**
 *
 * @author FernanCarl
 */
public class NumberAnalysis extends MathOperations {
    
    public boolean isPrime() {
        
        double num = getPrimenumber();
        if (num <= 1) { 
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
        
    }
    
    public long calculateFactorial() {
        double num = getFactorial();
       
        if (num < 0) {
            System.out.println("Error: Cannot calculate factorial of a negative number.");
            return -1;
        }
        long fact = 1;
        for (int i = 1; i <= (int)num; i++) {
            fact *= i;
        }
        return fact;
    }
    
    
    
}
