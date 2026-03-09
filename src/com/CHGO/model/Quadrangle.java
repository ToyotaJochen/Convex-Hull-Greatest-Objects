package com.CHGO.model;

import java.util.ArrayList;

/**
 * Diese Klasse implementiert ein Viereck, welches durch die Punkte a,b,c und d gegeben ist. 
 * Das maximale Viereck wird zwecks Zeichnen in der GUI und als Ergebnis für das Testinterface
 * als {@code Quadrangle}-Objekt kodiert.
 * @since Teil2
 */
public class Quadrangle {
	
	/**
	 * Eckpunkt a des Vierecks.
	 */
	private Point a;
	
	/**
	 * Eckpunkt b des Vierecks.
	 */
	private Point b;
	
	/**
	 * Eckpunkt c des Vierecks.
	 */
	private Point c;
	
	/**
	 * Eckpunkt d des Vierecks.
	 */
	private Point d;

	/**
	 * Konstruktor, initialisiert ein Viereck aus den Punkten a, b, c und d.
	 * 
	 * @param a {@code Point} 
	 * @param b {@code Point} 
	 * @param c {@code Point} 
	 * @param d {@code Point} 
	 */
	public Quadrangle(Point a, Point b, Point c, Point d) {
		this.a = a;
		this.b = b;
		this.c = c;
		this.d = d;
	}

	/**
	 * Gettermethode für den Punkt a des Vierecks.
	 * 
	 * @return a {@code Point} 
	 */
	public Point getA() {
		return a;
	}

	/**
	 * Gettermethode für den Punkt b des Vierecks.
	 * 
	 * @return b {@code Point} 
	 */
	public Point getB() {
		return b;
	}

	/**
	 * Gettermethode für den Punkt c des Vierecks.
	 * 
	 * @return c {@code Point} 
	 */
	public Point getC() {
		return c;
	}

	/**
	 * Gettermethode für den Punkt d des Vierecks.
	 * 
	 * @return d {@code Point} 
	 */
	public Point getD() {
		return d;
	}
	
	/**
	 * Die Methode gibt eine ArrayList mit allen Punkten des Vierecks zurück.
	 * Dies wird benötigt, damit die Punkte des Vierecks beim Zeichnen im DrawPanel
	 * farblich hervorgehoben werden können.
	 * 
	 * @return Liste der Punkte des Vierecks
	 */
	public ArrayList<Point> getPointsOfQuadrangle(){
		ArrayList<Point> points = new ArrayList<>();
		points.add(a);
		points.add(b);
		points.add(c);
		points.add(d);
		return points;
	}
	

}
