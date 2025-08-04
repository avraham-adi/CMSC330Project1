// Adi Avraham
// April 7th 2025
// Project 1
// CMSC 330 Advanced Programming Languages

// Class that defines a solid parallelogram object and creates the necessary arrays to get the x and y points in and dusted

import java.awt.*;

class Parallelogram extends SolidPolygon {

    public Parallelogram(Color color, Point upperLeft, Point lowerRight, int offset) {
        super(color, 4);
        // upper left, lower left, lower right, upper right
        int[] x_points = { upperLeft.x, upperLeft.x - offset, lowerRight.x, lowerRight.x + offset };
        int[] y_points = { upperLeft.y, lowerRight.y, lowerRight.y, upperLeft.y };

        createPolygon(x_points, y_points);
    }
}
