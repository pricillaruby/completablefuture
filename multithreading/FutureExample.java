package multithreading;

import java.util.concurrent.*;

class Test {
    public String getFirstName(){
        try{
            Thread.sleep(2000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "Pricilla";
    }
    public String getLasttName(){
        try{
            Thread.sleep(2000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "Ruby";
    }
}

public class FutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        long startingTime = System.currentTimeMillis();
        Test test = new Test();

//        String firstName = test.getFirstName(); //blocking call not dependent
//        String lastName = test.getLasttName(); //blocking call  not dependent
        // so we can make this is asynchronous

        Callable<String> firstNameCallable = new Callable<String>() {
            @Override
            public String call() throws Exception {
                System.out.println("First name executed by : "+ Thread.currentThread().getName());
                return test.getFirstName();
            }
        };

        Callable<String> lastNameCallable = new Callable<String>() {
            @Override
            public String call() throws Exception {
                System.out.println("Last name executed by : "+ Thread.currentThread().getName());
                return test.getLasttName();
            }
        };

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<String> firstNameFuture = executorService.submit(firstNameCallable);
        Future<String> lastNameFuture = executorService.submit(lastNameCallable);

        String firstName = firstNameFuture.get(); //blocking call
        String lastName = lastNameFuture.get(); // blocking call

        //here last name should wait until we get first name , so here we need to wait
        // another disadvantage is , we don't have any feature to combine the result.
        // This can be avoided by completable future
        // both future and completable future are same , but there is also a completable future

        String completeName = firstName + " " + lastName;

        System.out.println(completeName);
        System.out.println(System.currentTimeMillis() - startingTime);
    }
}
