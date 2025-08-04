// Adi Avraham
// April 7th 2025
// Project 1
// CMSC 330 Advanced Programming Languages

// Class that defines a solid isosceles triangle

import java.awt.*;

class IsoscelesTriangle extends SolidPolygon {

    public IsoscelesTriangle(Color color, Point topMost, int height, int width) {
        super(color, 3);
        int[] x_points = { topMost.x, topMost.x - width / 2, topMost.x + width / 2 };
        int[] y_points = { topMost.y, topMost.y + height, topMost.y + height };
        createPolygon(x_points, y_points);
    }
}
