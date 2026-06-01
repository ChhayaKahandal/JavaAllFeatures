package org.example;

public final class Circle extends Shape
{
    double rad;
    public Circle(double radius)
    {
        this.rad = radius;
    }


    @Override
    public double area()
    {
        return Math.PI * rad * rad;//pir2
    }
}
