// Adi Avraham
// April 7th 2025
// Project 1
// CMSC 330 Advanced Programming Languages

// Class that defines all solid polygons

import java.awt.*;

class SolidPolygon extends Polygon_ {

    public SolidPolygon(Color color, int vertexCount) {
        super(color, vertexCount);
    }

    @Override
    public void drawPolygon(Graphics graphics, Polygon polygon) {
        graphics.fillPolygon(polygon);
        graphics.drawPolygon(polygon);
    }
}
