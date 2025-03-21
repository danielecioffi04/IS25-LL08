package it.polimi.galaxytrucker.Model.Tiles;

/**
 * abstract class Tile, it contains the sides and the type of connector (0,1,2,3)
 */
public abstract class Tile {
    private int right_side;
    private int left_side;
    private int top_side;
    private int bottom_side;
    private int rotation;
    private String image;

    /**
     * Tile constructor
     * @param right_side right side of the tile
     * @param left_side left side of the tile
     * @param top_side top side of the tile
     * @param bottom_side bottom side of the tile
     */
    public Tile(int right_side, int left_side, int top_side, int bottom_side, String image) {
        this.right_side = right_side;
        this.left_side = left_side;
        this.top_side = top_side;
        this.bottom_side = bottom_side;
        this.image = image;
        this.rotation = 0;
    }

    /**
     * right_side getter
     * @return right_side
     */
    public int getRight_side() {
        return right_side;
    }

    /**
     * left_side getter
     * @return left_side
     */
    public int getLeft_side() {
        return left_side;
    }

    /**
     * top_side getter
     * @return top_side
     */
    public int getTop_side() {
        return top_side;
    }

    /**
     * bottom_side getter
     * @return bottom_side
     */
    public int getBottom_side() {
        return bottom_side;
    }

    /**
     * rotation getter
     * @return rotation
     */
    public int getRotation() {
        return rotation;
    }

    /**
     * setRotation sets the rotation of the tile and also updates all the sides
     * @param rotation it's the angle of rotation
     */
    public void setRotation(int rotation) {
        this.rotation = rotation;
        if(this.rotation == 90){
            int temp_top = this.top_side;
            this.top_side = this.right_side;
            this.right_side = this.bottom_side;
            this.bottom_side = this.left_side;
            this.left_side = temp_top;
        }
        else if(this.rotation == 180){
            int temp_top = this.top_side;
            int temp_right = this.right_side;
            this.top_side = this.bottom_side;
            this.bottom_side = temp_top;
            this.right_side = this.left_side;
            this.left_side = temp_right;
        }
        else if(this.rotation == 270){
            int temp_top = this.top_side;
            this.top_side = this.left_side;
            this.left_side = this.bottom_side;
            this.bottom_side = this.right_side;
            this.right_side = temp_top;
        }
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    /**
     * Checks if the tile is inserted in a valid cell
     * @param row
     * @param col
     * @return
     */
    public boolean checkPosition(int row, int col) {
        return row >= 5 && row <= 9 && col >= 4 && col <= 10
                && (row != 5 || (col != 4 && col != 5 && col != 7 && col != 9 && col != 10))
                && (row != 6 || (col != 4 && col != 10))
                && (row != 9 || col != 7);
    }


}
