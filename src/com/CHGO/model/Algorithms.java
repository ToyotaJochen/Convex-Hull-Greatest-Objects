package com.CHGO.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Algorithms {

	TreeSet<Point> pointSet;

	public Algorithms(TreeSet<Point> pSet){
		pointSet = pSet;
	}

	public Polygon convexHull(){
		Point top;
		Point bottom;
		Point left;
		Point right;
		TreeSet<Point> topLeft = new TreeSet<>(new PointComparator().reversed());
		TreeSet<Point>  leftBottom = new TreeSet<>(new PointComparator());
		TreeSet<Point>  bottomRight = new TreeSet<>(new PointComparator());
		TreeSet<Point>  rightTop = new TreeSet<>(new PointComparator().reversed());

		//########################-Berechnung des Konturpolygons-###################################################
		// Sweep von links nach rechts (zu Beginn gilt: Left = Top = Bottom):
        left = pointSet.first(); //Initialisierung auf dem Punkt mit minimaler X-Koordinate.
        top = left;
        bottom = left;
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
        right = reversedPointSet.first(); // Initialisierung des Sweeps auf dem Punkt mit maximaler X Koordinate.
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

		//Duplikatfreie Menge der Punkte des Konturpolygons in Umlaufreihenfolge erstellen:
		LinkedHashSet<Point> hullPointsSet = new LinkedHashSet<>(topLeft);
		hullPointsSet.addAll(leftBottom);
		hullPointsSet.addAll(bottomRight);
		hullPointsSet.addAll(rightTop);

		// zur weiteren Verarbeitung wird eine ArrayList verwendet.
		ArrayList<Point> contourArrayList = new ArrayList<>(hullPointsSet);

		//#######################-Berechnung der konvexen Hülle-#####################################################

	    if(contourArrayList.size() == 3) { // Fallabfrage für kleine Konturen mit 3 Punkten
	        if(signedTriangleFormula(contourArrayList.get(0), contourArrayList.get(1), contourArrayList.get(2)) < 0) {
	            contourArrayList.remove(contourArrayList.get(1));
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
		contourArrayList.retainAll(contourArrayList);

		// Kollineare Punkte aus der KOntur entfernen
		deleteCollinearPoints(contourArrayList);

		return null;
	}


	/**
	 * Diese Methode löscht alle kollinearen Punkte aus der übergebenen Kontur.
	 *
	 * @param contour {@code TreeSet<Point>} Kontur, welche auf kollineare Punkte geprüft werden soll
	 */
	private void deleteCollinearPoints(ArrayList<Point> contour) {
        for(int index = 1; index <= contour.size() - 2; index++){
            if(signedTriangleFormula(contour.get(index - 1), contour.get(index), contour.get(index + 1)) == 0){
            	contour.get(index);
            	contour.remove(contour.get(index));
            }
        }
	}


    /**
	 * Diese Methode implementiert die vorzeichenbehaftete Formel für die Dreicksfläche.
	 * Diese wird zum Bereinigen der Konturen benötigt.
	 *
	 * @return {@code long} {@code <} 0, wenn c rechts der Gerade durch a undb liegt, {@code >} o,
	 * wenn c links der Geraden durch a und b liegt und 0, wenn a,b und c kollinear sind.
	 */
	private long signedTriangleFormula(Point a, Point b, Point c){
		long dfv = (long) ((long) a.getX() * (long) b.distanceY(c)) + (long) ((long) b.getX() * (long) c.distanceY(a)) + (long) ((long) c.getX() * (long) a.distanceY(b));
		return dfv;
	}


}
