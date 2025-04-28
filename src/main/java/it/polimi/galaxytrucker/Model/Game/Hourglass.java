package it.polimi.galaxytrucker.Model.Game;

/**
 * Hourglass class implementation
 */
public class Hourglass implements Runnable{
    private final int defaultTime = 60;
    private final int sleepTime = 1000;
    private static Hourglass instance;
    private int remainingTime;
    private boolean flipped = false;
    private boolean ended = false;

    /**
     * Initializes remainingTime to 60
     */
    private Hourglass(){
        remainingTime = defaultTime;
    }

    /**
     * Singleton getInstance()
     * @return
     */
    public static Hourglass getInstance(){
        if(instance == null) instance = new Hourglass();
        return instance;
    }

    /**
     * Method that is called when Hourglass thread is started. Thread ends when hourglass has been flipped once and remainingTime == 0
     */
    @Override
    public void run() {
        while(!flipped){
            if(remainingTime <= 0) remainingTime = 0;
            else remainingTime -= 1;

            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //System.out.println("Remaining time: "+ remainingTime);
        }
        while(remainingTime != 0){
            remainingTime -= 1;
            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //System.out.println("Remaining time: "+ remainingTime);
        }
        ended = true;
    }

    /**
     * isEndend() getter
     * @return
     */
    public boolean isEnded() {
        return ended;
    }

    public boolean isFlipped() {
        return flipped;
    }

    /**
     * Method that flips the hourglass.
     * If this method is called when the hourglass has already been flipped then this method ends without doing anything
     */
    public synchronized void flip(){
        if(flipped) return;
        remainingTime = defaultTime;
        flipped = true;
        System.out.println("flipped!");
    }
}
