package org.example;

public non-sealed class Rectangle extends Shape
{
    double length;
    double breadth;

    public Rectangle(double length, double breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double area()
    {
        return length * breadth;
    }

}