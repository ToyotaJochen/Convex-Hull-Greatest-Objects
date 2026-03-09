package com.CHGO.model;

import java.util.Comparator;

/**
 * Diese Klasse implementiert einen {@code Comparator} für {@code Point}-Objekte, der die lexikographische Ordung der Punkte definiert
 * (aufsteigend nach x-Koordinaten, bzw. bei Gleichheit der x-Koordinaten nach aufsteigenden y-Koordinaten). Diese Ordnung wird zur
 * Konstruktion des Konturpolygons ({@code ContourPolygon.calcContour()}) benötigt. Ausserdem stellt die {@code Comparator}-Schnittstelle
 * mit {@code Comparator.reveresed()} eine Methode zu Verfügung, welche die lexikographische Ordnung umkehrt.
 * Im Kontext des Programms wird diese Funktion benötigt, um die die Umlaufreihenfolge der Punkte des Konturpolygons und später der konvexen Hülle
 * in Umlaufrichtung gegen den Uhrzeigersinn zu sortieren.
 * 
 * @since Teil1
 */
public class PointComparator implements Comparator<Point> {
	
	/**
	 * Diese Methode prüft, ob nach lexikographischer Ordnung a > b, b > a oder a = b gilt.
	 * 
	 * @param  a, b {@code Point} Die zwei zu vergleichenden Punkte
	 * @return {@code int} 1, wenn a größer b, 0 wenn a = b und -1 wenn a kleiner b
	 */
	@Override
    public int compare(Point a, Point b) {
        if(a.getX() < b.getX()) { // a ist kleiner b
            return -1;
        } else if(a.getX() > b.getX()) { // a ist größer b
            return 1;
        } else if(a.getX() == b.getX()) { // a und b besitzen die gleiche X-Koordinate
            if (a.getY() < b.getY()) { // a.y ist kleiner b.y --> a kleiner b
                return -1;
            } else if(a.getY() > b.getY()) { // a.y > b.y --> a > b
                return 1;
            } 
        } 
       return 0; // a.x = b.x & a.y = b.y --> a = b
    }
	
	/**
	 * Bei der Bereinung des Konturpolygons werden die Punkte der einzelnen Konturen
	 * gegen den Uhrzeigersinn abgelaufen (Top -> Left -> Bottom -> Right -> Top). Dazu
	 * müssen die Punkte der Konturen RightToTop und TopToLeft genau entegegengesetzt sortiert werden.
	 * Dies wird realisiert, indem der Datenstruktur, die diese Konturen enthalten, ein
	 * Comparator übergeben wird, der die in compare() definierte Ordnung umkehrt.
	 * 
	 * @return {@code Comparator}  Ein invertierter PointComparator (absteigende x Koordinaten)
	 */
	@Override
    public Comparator<Point> reversed() {
        return Comparator.super.reversed();
    }
	
	
}
