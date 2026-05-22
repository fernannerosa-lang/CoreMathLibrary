/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coremathlibrary;

/**
 *
 * @author FernanCarl
 */
public class Arithmetic extends MathOperations {
    
    public double add() {
        return getOperand1() + getOperand2();
    }
    
    public double subtract() {
        return getOperand1() - getOperand2();
    }
    
    public double multiply() {
        return getOperand1() * getOperand2();
    }
    
    public double divide() {
        if ( getOperand2()==0 ) {
            System.out.println("You cannot divide by zero.");
            return 0;
        }
        return getOperand1() / getOperand2();
    }
    
}
