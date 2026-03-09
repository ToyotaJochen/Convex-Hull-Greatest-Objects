package com.CHGO.control;


import java.util.TreeSet;

import com.CHGO.model.ConvexHullCalculator;
import com.CHGO.model.GreatestObjectsCalculator;
import com.CHGO.model.Point;

/**
 * Diese Klasse implementiert ein Abbild eines aktuellen Programmzustands.
 * Als Programmzustand wird die Kombination aus der aktuellen Punktmenge, der konvexen Hülle,
 * des Durchmessers und des maximalen Vierecks dieser aktuellen Punktmenge, verstanden.
 * Mithilfe dieser Programmzustände wird die undo/redo Funktion so umgesetzt, dass
 * nach einem undo/redo ein, bereits zu einem früheren Zeitpunkt bereits berechneter Programmzustand,
 * nicht erneut berechnet werden muss.
 * 
 * @since Teil2
 */
public class PointSetConfig {
	
	/**
	 * Aktuelle Punktmenge des gesicherten Programmzustandes.
	 */
	private TreeSet<Point> pointSet;

	/**
	 * Das zu {@code pointSet} zugehörige ConvexHullCalculator-Objekt,
	 * welches die Informationen bezüglich des Konturpolygons und der konvexen Hülle der Punktmenge
	 * beinhaltet.
	 */
	private ConvexHullCalculator convexHull;
	
	/**
	 * Das zu {@code pointSet} zugehörige GreatestObjectsCalculator-Objekt,
	 * welches die Informationen bezüglich des Durchmessers und des größten Vierecks der Punktmenge
	 * beinhaltet.
	 */
	private GreatestObjectsCalculator greatestObjects;	
	
	/**
	 * Konstruktor zum initialisieren eines {@code PointSetConfig}-Objektes,
	 * welches den durch die Parameter kodierten Programmzustand abbildet.
	 * 
	 * @param pointSet Punktmenge
	 * @param convexHull konvexe Hülle
	 * @param greatestObjects Durchmesser, Viereck
	 */
	public PointSetConfig(TreeSet<Point> pointSet, ConvexHullCalculator convexHull, GreatestObjectsCalculator greatestObjects) {
		this.pointSet = pointSet;
		this.convexHull = convexHull;
		this.greatestObjects = greatestObjects;
	}

	/**
	 * Gettermethode für die Punktmenge des Programmzustands.
	 * Wird beim Neuzeichnen nach einem Undo/Redo für die 
	 * Zeichenffläche benötigt.
	 * 
	 * @return Punktmenge des Programmzustands
	 */
	public TreeSet<Point> getPointSet() {
		return pointSet;
	}

	/**
	 * Gettermethode für das ConvexHullCalculator-Objekt des gespeicherten 
	 * Programmzustands. Wird beim Neuzeichnen der konvexen Hülle nach einem 
	 * Undo/Redo für die Zeichenffläche benötigt.
	 * 
	 * @return Datenobjekt der konvexen Hülle des Programmzustandes
	 */
	public ConvexHullCalculator getConvexHull() {
		return convexHull;
	}

	/**
	 * Gettermethode für das GreatestObjectsCalculator-Objekts des gespeicherten 
	 * Programmzustands. Wird beim Neuzeichnen des Durchmessers bzw. Vierecks nach
	 * einem Undo/Redo für die Zeichenffläche benötigt.
	 * 
	 * @return Datenobjekt des Durchmessers/Vierecks des Programmzustandes
	 */
	public GreatestObjectsCalculator getGreatestObjects() {
		return greatestObjects;
	}

}
