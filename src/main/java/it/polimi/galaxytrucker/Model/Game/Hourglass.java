package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassEndedMessage;
import it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages.HourglassUpdatedMessage;
import it.polimi.galaxytrucker.Network.Server.Server;

import java.io.IOException;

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
    private Server server;

    /**
     * Initializes remainingTime to 60
     */
    private Hourglass(Server server){
        remainingTime = defaultTime;
        this.server = server;
    }

    /**
     * Singleton getInstance()
     * @return
     */
    public static Hourglass getInstance(Server server){
        if(instance == null) instance = new Hourglass(server);
        return instance;
    }

    /**
     * Method that is called when Hourglass thread is started. Thread ends when hourglass has been flipped once and remainingTime == 0
     */
    @Override
    public void run() {
        while(!flipped){
            if(remainingTime <= 0 && !ended) remainingTime = 0;
            else{
                remainingTime -= 1;
                try {
                    server.broadcastMessage(new HourglassUpdatedMessage(remainingTime));
                } catch (IOException e) {
                    System.out.println("hourglass stopped");
                    return;
                }
            }

            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                System.out.println("hourglass stopped");
                return;
            }
            //System.out.println("Remaining time: "+ remainingTime);
        }
        while(remainingTime != 0 && !ended){
            remainingTime -= 1;
            try {
                server.broadcastMessage(new HourglassUpdatedMessage(remainingTime));
            } catch (IOException e) {
                System.out.println("hourglass stopped");
                return;
            }
            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                System.out.println("hourglass stopped");
                return;
            }
            //System.out.println("Remaining time: "+ remainingTime);
        }
        ended = true;
        ShipBuildingController.getInstance().setShipPhaseEnded(true);
    }

    /**
     * isEndend() getter
     * @return
     */
    public boolean isEnded() {
        return ended;
    }

    public void setEnded(boolean ended) {
        this.ended = ended;
    }

    public boolean isFlipped() {
        return flipped;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    /**
     * Method that flips the hourglass.
     * If this method is called when the hourglass has already been flipped then this method ends without doing anything
     */
    public synchronized boolean flip(){
        if(flipped || remainingTime != 0) return false;
        remainingTime = defaultTime;
        flipped = true;
        System.out.println("flipped!");
        return true;
    }
}
