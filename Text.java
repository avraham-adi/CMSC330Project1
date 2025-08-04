// Adi Avraham
// April 7th 2025
// Project 1
// CMSC 330 Advanced Programming Languages

// Class that defines a text object and also overrides the draw method to draw the text and not be a problem.

import java.awt.*;

public class Text extends Image {

    private String string;
    private int x;
    private int y;

    public Text(Color color, Point point, String str) {
        super(color);

        this.x = point.x;
        this.y = point.y;
        this.string = str;

    }

    @Override
    public void draw(Graphics graphics) {
        colorDrawing(graphics);
        graphics.drawString(string, x, y);
    }

}
