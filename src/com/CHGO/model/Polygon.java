package com.CHGO.model;

public class Polygon {
    private Point[] nodes;
    public Polygon(int n) {
        nodes = new Point[n];
    }
    public Polygon(Point[] points) {
        nodes = points;
    }



}
