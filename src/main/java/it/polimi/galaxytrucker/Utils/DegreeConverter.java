package it.polimi.galaxytrucker.Utils;

public class DegreeConverter {
    public static int convert(int x){
        switch (x){
            case 0: return 0;
            case -90: return 90;
            case -180: return 180;
            case -270: return 270;
            case 90: return 270;
            case 180: return 180;
            case 270: return 90;
            default: return -5;
        }
    }

    public static int invert(int x){
        switch (x){
            case 0: return 0;
            case 90: return -90;
            case 180: return 180;
            case 270: return 90;
            default: return -5;
        }
    }
}
