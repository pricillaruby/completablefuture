package multithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Supplier;

class Test1 {
    public String getName() {
        System.out.println("name executed by: "+Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "Pricilla Ruby";
    }
}

public class CompletableFutureExample {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main run by: "+Thread.currentThread().getName());
        Test1 test1 = new Test1();

        // Like telling a worker to just do something, no result needed
//        CompletableFuture<String> name = CompletableFuture.runAsync(() -> test1.getName());

        CompletableFuture.supplyAsync(()-> test1.getName())
                .thenApply( string -> string.toUpperCase())
                .thenAccept( name -> System.out.println(name));  // here whatever returns test1.game , it consumes by the thenAccepy()
        //that means here the output takes as an input

        /*
          supplyAsync() -> submit the task
          thenApply() -> task applied to thread and it performs
          and transform into another
          thenAccept -> completion stage
          print it
         */

//        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(new Supplier<String>() {
//            @Override
//            public String get() {
//                return test1.getName();
//            }
////        });
//
//        String name = completableFuture.join(); // here also blocks
//        System.out.println(name);

         System.out.println("....");

         Thread.sleep(5000); //here we are holding main thread for 5s so that we can get the name
    }
}

/*
 CompletableFuture will create a pool of threads and use the thread for completing the task background
 Pool will be ForkJoinPool.commonPool-worker-1

 supplyAsync() -> always supplies the data -> gets and return result
 like get() in future -> here join() -> it blocks
 thenAccept() -> here it is a consumer , consumes the value
 thenCombine() -< It helps you to combine the result of two futures together.
 thenApply() -> To transforms the result
 allOf — Wait for ALL tasks to complete
 anyOf — Proceed when ANY ONE task completes
 exceptionally — Handle errors gracefully
 handle — Handle BOTH success and failure in one place
 */