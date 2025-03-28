package it.polimi.galaxytrucker.Model.Tiles;

import it.polimi.galaxytrucker.Model.Tiles.Utils.Connector;

public class Shield extends Tile{
    private boolean right_protected;
    private boolean left_protected;
    private boolean top_protected;
    private boolean bottom_protected;
    /**
     * Shield's constructor
     *
     * @param right_side  right side of the tile
     * @param left_side   left side of the tile
     * @param top_side    top side of the tile
     * @param bottom_side bottom side of the tile
     * @param right_protected tells if the right side is protected
     * @param left_protected tells if the left side is protected
     * @param top_protected tells if the top side is protected
     * @param bottom_protected tells if the bottom side is protected
     */
    public Shield(Connector right_side, Connector left_side, Connector top_side, Connector bottom_side,
                  boolean right_protected, boolean left_protected, boolean top_protected, boolean bottom_protected, String image) {
        super(right_side, left_side, top_side, bottom_side, image);
        this.right_protected = right_protected;
        this.left_protected = left_protected;
        this.top_protected = top_protected;
        this.bottom_protected = bottom_protected;
    }

    public boolean isRight_protected() {
        return right_protected;
    }

    public boolean isLeft_protected() {
        return left_protected;
    }

    public boolean isTop_protected() {
        return top_protected;
    }

    public boolean isBottom_protected() {
        return bottom_protected;
    }

    @Override
    public String toString() {
        return "Shield{" +
                "right_protected=" + right_protected +
                ", left_protected=" + left_protected +
                ", top_protected=" + top_protected +
                ", bottom_protected=" + bottom_protected +
                "} " + super.toString();
    }
}
