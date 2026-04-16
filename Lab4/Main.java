package org.Lab4;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println(" ");


        Circle circle1=new Circle(4.0);
        System.out.println("The Area Of Circle ->" + Math.PI +" * "+circle1.getRadius()+" power 2 " + " = " +circle1.calculateArea());
        System.out.println("The Circumference Of Circle ->" +" 2 * "+ Math.PI +" * "+circle1.getRadius()+ " = " +circle1.calculateCircumference());
        System.out.println(" ");


        Rectangle rectangle1=new Rectangle(10,20);
        System.out.println("The Area Of Rectangle -> " + rectangle1.getHeight()+" * "+ rectangle1.getWidth() +" = " +rectangle1.calculateArea());
        System.out.println("The Parameter Of Rectangle ->  2 ( "+rectangle1.getHeight()+" + "+rectangle1.getWidth()+ ") = "+ rectangle1.calculateCircumference());
        System.out.println(" ");


        Triangle triangle1=new Triangle(5,7);
        System.out.println("The Area Of Triangle -> (" + triangle1.getHeight() +" * "+triangle1.getBase()+") * 0.5 = "+ triangle1.calculateArea());
        System.out.println("The Parameter Of Triangle -> ("+ triangle1.getBase()+" + "+ triangle1.getBase()+" + "+ triangle1.getBase()+") = "+ triangle1.calculateCircumference());




    }
}
