package com.CHGO.model;

import java.util.ArrayList;
import java.util.ListIterator;

/**
 * <p>Diese Klasse implementiert einen speziellen Iterator, welcher endlos auf einer
 * Datenstruktur für {@code Point}-Objekte vor oder zurück iteriert. Dafür behandelt 
 * dieser Iterator die übergebene Punktmenge, als wäre diese wie ein Ring verkettet.
 * 
 * <p>Dieser Iterator wird für die Algorithmen zur Berechnung des Durchmessers und des 
 * größten Vierecks benötigt, um flexibel die Antipoden zu durchlaufen.
 * 
 * @since Teil2
 * @param <T> extends Point
 */
public class InfinityIterator<T extends Point> {
	
	/**
	 * Die Datenstruktur, über welche endlos iteriert wird. Der Parameter T ist Subklasse von {@code Point}.
	 */
	private ArrayList<T> points;
	
	/**
	 * ListIterator
	 */
	private ListIterator<T> iterator;
	
	/**
	 * Der Konstruktor initialisiert einen InfinityIterator, an der Stelle, an der der mit {@code start}
	 * übergebene Punkt in der Datenstruktur liegt.
	 * 
	 * @param points {@code ArrayList<Point>} Punktmenge
	 * @param start {@code start} Das Pointelement, auf das der Iterator initial zeigt.
	 */
	public InfinityIterator(ArrayList<T> points, Point start) {
		this.points = points;
		iterator = points.listIterator(points.indexOf(start));
	}
	
	/**
	 * Diese Methode gibt das nächste Element in der Punktmenge zurück. Gibt es kein Solches, dann
	 * wird ein neuer ListIterator am Anfang der Liste initialisiert und das erste Element wird zurückgegeben.
	 *  
	 * @return {@code Point} nachfolgender Punkt
	 */
	public Point getNext() {
		if(iterator.hasNext()) {
			return iterator.next();
		} else {
			iterator = points.listIterator();
			return iterator.next();
		}
	}
	
	/**
	 * Diese Methode setzt, unter Beibehaltung der "Ring"-Invariante der Antipoden,
	 * den Iterator um eine Position zurück.
	 * 
	 */
	public void setPrev() {
		if(iterator.hasPrevious()) {
			iterator.previous();
		} else {
			iterator = points.listIterator(points.indexOf(points.get(points.size() - 1)));
			iterator.previous();
		}
	}


}
