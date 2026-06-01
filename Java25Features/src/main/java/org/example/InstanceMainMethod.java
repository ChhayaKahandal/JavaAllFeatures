package org.example;

import static java.io.IO.println;

/*
Instance main method it is prview feature in java 25.
->if we have our Traditional main method and instance main method then in that case our main method
has get priority and it will run first.
only our main
->If the standard/traditional main method isn't found, it checks for a
 public static void main() method (with no parameters).
 and if we have  public static void main() and insatnce main method then priority goes to
 public static void main() method

 */
public class InstanceMainMethod
{

//    public static void main(String[] args)
//    {
//        System.out.println("Hello welcome");
//    }
    public static void main()
    {
        println("Hello welcome java..!!");
    }

    //Instance main method
    void main1()
    {
        println("hello..!!");
    }
}
