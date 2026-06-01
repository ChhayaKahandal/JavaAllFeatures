package org.example;

/*
Records in Java 17 provide a  way to create immutable data classes by
automatically generating constructors, getters, equals,
 hashCode, and toString methods, reducing boilerplate code but not provide setters.
 becuase of immutabily .Once object is created → cannot change.

 Used mostly for Spring Boot DTOs,apis request/reposne.we cant use it for
 Database Entity (JPA) becuase hibernate need muatable data,aslo the classes where we write
 buisness logic and alos for objects where sates changes.(User balance, account status → NOT record)

 Suppose we have one Student entity with field id,name,age
 then we provide the constructors,getters,tostring methods,equal and hashcode method
 manually.
 but when we define it as records then it will provide it automatically.

 Rule:
 ->If we create record then Fields are final automatically(immutable).You cannot change values after creation.
 ->Its structure is fixed.You cannot add extra instance variable.but static var allow.and we can also add methods
 ->Records are ONLY used for storing data, not for business logic.

 */
public record Student(int id,String name) {
    // private int x;//not allowed instance var
    static int count = 0; // static variable allowed

}

    /*Old way

    private int id;
    private String name;

    //constructor
    public Records(int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    //getter
    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    //to string
    @Override
    public String toString()
    {
        return "Records{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
 */


