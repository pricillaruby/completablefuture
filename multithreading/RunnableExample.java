package multithreading;

class Cook1 implements Runnable {
    @Override
    public void run() {
        System.out.println("Cutting Vegetables: "+Thread.currentThread().getName());
        System.out.println("On the stove and pour oil : "+Thread.currentThread().getName());
        System.out.println("Cook the vegetables: "+Thread.currentThread().getName());
        System.out.println("Serve the food: "+Thread.currentThread().getName());
    }
}

public class RunnableExample {
    public static void main(String[] args) {
        for(int i = 0 ; i < 5 ; i++){
            Cook1 cook = new Cook1();
            Thread thread = new Thread(cook);
            thread.start();
        }
    }
}
