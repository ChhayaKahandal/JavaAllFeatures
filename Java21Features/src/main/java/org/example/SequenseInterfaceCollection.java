package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/*
Java 21 introduced SequencedCollection and SequencedSet APIs
to provide a consistent way to access and manipulate
first and last elements in List & set &deque using methods like
getFirst(), getLast(), addFirst(), addLast(), and reversed(),
eliminating manual eliminating manual logic and improving readability.
 */
public class SequenseInterfaceCollection
{

        public static void main(String[] args) {

            List<Integer> list = new ArrayList<>();

            //Old way:Add elements (only add at end)
            list.add(10);
            list.add(20);
            list.add(30);
            //new way Add elements add at end)
            // Add elements
            list.addLast(10);
            list.addLast(20);
            list.addLast(30);


            //Old:Add at first (manual)
            list.add(0, 5);
            // New:Add at first
            list.addFirst(5);



            //Old:find First element
            int first = list.get(0);
            // New:First element
            int first1 = list.getFirst();



            // Old:Last element
            int last = list.get(list.size() - 1);
            //New: Last element
            int last1 = list.getLast();


            System.out.println("old List: "+list);
            // Old:Remove first
            list.remove(7);
            System.out.println("New List: "+list);
            //new
            list.removeFirst();




            // Old:Remove last
            list.remove(list.size() - 1);
            // New:Remove last
            list.removeLast();

            //Old: Reverse (This modifies our original list)
            Collections.reverse(list);
            // New:Reverse (SAFE - view, original unchanged)
            List<Integer> reversed = list.reversed();

            // Print all
            System.out.println("List: " + list);
            System.out.println("First: " + first);
            System.out.println("Last: " + last);
        }
    }

