package it.polimi.galaxytrucker.Model.Game.States;

import it.polimi.galaxytrucker.Model.Enums.Color;
import it.polimi.galaxytrucker.Model.Enums.MatchType;
import it.polimi.galaxytrucker.Model.Game.Model;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class FixErrorsStateTest {
    private Model model;

    public FixErrorsStateTest() throws Exception {
        String username1 = "Daniele";
        String username2 = "Chiara";
        String username3 = "K";

        Color color1 = Color.BLUE;
        Color color2 = Color.GREEN;
        Color color3 = Color.RED;

        HashMap<String, Color> playerColors = new HashMap<>();
        playerColors.put(username1, color1);
        playerColors.put(username2, color2);
        playerColors.put(username3, color3);

        model = Model.instance(MatchType.LEVEL_TWO, playerColors);
        model.setCurrentState(new FixErrorsState());
    }

    private void buildShips(){

    }

    @Test
    void activity() {
    }
}