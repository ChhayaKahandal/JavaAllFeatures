package org.example.java11;
import java.util.List;

/*var in lambda:
 var it is keyword which Let the compiler automatically decide the variable type.
 means java decides the datatype of variable.
 Internally java know datatype of variable.

 Ex:
 but java 11 introduced var beacuse
 it allows us to add annotation/metadata  like @NotNull,@Valid,@Nullable directly on that variables to validate input.
 here we take "var item" java internally do it "String var"
 and keep type inference.

 (@NotNull item) -> this is not allowed in java.
 (@NotNull var item) -> this is allowed in java.

Important Rule:
If you use var, then all parameters must use var.
Wrong:
(var a, b) -> a + b

Correct:
(var a, var b) -> a + b

 */
public class VarLambda
{
    public static void main(String[] args)
    {
            List<String> list = List.of("A", "B", "C");//here we create one immutable string(we cant add or remove element later)
            list.forEach((var item) -> System.out.println(item));
        }
    }

