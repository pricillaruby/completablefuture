package multithreading;

class Buzzer{
    int buzzer = 0;
    public synchronized void pressBuzzer(){
        buzzer++;
    }
}

class Teams implements Runnable{
    Buzzer buzzer;

    Teams(Buzzer buzzer){
        this.buzzer = buzzer;
    }

    @Override
    public void run() {
        for(int i = 0 ; i< 250 ; i++){
            buzzer.pressBuzzer();
        }
    }
}

public class SynchronizedExample {
    public static void main(String[] args) {
        Buzzer buzzer = new Buzzer();

        Thread team1 = new Thread(new Teams(buzzer));
        Thread team2 = new Thread(new Teams(buzzer));

        team1.start();
        team2.start();

        try{
            team1.join();
            team2.join();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println(buzzer.buzzer);
    }
}
