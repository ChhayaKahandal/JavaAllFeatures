package org.example;
/*
->ScopedValue is a safe and modern way to share read-only data across methods and
threads within a limited scope.
->ScopedValue ek temporary aur safe tarika hai data share karne ka, jo sirf ek block ke
 andar hi available hota hai.
 ->Old approach mein ,Data pass karo ya manage karo manually.
 ->In new approach No need to pass parameter,Automatic cleanup means Scope end → value automatically removed,
   Value cannot be changed once set(immutable),Limited scope (VERY IMPORTANT) Value exists only inside block.
 */
public class ScopeValue
{
    //Old way:
    /*
    1:Main method executes we call process() and pass String "Rahul" as user.
     public static void main(String[] args)
      {
        process("Rahul");
    }

     2:this Method receives "Rahul" in variable user.
       Then it calls print(user) and here Again passing "Rahul"
    static void process(String user)
     {
        print(user);//now user=Rahul
    }

    3:here Receives "Rahul" again and prints it.
    static void print(String user)
     {
        System.out.println(user);
    }

    so here we sending Rahul/same data again and again which leads to boilerplate of code.

     */

    /*
    New way:
    //here we created one new key USER only.(This is not value.Means the USER is only just empty lable/name)
    static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args)
    {
         //For this block, USER = Rahul rahega.
         here JVM creates a temporary scope.Inside that scope:USER mein Rahul value assign hogi.
         and we Call method process() with no parameter)
        ScopedValue.runWhere(USER, "Rahul", () -> {
            process();
        }); //here our scope ends and USER → removed automatically.
    }
    //here No parameter needed & Still calling print()
    static void process()
    {
        print();//here we Call another method
    }

  //here we getting value of user which is Rahul.
  //JVM checks current scope.Finds:USER → Rahul & Returns "Rahul"
    static void print()
     {
        System.out.println(USER.get());
    }
}
     */


}
