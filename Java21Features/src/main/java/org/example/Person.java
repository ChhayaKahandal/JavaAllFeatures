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
public record Person(String name, int age)
{

}
