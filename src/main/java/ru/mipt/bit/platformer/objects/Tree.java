package ru.mipt.bit.platformer.objects;

import com.badlogic.gdx.math.GridPoint2;

/**
 * Domain слой: неподвижное препятствие на поле.
 */
public class Tree extends FieldObject {
    public Tree(GridPoint2 coordinates) {
        super(coordinates);
    }
}
