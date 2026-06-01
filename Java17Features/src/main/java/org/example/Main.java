package org.example;

public class Main
{
    public static void main(String[] args)
    {
        //runtime polymorph.
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());

    }
}