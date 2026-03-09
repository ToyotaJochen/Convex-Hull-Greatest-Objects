package com.CHGO.model;

import java.util.ArrayList;

public class Triangle {
    /**
     * Eckpunkt a des Dreiecks.
     */
    private Point a;

    /**
     * Eckpunkt b des Dreiecks.
     */
    private Point b;

    /**
     * Eckpunkt c des Dreiecks.
     */
    private Point c;

    /**
     * Konstruktor, initialisiert ein Dreieck aus den Punkten a, b, c.
     *
     * @param a {@code Point}
     * @param b {@code Point}
     * @param c {@code Point}
     */
    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    /**
     * Gettermethode für den Punkt a des Dreiecks.
     *
     * @return a {@code Point}
     */
    public Point getA() {
        return a;
    }

    /**
     * Gettermethode für den Punkt b des Dreiecks.
     *
     * @return b {@code Point}
     */
    public Point getB() {
        return b;
    }

    /**
     * Gettermethode für den Punkt c des Dreiecks.
     *
     * @return c {@code Point}
     */
    public Point getC() {
        return c;
    }

    /**
     * Die Methode gibt eine ArrayList mit allen Punkten des Dreiecks zurück.
     * Dies wird benötigt, damit die Punkte des Dreiecks beim Zeichnen im DrawPanel
     * farblich hervorgehoben werden können.
     *
     * @return Liste der Punkte des Dreiecks
     */
    public ArrayList<Point> getPointsOfTriangle(){
        ArrayList<Point> points = new ArrayList<>();
        points.add(a);
        points.add(b);
        points.add(c);
        return points;
    }

    public void printTriangle(){
        System.out.println(this.a.toString());
        System.out.println(this.b.toString());
        System.out.println(this.c.toString());
    }
}
