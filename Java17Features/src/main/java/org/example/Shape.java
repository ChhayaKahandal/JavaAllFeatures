package org.example;
/*
before java 17 there is no control over inheritance.
means any class extend the base class.So there is Security risk in domain models.
Sealed classes restrict which class can extend them.
It provides control over the inheritance.

Rule:
1:selaed class sould be declare using "sealed" keyword and declare allowed subclasses using permits kewyword.
2:Every subclass of a sealed class MUST declare ONE of these:
->final(means we declare Circle class as final so no any class can extend circle class or
End of inheritance chain).
->non-sealed(we decalared our Recatangle class as "non-sealed" .here we removes restriction.
means any class can extend our Rectangle clas.)
->We can also make childe class as sealed class using sealed keyword
public sealed class Rectangle extends Shape permits Square
 {
}

 */

public sealed class Shape permits Circle, Rectangle
{


    // Common method (optional override in subclasses)
    public double area()
    {
        return 0;
    }
}
