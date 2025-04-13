package it.polimi.galaxytrucker.Model.Game;

import it.polimi.galaxytrucker.Enums.Color;
import it.polimi.galaxytrucker.Enums.MatchType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void instance() throws Exception {
        Model.instance(MatchType.LEVEL_TWO, new ArrayList<Color>(), new ArrayList<String>());
        Thread.sleep(4000);
        Model model = Model.instance();
        Hourglass hourglass = model.getHourglass();
        hourglass.flip();
        System.out.println("flipped");
        while(!hourglass.isEnded()){
            System.out.println(hourglass.isEnded());
            Thread.sleep(5000);
        }
        System.out.println("ended");
    }
}