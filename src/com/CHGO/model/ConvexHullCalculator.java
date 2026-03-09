package com.CHGO.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/**
 * Diese Klasse modelliert die konvexe Hülle einer Punktmenge und erweitert die Klasse ConturPolygon
 * um die Möglichkeit einer Bereinigung der einzelnen Konturen (Schritt 2 des Algorithmus der konvexen Hülle).
 * 
 * 
 * @since Teil1
 */
public class ConvexHullCalculator extends ContourPolygon {
	
	/**
	 * Liste der Kanten des Konturpolygons. 
	 */
	private ArrayList<Edge> contourEdges;
	
	/**
	 * Die in Umlaufreihenfolge geordnete Liste der Punkte der konvexen Hülle.
	 * Dient später als Eingabe für den Durchmesser/Vierecks Algorithmus und
	 * wird zum Zeichnen in der GUI benötigt.
	 */
	private ArrayList<Point> pointsOfHull;
	
	/**
	 * Liste der Kanten der konvexen Hülle.
	 * Wird zum Zeichnen in der GUI benötigt.
	 */
	private ArrayList<Edge> hullEdges;
	
	/**
	 * Konstruktor zur Initialisierung eines ConvexHullCalculator Objekts. Als Parameter wird die 
	 * lexikograpshisch sortierte Punktmenge, zu der die konvexe Hülle berechnet werden soll, 
	 * übergeben.
	 * 
	 * @param pointSet {@code TreeSet<Point>} Eingabe (Punktmenge) des Algorithmus zur Berechnung der konvexen Hülle
	 */
	public ConvexHullCalculator(TreeSet<Point> pointSet) {
		super(pointSet);
	}
	
	/**
	 * Gettermethode für die Kanten des Konturpolygons.
	 * Dient der GUI zum Zeichnen.
	 * 
	 * @return {@code ArrayList<Edge>} Liste der Kanten des Konturpolygons
	 */
	public ArrayList<Edge> getContourEdges(){
		return contourEdges;
	}
	
	/**
	 * Gettermethode für die Kanten der konvexen Hülle.
	 * Dient der GUI zum Zeichnen.
	 * 
	 * @return {@code ArrayList<Edge>} Liste der Kanten der konvexen Hülle
	 */
	public ArrayList<Edge> getEdgesOfHull(){
		return hullEdges;
	}
	
	/**
	 * Gettermethode für die Punkte der konvexen Hülle.
	 * Dient der GUI zum Zeichnen.
	 * 
	 * @return {@code ArrayList<Point>} Liste der Punkte der konvexen Hülle
	 */
	public ArrayList<Point> getPointsOfHull(){
		return pointsOfHull;
	}
	
	/**
	 * Diese Methode stößt die Berechnung der konvexen Hülle an.
	 * Die Kapselung der Berechnung der Hülle sichert zu, dass
	 * immer zunächst das Konturpolygon einer Punktmenge berechnet wird,
	 * bevor die Konturen des Konturpolygons bereinigt werden.
	 * 
	 * Neben den Punkten des Konturpolygons, bzw. der konvexen Hülle
	 * werden auch die Kanten des Konturpolygons und der konvexen
	 * Hülle für die Anzeige in der GUI berechnet und gespeichert.
	 * 
	 */
	public void calcConHull() {
		calcContour();
		contourEdges = getEdgesOfPolygon();
		cleanContours();
		hullEdges = getEdgesOfPolygon();
	}
	
	/**
	 * Diese Methode koordiniert die Bereinigung der einzelnen Konturen des Konturpolygons.
	 * Dazu wird zunächst geprüft, ob eine Kontur mehr als Punkte 2 besitzt,
	 * andernfalls muss diese nicht bereinigt werden.
	 */
	private void cleanContours() {
		 // Besteht eine Kontur aus maximal 2 Punkten, so ist eine Bereinigung der Kontur 
		 // nicht erforderlich.
		if(topLeft.size() > 2) {
			cleanContour(topLeft);
		}
		if(leftBottom.size() > 2) {
			cleanContour(leftBottom);
		}
		if(bottomRight.size() > 2) {
			cleanContour(bottomRight);
		}
		if(rightTop.size() > 2) {
			cleanContour(rightTop);
		}
		// Die Konturen enthalten i.d.R. noch gemeinsame Punkte (L,B,R, und T),
		// daher wird für die spaetere Wieterverarbeitung
		// aus den einzelnen Konturen eine duplikatfreie Liste konstruiert.
		deleteDuplicates();
		
	}
	
	/**
	 * Diese Methode bereinigt die übergebene Kontur (Schritt 2 des Algorithmus der konvexen Hülle) 
	 * und stellt anschließend sicher, dass auf der Kontur niemals mehr als 2 Punkte kollinear sind. 
	 * Dies sichert die eindeutige Bestimmung der konvexen Hülle zu.
	 * 
	 * @param contour {@code TreeSet<Point>}  in Umlaufreihenfolge sortierte Menge der Punkte der zu bereinigenden Kontur
	 */
	private void cleanContour(TreeSet<Point> contour) {
		ArrayList<Point> contourArrayList = new ArrayList<>(contour);
		
	    if(contourArrayList.size() == 3) { // Fallabfrage für kleine Konturen mit 3 Punkten
	        if(signedTriangleFormula(contourArrayList.get(0), contourArrayList.get(1), contourArrayList.get(2)) < 0) {
	            contour.remove(contourArrayList.get(1));
	        }
	    } else { //Kontur besteht aus mehr als 3 Punkten:
	        int index = 0;
	        int backIndex = 0;
	        Point a;
	        Point b;
	        Point c;

	        while(index < contourArrayList.size() - 2) { 
	            a = contourArrayList.get(index);
	            b = contourArrayList.get(index + 1);
	            c = contourArrayList.get(index + 2);

	            if (signedTriangleFormula(a, b, c) < 0) { // b ist innenliegender Punkt und wird entfernt
	            	 if(index >= 1){
	 	                backIndex = index - 1;
	 	            } else {
	 	            	backIndex = 0;
	 	            }
					while (signedTriangleFormula(a, b, c) < 0 & backIndex >= 0) { // Rücklauf auf der Kontur
						contourArrayList.remove(b);
						a = contourArrayList.get(backIndex);
						b = contourArrayList.get(backIndex + 1);
						backIndex--;
						index = backIndex;
					} 
				}
				index++;
	        }
	    }
	    // alle bereinigten Punkte aus der Konturmenge entfernen
		contour.retainAll(contourArrayList);
		
		// Kollineare Punkte aus der KOntur entfernen
		deleteCollinearPoints(contour); 
	}
		
	/**
	 * Diese Methode implementiert die vorzeichenbehaftete Formel für die Dreicksfläche.
	 * Diese wird zum Bereinigen der Konturen benötigt.
	 * 
	 * @param a {@code Point}
	 * @param b {@code Point}
	 * @param c {@code Point}
	 * @return {@code long} {@code <} 0, wenn c rechts der Gerade durch a undb liegt, {@code >} o,
	 * wenn c links der Geraden durch a und b liegt und 0, wenn a,b und c kollinear sind.
	 */
	private long signedTriangleFormula(Point a, Point b, Point c){
		long dfv = (long) ((long) a.getX() * (long) b.distanceY(c)) + (long) ((long) b.getX() * (long) c.distanceY(a)) + (long) ((long) c.getX() * (long) a.distanceY(b));
		return dfv;
	}
	
	/**
	 * Diese Methode löscht alle kollinearen Punkte aus der übergebenen Kontur.
	 * 
	 * @param contour {@code TreeSet<Point>} Kontur, welche auf kollineare Punkte geprüft werden soll
	 */
	private void deleteCollinearPoints(TreeSet<Point> contour) {
		ArrayList<Point> contourList = new ArrayList<>(contour);
		
        for(int index = 1; index <= contourList.size() - 2; index++){
            if(signedTriangleFormula(contourList.get(index - 1), contourList.get(index), contourList.get(index + 1)) == 0){
            	contourList.get(index);
            	contour.remove(contourList.get(index));
            }
        }
	}
	
	/**
	 * Die bereinigten Konturen enthalten i.d.R noch gemeinsame Punkte (Left, Bottom, Right, und Top),
	 * daher wird aus den einzelnen Konturen eine duplikatfreie Menge konstruiert,
	 * welche alle Punkte der Konvexen Hülle enthält. Anschliessend werden die Punkte
	 * der konvexen Hülle als ArrayList zur weiteren Verarbeitung gesichert.
	 */
	private void deleteDuplicates(){
		LinkedHashSet<Point> hullPointsSet = new LinkedHashSet<>(topLeft);
		hullPointsSet.addAll(leftBottom);
		hullPointsSet.addAll(bottomRight);
		hullPointsSet.addAll(rightTop);
		pointsOfHull = new ArrayList<>(hullPointsSet);
	}
	
	
}
