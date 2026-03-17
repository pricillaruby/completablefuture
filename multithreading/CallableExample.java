package multithreading;

import java.util.concurrent.*;

class Sample implements Callable<String>{

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 10; i++) {
            System.out.println("run by runnable  " + Thread.currentThread().getName());
        }

        return "Done by call method";
    }
}

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(1);
        Future<String> valueFromCallMethod = executorService.submit(new Sample());
        //System.out.println(valueFromCallMethod.get());
        /*
        This is the problem of future
        because get() is an blocking call
        here we submit the task , so it calls the sample , once it gets finished
        then only it return the value
        so it waits for the wait value until it completes.
        it will wait or holds
        this is the biggest disadvantage of future

        For this they have introduced Completable Future
        1. Future -> This only give the async functionality but it has disadvantages
        2. Completable Future
        3. Fork and Join Framework
        4. Parallel Stream
        5. Virtual Threads (Java 21)
         */
        for (int i = 0; i < 10; i++) {
            System.out.println("run by main thread "+Thread.currentThread().getName());
        }

        System.out.println(valueFromCallMethod.get());
    }
}
