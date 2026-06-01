package org.example;

import org.example.Demo;

import static java.io.IO.println;

/*
/*
-> It allows you to write statements BEFORE calling another/parent constructor (this() or super()).

-> Earlier (old Java):
   super() or this() MUST be the first statement in constructor.
   Agar pehle koi bhi statement likhte the → compile-time error.

-> Now (Flexible Constructor Bodies - Java 25):
   You can write code BEFORE super() or this().

-> BUT internally JVM ka behavior change nahi hua hai:
   JVM STILL ensures that parent constructor is executed FIRST.

-> Execution Flow:
   1. main() method executes
   2. Object of child class is created
   3. Child constructor is called
   4. JVM internally calls parent class constructor FIRST
   5. Parent constructor executes
   6. Then child constructor body executes (top to bottom)

-> Important:
   Even if you write super() later in code,
   JVM executes it FIRST internally.

-> So logically execution hamesha aisa hota hai:
   Parent → Child

-> This feature only improves CODE FLEXIBILITY,
   not actual execution order.

-> Use Case:
   Useful for writing validation, logging, or pre-processing
   before constructor chaining (this/super).


 */
public class FlexibleConstructorBodies extends Demo
{

    /*

     //old rule
    FlexibleConstructorBodies
    {
    System.out.println("Hello");
        super(); // must be first than println//super baad me diya print statement ke to error deta hai

    }
     */

//child class constructor
    FlexibleConstructorBodies()
    {
        println("Before super"); // allowed now
        super();
        println("After super");
        println(this);

    }

   public static void main(String[] args)
    {
        FlexibleConstructorBodies obj=new FlexibleConstructorBodies();


    }


}
