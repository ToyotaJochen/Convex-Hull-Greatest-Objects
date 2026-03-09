package com.CHGO.control;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import propra22.interfaces.IHullCalculator;
import com.CHGO.model.*;

/**
 * Diese Klasse implementiert das vorgeschriebene ProPra Interface {@code IHullCalculator}.
 * 
 * @since Teil1
 */

public class HullCalculator implements IHullCalculator {
	
	/**
	 * Referenz auf das Controller-Objekt, welches die Berechnungen koordiniert.
	 */
	private Controller controller = new Controller();

	/**
	 * Gibt den kompletten Namen der/des bearbeitenden Studierenden zurück.
	 */
    @Override
    public String getName() {
        return "Miles Buhr";
    }
    
    /**
     * Gibt die E-Mail der/des bearbeitenden Studierenden zurück.
     */
    @Override
    public String getEmail() {
        return "miles.buhr@studium.fernuni-hagen.de";
    }

    /**
     * Gibt die Matrikelnummer der/des bearbeitenden Studierenden zurück.
     */
    @Override
    public String getMatrNr() {
        return "";
    }

    /**
     * Entfernt alle Punkte
     */
    @Override
    public void clearPoints() {
    	controller.clear();
    }
    
    /**
     * Fügt einen Punkt mit den gegebenen Koordinaten der Punktmenge hinzu.
     */
    @Override
    public void addPoint(int i, int i1) {
    	controller.addPoint(new Point(i, i1)); 
    }
    
    /**
     * Fügt den Inhalt des Arrays der Punktmenge hinzu.
     */
    @Override
    public void addPointsFromArray(int[][] ints) {
    	int size = ints.length;
    	for(int i = 0; i < size; i++) {
    		controller.addPoint(new Point(ints[i][0], ints[i][1]));
    	}
    }

    /**
     * Fügt den Inhalt der angegebenen Datei als Punkte der Punktmenge hinzu.
     */
    @Override
    public void addPointsFromFile(String s) throws IOException {
        controller.addPointsFromFile(s);
    }

    /**
     * Gibt die konvexe Hülle der Punktmenge zurück.
     */
    @Override
    public int[][] getConvexHull() {
    	if (controller.getNrOfPoints() != 0) {
    		int[][] convexHullArray;
			ConvexHullCalculator hull = controller.getConvexHull();
			ArrayList<Point> hullPoints = hull.getPointsOfHull();
			int nrOfPoints = hullPoints.size();
			convexHullArray = new int[nrOfPoints][2];
			int index = 0;
			for (Point p : hullPoints) {
				convexHullArray[index][0] = (int) p.getX();
				convexHullArray[index][1] = (int) p.getY();
				index++;
			} 
			return convexHullArray;
		} else {
			return null;
		}
			
    }
    
    /**
     * Gibt den Durchmesser zurück, also zwei Punkte.
     */
    @Override
    public int[][] getDiameter() {
    	if (controller.getNrOfPoints() != 0) {
			int[][] diameter = new int[2][2];
			if (controller.getGreatestObjects().getDiameterEdge() != null) {
				Point a = controller.getGreatestObjects().getDiameterEdge().getFrom();
				Point b = controller.getGreatestObjects().getDiameterEdge().getTo();
				diameter[0][0] = a.getX();
				diameter[0][1] = a.getY();
				diameter[1][0] = b.getX();
				diameter[1][1] = b.getY();

			} else { // Bei einelementigen Punktmengen wird der einzige Punkt doppelt ausgegeben.
				Point p = controller.getPoints().first();
				diameter[0][0] = p.getX();
				diameter[0][1] = p.getY();
				diameter[1][0] = p.getX();
				diameter[1][1] = p.getY();
			}
			return diameter;
		} else {
			return null;
		}
    }
    
    /**
     * Gibt die Länge des Durchmessers (größter Abstand) in der Punktmenge zurück.
     */
    @Override
    public double getDiameterLength() {
        return controller.getGreatestObjects().getDiameter();
    }

    /**
     * Gibt das größte eingeschlossene Viereck zurück.
     */
    @Override
    public int[][] getQuadrangle() {
    	if(controller.getConvexHull().getPointsOfHull().size() == 0) {
    		return null;
    	} else {
    		int[][] quad = new int[4][2];
        	Quadrangle quadObj = controller.getGreatestObjects().getQuadrangle();
        	quad[0][0] = quadObj.getA().getX();
        	quad[0][1] = quadObj.getA().getY();
        	quad[1][0] = quadObj.getB().getX();
        	quad[1][1] = quadObj.getB().getY();
        	quad[2][0] = quadObj.getC().getX();
        	quad[2][1] = quadObj.getC().getY();
        	quad[3][0] = quadObj.getD().getX();
        	quad[3][1] = quadObj.getD().getY();
        	return quad;
    	}
    }

    /**
     * Gibt die Fläche des größten Vierecks zurück.
     */
    @Override
    public double getQuadrangleArea() {
    	return controller.getGreatestObjects().getQuadrangleArea();
    }

    /**
     * Gibt das größte eingeschlossene Dreieck zurück.
     */
    @Override
    public int[][] getTriangle() {
		if(controller.getConvexHull().getPointsOfHull().size() == 0) {
			return null;
		} else {
			Triangle triangle = controller.getGreatestObjects().getTriangle();
			int[][] triangleArray = new int[3][2];
			triangleArray[0][0] = triangle.getA().getX();
			triangleArray[0][1] = triangle.getA().getY();
			triangleArray[1][0] = triangle.getB().getX();
			triangleArray[1][1] = triangle.getB().getY();
			triangleArray[2][0] = triangle.getC().getX();
			triangleArray[2][1] = triangle.getC().getY();
			return triangleArray;

		}
    }
    
    /**
     * Gibt die Fläche des größten Dreiecks zurück.
     */
    @Override
    public double getTriangleArea() {
        return controller.getGreatestObjects().getTriangleArea();
    }
    

}
