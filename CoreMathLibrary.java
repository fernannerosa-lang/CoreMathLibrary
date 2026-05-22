/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package coremathlibrary;

/**
 *
 * @author FernanCarl
 */
public class CoreMathLibrary {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Arithmetic arith = new Arithmetic();
        arith.setOperand1(15);
        arith.setOperand2(10);
        System.out.println(arith.add());
        arith.setOperand1(20);
        arith.setOperand2(0);
        System.out.println(arith.divide());
        Geometry geo = new Geometry();
        geo.setRadius(5);
        System.out.println(geo.calculateCircleArea());
        geo.setRadius(-3);
        NumberAnalysis num = new NumberAnalysis();
        num.setPrimenumber(7);
        System.out.println(num.getPrimenumber() + " being prime is: " + num.isPrime() + ".");
        num.setPrimenumber(10);
        System.out.println(num.getPrimenumber() + " being prime is: " + num.isPrime() + ".");
        num.setFactorial(5);
        System.out.println(num.getFactorial() + " factorial is: " + num.calculateFactorial() + "." );
        
    }
    
    
}
