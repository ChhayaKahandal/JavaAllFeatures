package org.example;
/*
Pattern Matching → ONE condition check->Is this a String?
Switch Pattern Matching → MANY conditions check->What type is this object?"

instance of->used for one type check
switch->used for multiple type check.

1]Pattern matching for instance of->
->this is only used for type checking and casting.
->before java 17 we cheks the type of object using instance of at runtime
and then we manually convert that object reference type into the specific type (ex:String).
so there Extra line for casting and Risk of wrong casting.
->So java 17 provide feature Pattern matching where jvm does type casting
internally and assign that value to varibale(s).
so this removes boilerplateof code and risk of wrong catsing.


2]Pattern matching for switch case:
 */
public class PatternMatching
{
    public static void main(String[] args)
    {

        /*before java 17
        Object obj = "Hello Java";

        //the "obj " can be anything.
        //then here "instance of" checks the real type of obj at runtime.and without instance of we get runtime error.
        //it check if it is string then cast to string and then check length.

        if (obj instanceof String)
        {
            String s = (String) obj; //Tries to convert reference type to String .manual casting
            System.out.println(s.length());
        }
        */

        //using java 17

        /*Object obj = "Hello Java";

        if (obj instanceof String s)
        {
            System.out.println(s.length()); //10
        }*/






        /*
        Java 17 → preview only //testing pahse (needs enable-preview)
         Java 21 → fully supported
        Object obj1 = 25;

        switch (obj1)
        {
            case String st -> System.out.println("Name: " + st);
            case Integer i -> System.out.println("Age: " + i);
            case Double d -> System.out.println("Salary: " + d);
            default -> System.out.println("Unknown type");
        }*/
    }
}

