package org.Lab4;

public class Triangle extends Shape{
    private double height;
    private double base;

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }
    @Override
    public double calculateArea(){
        if (height <= 0 || base <= 0) {
            throw new IllegalArgumentException("height and width must be positive numbers");
        }

        return (height * base)*0.5;
    }
    @Override
    public double calculateCircumference(){
        if (height <= 0 || base <= 0) {
            throw new IllegalArgumentException("height and width must be positive numbers");
        }
        return (base + base + base);
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "height=" + height +
                ", base=" + base +
                '}';
    }
}
