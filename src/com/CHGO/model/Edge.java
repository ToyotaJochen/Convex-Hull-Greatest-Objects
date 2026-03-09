package com.CHGO.model;

/**
 * Diese Klasse modelliert die Kanten eines Polygons. Eine Kante besteht aus einem
 * Start- und einem Endpunkt. Kanten werden insb. für die Zeichnung der Polygone in der GUI
 * ({@code DrawPanel})benötigt. Ausserdem wird der Durchmesser in Form einer Kante gesichert bzw. kodiert.
 * 
 * @since Teil1
 *
 */
public class Edge {
	
	/**
	 * Der Startpunkt der Kante.
	 */
	private Point from;
	
	/**
	 * Der Endpunkt der Kante.
	 */
	private Point to;
	
	/**
	 * Konstruktor zur Initialsierung eines Edge-Objektes mit Starpunkt from und
	 * Zielpunkt to.
	 * 
	 * @param from {@code Point} Startpunkt
	 * @param to {@code Point} Endpunkt
	 */
	public Edge(Point from, Point to) {
		this.from = from;
		this.to = to;
	}
	
	/**
	 * Gettermethode für den Startpunkt einer Kante.
	 * 
	 * @return {@code Point} Startpunkt
	 */
	public Point getFrom() {
		return this.from;
	}
	
	/**
	 * Gettermethode für den Endpunkt einer Kante.
	 * 
	 * @return {@code Point} Endpunkt
	 */
	public Point getTo() {
		return this.to;
	}
	

}
