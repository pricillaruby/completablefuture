package multithreading;

class Dog {

}

class Cook extends Thread {
    @Override
    public void run() {
        System.out.println("Cutting Vegetables: "+Cook.currentThread().getName());
        System.out.println("On the stove and pour oil : "+Cook.currentThread().getName());
        System.out.println("Cook the vegetables: "+Cook.currentThread().getName());
        System.out.println("Serve the food: "+Cook.currentThread().getName());
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        for(int i = 0 ; i < 5 ; i++){
            Cook cook = new Cook();
            cook.start();
        }
    }
}
/*
 getId() -> To assign a unique Id for thread
 sleep() -> To make the thread to wait
 setName() -> To give thread name
 getName() -> To get the thread name
 setPriority -> to set priority for threads
 MIN-Priority = 1 , MAX_Priority = 10 , Default = 5
 getPriority -> to get priority of the thread
 isAlive() -> To check thread is active or not
 join() -> after running above threads , then only run after join () threads.

 */

/*
 Thread Pool :
    It contains all the threads
    If we write any API , user requests => So any one of the available thread from the thread Pool
    executes the user request and finish and returns to user and again thread goes to threadpool
    and wait for other tasks
    It is inside the tomcat server
    one thread is assign for each request
 */