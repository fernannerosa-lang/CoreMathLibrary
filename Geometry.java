/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coremathlibrary;

/**
 *
 * @author FernanCarl
 */
public class Geometry extends MathOperations {
    
    @Override
    public void setRadius(double radius) {
        if (radius < 0) {
            System.out.println("Error: Dimension cannot be negative."); 
        } else {
            super.setRadius(radius); 
        }
    }
    
    public double calculateCircleArea() {
        double r = getRadius();
        return Math.PI * (r * r); 
    }
    
}
