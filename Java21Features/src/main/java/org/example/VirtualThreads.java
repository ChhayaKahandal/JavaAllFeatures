package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/*
Concurrency = handling multiple tasks together.
Blocking operation = when a thread waits and cannot continue execution
1:In Platform Threads->
Thread.sleep(2000);
 Thread is:Blocked,Wasted,Cannot be reused.

2:In Virtual Threads->
1.Virtual thread starts on OS thread
2. Hits blocking call (sleep )
3. JVM pauses virtual thread
4. Detaches it from OS thread
5. now OS thread is free to runs another virtual thread /runs other tasks
6. when Sleep time completes JVM wakes up the virtual thread.


Virtual Threads:
->Virtual threads are lightweight which is managed by the JVM not by OS and takes very low memory.
->It can do tasks quickly without allocating much resources and space in the memory.
->It allows high concurrency and efficient handling of blocking operations,
->It allows you to create millions of threads without heavy resource usage.
->platform threads are managed by os,so it takes heavy meomory and create few threads near about few thousands max.
->they allow to write simple blocking code that scales to hundreds of thousands of concurrent task.
->Writing Scalable app is made possible using virtual threads.
we also called it as deamon thread.because it depends on non deamon thread.


jab hum platform thread banate hai to uski os thread ke sath one to one mapping hoti hai .
matlab t1 map to ost1,t2 map to os2,t3 map to ost3.
and in case of virtual threads ki many to one mapping hoti os thread ke sath.matlab ek os
thread ko multiple/millions virtual thread map ho sakte hai.or virtual and os threads ke bich
hamara tranditional thread as carrier rehta hai.
and thrread size of os is limited.
mhnjech jevha weserver kde request yeat tevha pratek request sathi webserver vrti ek thread banel.ani jevha memory sampel to
outofmemory error throw karl.


How?
S

 */
public class VirtualThreads
{
    public static void main(String[] args) throws InterruptedException {


          System.out.println(Thread.currentThread().getName()+" start..!!");
          System.out.println("Working on task..");

          //method1:now here we star working on virtual thread
        //var vt1=Thread.startVirtualThread(()->
         var vt1=Thread.ofVirtual().name("Virtual thread").start(()->
        {
            //thread ka code
            System.out.println("This is virtual thread");
            System.out.println(Thread.currentThread().getName()+" start..!!");//getting name of our virtual thread which is "Virtual Thread"
            for (int i = 1; i < 10; i++) {
                System.out.println("virtual thread " + i + "");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        vt1.join();//jab tak virtual thread vt1 ka exeecution khatam ho nhi jata tab tak main thrad wait karega.




        //method2:Here we are creating virtual thread using Executor service
       /* try(ExecutorService exService=Executors.newVirtualThreadPerTaskExecutor())
        {
            Future<String> f=exService.submit(()->
            {
            for (int i = 1; i < 10; i++)
            {
               System.out.println("virtual thread " + i + "");
              try
              {
                   Thread.sleep(1000);
                } catch (InterruptedException e)
              {
                    throw new RuntimeException(e);
              }
              }
            return "Task finished by" +Thread.currentThread();
          });



        } catch (Exception e)
        {
            e.printStackTrace();
        }








*/


        //Thread.sleep(100);//hamara main thread ko sleep kiya.
          System.out.println(Thread.currentThread().getName()+" end..!!");
      }

}
