package com.CHGO.model;

import java.util.ArrayList;
import java.util.TreeSet;


/**
 * Diese Klasse implementiert ein Polygon. Genauer wird aus einer Punktmenge
 * ein Konturpolygon konstruiert. Dieses dient als Basis für die Berechnung der
 * konvexen Hülle. 
 * Ein (Kontur-)Polygon besteht aus vier einzelnen Konturen: Oben Links ({@code topLeft}), 
 * Unten Links ({@code leftBottom}), Unten Rechts ({@code bottomRight}) und 
 * Oben Rechts ({@code rightTop}). Die Bezeichnungen Links und Rechts orientieren 
 * sich an aufsteigenden X Koordinaten, Oben und Unten dementsprechend an 
 * aufsteigenden Y Koordinaten.
 * 
 * @since Teil1
 */
public class ContourPolygon {
	
	/**
	 * Die lexikografisch sortierte Punktmenge, aus der das Konturpolygon,
	 * und später die konvexe Hülle, Durchmesser und maximales Viereck berechnet werden.
	 */
	protected TreeSet<Point> pointSet;
	
	/**
	 * Der Punkt mit maximaler Y Koordinate.
	 */
	protected Point top;
	
	/**
	 * Der Punkt mit minimaler X Koordinate.
	 */
	protected Point left;
	
	/**
	 * Der Punkt mit minimaler Y Koordinate.
	 */
	protected Point bottom;
	
	/**
	 * Der Punkt mit maximaler X Koordinate.
	 */
	protected Point right;

	/**
	 * Die Punkte der oberen, linken Kontur. Um die Umlaufreihenfolge in den späteren 
	 * Berechungen gegen den Uhrziegersinn zu orientieren, sind die Punkte dieser Kontur
	 * genau entgegengesetzt der lexikographischen Ordnung sortiert.
	 */
	protected TreeSet<Point>  topLeft = new TreeSet<>(new PointComparator().reversed());
	
	/**
	 * Die Punkte der unteren, linken Kontur. Sortiert nach der lexikographischen Ordnung. 
	 */
	protected TreeSet<Point>  leftBottom = new TreeSet<>(new PointComparator());
	
	/**
	 * Die Punkte der unteren, rechten Kontur. Sortiert nach der lexikographischen Ordnung. 
	 */
	protected TreeSet<Point>  bottomRight = new TreeSet<>(new PointComparator());
	
	/**
	 * Die Punkte der oberen, rechten Kontur. Um die Umlaufreihenfolge in den späteren 
	 * Berechungen gegen den Uhrziegersinn zu orientieren, sind die Punkte dieser Kontur
	 * genau entgegengesetzt der lexikographischen Ordnung sortiert.
	 */
	protected TreeSet<Point>  rightTop = new TreeSet<>(new PointComparator().reversed());

	/**
	 * Konstruktor. Aus der übergebenen Punktmenge wird später das Konturpolygon
	 * konstruiert.
	 * 
	 * @param pointSet {@code TreeSet<Point>} lex. sortierte Punktmenge, aus der das Konturpolygon konstruiert wird
	 */
	public ContourPolygon(TreeSet<Point> pointSet) {
		this.pointSet = pointSet;
	}
	
	/**
	 * Diese Methode implementiert den Algorithmus zur Konstruktion des Konturpolygons.
	 * Die Punkte des Konturpolygons werden nach und nach den einzelnen Konturen hinzugefügt.
	 */
	public void calcContour() {
        // Sweep von links nach rechts:
		
		//Zu Beginn gilt: Left = Top = Bottom
        this.left = pointSet.first(); 
        this.top = left;
        this.bottom = left;
        
        topLeft.add(left);
        leftBottom.add(left);
        
        Point MaxYSoFar = left;
        Point MinYSoFar = left;
        
        // Sweep
        for (Point p: pointSet) {
            if(p.getY() > MaxYSoFar.getY()){
            	topLeft.add(p);
            	MaxYSoFar = p;
                top = p; 
            } else if (p.getY() < MinYSoFar.getY()) {
                leftBottom.add(p);
            	MinYSoFar = p;
                bottom = p;
            }
        }
        // Sweep von rechts nach links:
        TreeSet<Point> reversedPointSet = (TreeSet<Point>) pointSet.descendingSet();
        this.right = reversedPointSet.first();
        
        // Initialisierung des Sweeps auf dem Punkt mit maximaler X Koordinate:
        MaxYSoFar = right;
        MinYSoFar = right;
        
        rightTop.add(right);
        bottomRight.add(right);

        // Sweep
        for (Point p: reversedPointSet) {
        	if (p.getY() > MaxYSoFar.getY()){
        		rightTop.add(p);
        		MaxYSoFar = p;
        	} else if (p.getY() < MinYSoFar.getY()) {
        		bottomRight.add(p);
        		MinYSoFar = p;
        	}
        }
        //Schließen der linken und rechten Kontur
        rightTop.add(top);
        bottomRight.add(bottom);
    }
	
	/**
	 * Liefert eine, in Umlaufreihenfolge (gegen den Uhrzeigersinn)
	 * sortierte Liste aller Kanten des (Kontur-)Polygons.
	 * Dient der GUI zum Zeichnen des Polygons.
	 * 
	 * @return {@code LinkedList<Edge>} Liste der gegen den Uhrzeigersinn sortierten Kanten des Polygons
	 */
	public ArrayList<Edge> getEdgesOfPolygon(){
		ArrayList<Edge> edges = new ArrayList<>();
		Point[] topLeftPoints = (Point[]) topLeft.toArray(new Point[1]);
		Point[] leftBottomPoints =  (Point[]) leftBottom.toArray(new Point[1]);
		Point[] bottomRightPoints =  (Point[]) bottomRight.toArray(new Point[1]);
		Point[] rightTopPoints =  (Point[]) rightTop.toArray(new Point[1]);
		
		for(int i = 0; i < topLeftPoints.length - 1; i++) {
			edges.add(new Edge(topLeftPoints[i], topLeftPoints[i +1]));
		}
		for(int i = 0; i < leftBottomPoints.length - 1; i++) {
			edges.add(new Edge(leftBottomPoints[i], leftBottomPoints[i +1]));
		}
		for(int i = 0; i < bottomRightPoints.length - 1; i++) {
			edges.add(new Edge(bottomRightPoints[i], bottomRightPoints[i +1]));
		}
		for(int i = 0; i < rightTopPoints.length - 1; i++) {
			edges.add(new Edge(rightTopPoints[i], rightTopPoints[i +1]));
		}
		return edges;
	}
	
	
	
}
