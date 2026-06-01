package org.example.java11;

import java.util.List;

/*
Converting collections to array:
before java 11 when we want to convert collection into array
then we create an empty array with size 0 and provide it to java.
String[] arr = list.toArray(new String[0]);

list.toArray(...) here Java checks list size is 2.
List<String> list = List.of("Java", "Spring");

and here Java sees your array is too small becuse we provided size 0.
So it creates a new array internally and copies data.
arr = ["Java", "Spring"];

and using java 11:
String[]::new ->Java calls this internally like:size -> new String[size];
This means:"Create array when needed".
like in this example java check size is 2 and it creates the array of size 2 and cpies data.
In this case you give instruction, Java creates correct array.
and in old way you give empty array, Java replaces it.


Output:
It improves Performance,readabiliy.
In Earlier Java may create extra temporary array
Now in java 11 there is Direct array creation using function.
 */
public class CollectionsToArray
{
    public static void main(String[] args) {

        List<String> list = List.of("Java", "Spring");

        String[] arr = list.toArray(String[]::new);

        for (String s : arr)
        {
            System.out.println(s);
        }
    }
}
