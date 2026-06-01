package org.example;

/*
RecordPatternMatching:
Checking an object's type and extracting its data (fields) in a single step.
Record patterns make it easier to deconstruct records and access
their components without calling getter methods repeatedly.
In old approch we first check object type,then do manual casting ,
we are doing manual extraction of variable by calling getters.
but in new feature  we checking type of object.agar person object hoga to
automatic extraction hoga variable ka.no getter calls

 */
public class RecordPatternMatching
{
        public static void main(String[] args)
        {

            //Object obj = new Person("Aman", 25);
            Person obj = new Person("Aman", 25);
            if (obj instanceof Person(String name, int age))//here we checking type of object.agar person object hoga to
                                                          // and automatic extraction of variable.no getter calls
            {
                System.out.println(name);//
                System.out.println(age);
            }

            /*Old approach:
            Object obj = new Person("Aman", 25);
             if (obj instanceof Person)//here we checking type
            {
            Person p = (Person) obj;   // manual casting required

           String name = p.name();    // here we are doing manual extraction of variable
           int age = p.age();

              System.out.println(name + " " + age);
}
             */

        }
}

