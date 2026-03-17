package multithreading;

import java.util.concurrent.*;

class Test3 {
    public String getFirstName(){
        try{
            Thread.sleep(5000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "Pricilla";
    }
    public String getLastName(){
        try{
            Thread.sleep(5000);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return "Ruby";
    }
}

public class CompletableFutureExample2 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        long startTime = System.currentTimeMillis();
        Test3 test3 = new Test3();

        CompletableFuture<String> completableFuture1 = CompletableFuture.supplyAsync(() -> test3.getFirstName());
        CompletableFuture<String> completableFuture2 = CompletableFuture.supplyAsync(() -> test3.getLastName());

//        completableFuture1.get();
//        completableFuture2.get();

        String completeName = completableFuture1.thenCombine(completableFuture2 , (str1 , str2) -> str1 + " "+str2).join();
        System.out.println(completeName);

        System.out.println(System.currentTimeMillis() - startTime);
    }
}
