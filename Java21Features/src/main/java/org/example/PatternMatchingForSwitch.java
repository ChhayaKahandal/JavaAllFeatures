package org.example;
/*
PatternMatchingForSwitch:
Ye Switch statement me type check , casting ,variable creation ek hi step me karta hai.
before java 21 switch only works with primitives/string and manually
casting krna padta tha,so its leads to boilerplate of code.

but Java21 introduced Pattern matching where switch works on any type of object.
case String s ->It internally checks type of object,done manually casting,variable creation.


 */
public class PatternMatchingForSwitch {
    public static void main(String[] args)
    {
        /*
        Object obj = "Hello";

        if (obj instanceof String) {
            String s = (String) obj;   // manual cast and assign to variable.
            System.out.println("String: " + s);

        } else if (obj instanceof Integer) {
            Integer i = (Integer) obj;
            System.out.println("Integer: " + i);

        } else {
            System.out.println("Unknown");
        }
*/




                Object obj = 10;

                String result = switch (obj)
                {
                    case Integer i -> "Integer: " + i;
                    case String s -> "String: " + s;
                    default -> "Unknown";
                };

                System.out.println(result);//10
            }
        }



