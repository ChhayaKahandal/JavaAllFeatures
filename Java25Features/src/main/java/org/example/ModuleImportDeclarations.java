package org.example;

import module java.base;

/*
->Import module declaration means importing a whole module at once so that all
its usable packages become available in your code.
->Import module = ek line me poora module lao aur repeated imports hatao”.
->so it eliminates need to import :Instead of importing classes/packages again and again,
you can import everything from a module in one line.
-> It works at module level (not class or package level)
(Ye module level par kaam karta hai).
->Module level ka matlab hai poora bada group ek saath lana, na ki chhoti chhoti cheeze(class/package) alag-alag”
-> Only exported packages are accessible
(Sirf wahi packages milte hain jo module allow karta hai)
 */
public class ModuleImportDeclarations
{
    /*Old way
    import java.util.ArrayList;
    import java.util.HashMap;
    import java.util.List;
     public class ModuleImportDeclarations
     {
       public static void main(String[] args)
          {

        List<String> list = new ArrayList<>();
        HashMap<Integer, String> map = new HashMap<>();
          }
        }

*/



        //New Way
  public static void main(String[] args)
     {
         // List (one-line add)
         List<String> list = List.of("Apple", "Banana", "Mango");
         // Print List
         for (String item : list)
         {
             System.out.println(item);
         }

        Map<Integer, String> map = Map.of(
                1, "One",
                2, "Two",
                3, "Three"
        );


         // Print Map
         for (Integer key : map.keySet())
         {
             System.out.println(key + " -> " + map.get(key));
         }
     }
}



