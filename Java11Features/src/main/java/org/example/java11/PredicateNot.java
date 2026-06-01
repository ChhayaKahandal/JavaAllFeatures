package org.example.java11;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
/*
In java 11 introduced instead of using ! not operation use not word.
and this best way for complex logic or complex condition .
filter(s -> !(s.isBlank() || s.length() < 3))
this says Keep strings that are:NOT blank AND length ≥ 3.so this is complex
and if we use not it is clearly show the condition.
 */
public class PredicateNot
{
    public static void main(String[] args)
    {

        //here we removing the numbers which are less than 10.
        List<Integer> numbers = List.of(5, 10, 15, 3, 20);

        List<Integer> result = numbers.stream()
                .filter(Predicate.not(n -> n < 10))
                .collect(Collectors.toList());

        System.out.println(result);//10,15,20
    }
}
