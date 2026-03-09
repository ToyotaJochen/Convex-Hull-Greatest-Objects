package com.CHGO.model;

import java.util.*;

/**
 * Diese Klasse implementiert eine Punktmenge im Kontext der Verwaltung von Ergebnissen und Eigenschaften einer
 * Punktmenge bezüglich der Anwendungsdomäne. Es werden zentrale Eigenschaften, wie konvexe Hülle, Durchmesser, größtes
 * Drei- und Viereck, sowie Anzahl der (Punkt-)Elemente erfasst und zur weiteren Verarbeitung zugänglich gemacht.
 *
 * @since Model_Refactoring
 */
public class PointSet {
    private Collection<Point> PointSet;

    public PointSet(Collection<Point> pSet){
        PointSet = pSet;
    }

    public int getNrOfPoints(){
        return PointSet.size();
    }

    public Collection<Point> getPointSet() {
        return PointSet;
    }

    public void addPoint(Point p){
        if (!(PointSet.add(p))) {
            throw new IllegalArgumentException();
        }
    }


}
