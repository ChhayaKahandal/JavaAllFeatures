package org.example;

import java.util.Random;
import java.util.random.RandomGenerator;

/*
PSEUDORANDOM NUMBER GENERATOR:
->Random random = new Random();
->Earlier Java had only Single Random utility class.
where Only one main algorithm is available inside it.
that is Linear Congruential Generator (LCG) which is math formula used to generate random number.
nextSeed = (oldSeed × 25214903917 + 11) % 2^48
->So iske random numbers ki value Predictable hogi if seed is known.
so it is not suitable for high-quality randomness.


->Java introduced a new RandomGenerator API/interface(java.util.random.RandomGenerator)
->which has multiple alogorithm likeL64X128MixRandom,Xoshiro256PlusPlus,SplittableRandom which
->harder to predicate result if we kow seed.
->multiple algorithm
->performansce is better than old.
 */
public class PseudoRandomNumbergenerator
{
    public static void main(String[] args)
    {

        /*humne ek starting seed diya 4.matlab kis number se start karna hai.
        to internally ek formula work hoga usse next value generate hogi.
        aur jo value ayegi wo variable "a" ke liye print hogi.
        then next wo "a" ki value seed consider hogi and formula chalega and
        value milegi "b" ke liye.
        then "b" ki value new seed consider hogi,formula chalgea and "c" ke liye value milegi.
        agar hum seed ki value nhi dete to java internally current time or System time
        in milliseconds me leta hai*/
    /*Random r = new Random(4);

    int a = r.nextInt(10);
    int b = r.nextInt(10);
    int c = r.nextInt(10);

        System.out.println(a);//seed=4//6
        System.out.println(b);//seed=6//8
        System.out.println(c);//seed=8//1

        */

        //new way java 17
        RandomGenerator r =RandomGenerator.of("L64X128MixRandom");
       //for give seed after that we write .create(4)

        int a = r.nextInt(10);
        int b = r.nextInt(10);
        int c = r.nextInt(10);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

}
}