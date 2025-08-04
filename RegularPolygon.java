// Adi Avraham
// April 7th 2025
// Project 1
// CMSC 330 Advanced Programming Languages

// Given the number of sides, the radius, and the center point, this class creates a regular polygon with equally-ish spaced points

import java.awt.*;

public class RegularPolygon extends SolidPolygon {

    public RegularPolygon(Color color, Point point, int radius, int sides) {
        super(color, sides);
        int[] x_points = new int[sides];
        int[] y_points = new int[sides];
        double angle = 2 * Math.PI / sides;
        for (int i = 0; i < sides; i++) {
            x_points[i] = (int) (point.x + radius * Math.cos(i * angle));
            y_points[i] = (int) (point.y + radius * Math.sin(i * angle));
        }
        createPolygon(x_points, y_points);
    }

}
