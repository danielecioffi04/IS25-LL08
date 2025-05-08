package it.polimi.galaxytrucker.Utils;

import it.polimi.galaxytrucker.Model.Enums.Color;

public class CentralCabinImageParser {
    public static String parseColor(Color color){
        String centralCabinImage;

        switch (color){
            case Color.GREEN -> centralCabinImage = "/Images/Tiles/GT-new_tiles_16_for web34";
            case Color.BLUE -> centralCabinImage = "/Images/Tiles/GT-new_tiles_16_for web33";
            case Color.RED -> centralCabinImage = "/Images/Tiles/GT-new_tiles_16_for web52";
            case Color.YELLOW -> centralCabinImage = "/Images/Tiles/GT-new_tiles_16_for web61";
            default -> centralCabinImage = null;
        }

        return centralCabinImage;
    }
}
