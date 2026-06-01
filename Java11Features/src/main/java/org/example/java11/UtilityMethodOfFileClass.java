package org.example.java11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/*
this method used to write the data in text file and read the data from text file.
before java 11 we have to manually convert that string data into byte
and byte into string.so that was complex way and also biolerplate code needed.
Java 11 introduced writeString() and readString() to remove unnecessary byte conversions,
 reduce boilerplate code, and make file handling simple, readable, and error free.

 */
public class UtilityMethodOfFileClass
{
    public static void main(String[] args) throws IOException
    {

    // here we specify the location of text file
    Path file =  Paths.get("C:", "Users", "user", "OneDrive", "Desktop", "JavaFeatures", "hello.txt");

    // write string into file.
    Files.writeString(file, "Welcome,We are Java developers..!!", StandardOpenOption.CREATE,
            StandardOpenOption.WRITE);

    //Files.write(path, "Hello".getBytes());using old

    // read data from file.
    String data = Files.readString(file);

    //reading file
        //byte[] bytes = Files.readAllBytes(path);
        //String data = new String(bytes);//old way

    System.out.println(data);
   }
}
