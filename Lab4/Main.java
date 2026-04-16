package org.Lab4;
public class Main {
    static void main() {
        System.out.println(" ");


        Circle circle1=new Circle(4);
        circle1.setRadius(4);
        System.out.println("The Area Of Circle ->" + Math.PI +" * "+circle1.getRadius()+" power 2 " + " = " +circle1.calculateArea());
        System.out.println("The Circumference Of Circle ->" +" 2 * "+ Math.PI +" * "+circle1.getRadius()+ " = " +circle1.calculateCircumference());
        System.out.println(" ");


        Rectangle rectangle1=new Rectangle(10,20);
        rectangle1.setHeight(10);
        rectangle1.setWidth(20);
        System.out.println("The Area Of Rectangle -> " + rectangle1.getHeight()+" * "+ rectangle1.getWidth() +" = " +rectangle1.calculateArea());
        System.out.println("The Parameter Of Rectangle ->  2 ( "+rectangle1.getHeight()+" + "+rectangle1.getWidth()+ ") = "+ rectangle1.calculateCircumference());
        System.out.println(" ");


        Triangle triangle1=new Triangle(5,7);
        triangle1.setHeight(5);
        triangle1.setBase(7);
        System.out.println("The Area Of Triangle -> (" + triangle1.getHeight() +" * "+triangle1.getBase()+") * 0.5 = "+ triangle1.calculateArea());
        System.out.println("The Parameter Of Triangle -> ("+ triangle1.getBase()+" + "+ triangle1.getBase()+" + "+ triangle1.getBase()+") = "+ triangle1.calculateCircumference());




    }
}
