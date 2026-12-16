package models;


import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p) {
        points.add(p);
    }


    private double sideLength(int i) {
        Point a = points.get(i);
        Point b = points.get((i + 1) % points.size());
        return a.distance(b);
    }

    public double calculatePerimeter() {
        double sum = 0;
        for (int i = 0; i < points.size(); i++) {
            sum += sideLength(i);
        }
        return sum;
    }

    public double getAverageSide() {
        if (points.isEmpty()) return 0;
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            max = Math.max(max, sideLength(i));
        }
        return max;
    }
}