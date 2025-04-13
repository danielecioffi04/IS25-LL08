package it.polimi.galaxytrucker.Model.Game;

public class Hourglass implements Runnable{
    private static Hourglass instance;
    private int remainingTime;
    private boolean flipped = false;
    private boolean ended = false;

    private Hourglass(){
        remainingTime = 60;
    }

    public static Hourglass getInstance(){
        if(instance == null) instance = new Hourglass();
        return instance;
    }

    @Override
    public void run() {
        while(!flipped){
            remainingTime -= 1;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Remaining time: "+ remainingTime);
            if(remainingTime == 0) remainingTime = 0;
        }
        while(remainingTime != 0){
            remainingTime -= 1;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Remaining time: "+ remainingTime);
        }
        ended = true;
    }

    public boolean isEnded() {
        return ended;
    }

    public synchronized void flip(){
        remainingTime = 60;
        flipped = true;
    }
}
