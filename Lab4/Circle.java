package org.Lab4;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        if (radius <= 0) {
            throw new IllegalArgumentException("Must be positive number");
        }
        return Math.PI * (radius * radius);
    }

    public double calculateCircumference(){
        if (radius <= 0) {
            throw new IllegalArgumentException("Must be positive number");
        }
        return 2*(Math.PI *radius);
}

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }
}
