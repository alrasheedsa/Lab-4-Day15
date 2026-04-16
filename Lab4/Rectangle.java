package org.Lab4;

public class Rectangle extends Shape {
    private double height;
    private double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public double calculateArea(){
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("height and width must be positive numbers");
        }
        return (height * width);
    }
    @Override
    public double calculateCircumference(){
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("height and width must be positive numbers");
        }
        return 2 * (height + width);
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "height=" + height +
                ", width=" + width +
                '}';
    }
}
