package it.polimi.galaxytrucker.Utils;

import it.polimi.galaxytrucker.Model.Enums.Color;

/**
 * Parses a string to color
 */
public class ColorParser {
    public static Color parseString(String str){
        return switch (str.toLowerCase()) {
            case "yellow" -> Color.YELLOW;
            case "red" -> Color.RED;
            case "blue" -> Color.BLUE;
            case "purple" -> Color.PURPLE;
            case "green" -> Color.GREEN;
            case "white" -> Color.WHITE;
            default -> null;
        };
    }

}
