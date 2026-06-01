package org.example;
import static java.io.IO.println;
import static java.io.IO.readln;

/*

 */
public class JavaConsoleInputAndOutput
{
    void main()
    {
        //for print statement.
        //println()
        println("How are you..!!");
        println("I am fine..!!");
        println("How are you..!!");




        //readln()
        //to take input we dont need scanner class
        var name=readln("Enter your name");
        println("Hello" +name);
    }
}
