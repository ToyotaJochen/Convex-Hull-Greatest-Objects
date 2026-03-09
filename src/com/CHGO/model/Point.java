package com.CHGO.model;

import java.util.Objects;

/**
 * Diese Klasse modelliert Punkte in der zweidimensionalen Ebene. Später stellt eine
 * Menge von {@code Point}-Objekten die Eingabe für die Berechnung der konvexen Hülle dar. 
 * 
 * @since Teil1
 */
public class Point {

	/**
	 * Ganzzahl x Koordinate
	 */
	private final int x;
	
	/**
	 * Ganzzahl y Koordinate
	 */
    private final int y;

    /**
     * Konstruktor. Initialisert ein {@code Point} Objekt mit den Koordinaten (x,y),
     * wobei {@code x}, {@code y} ganze Zahlen sind.
     * 
     * @param x Koordinate 
     * @param y Koordinate
     */
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
   
    /**
     * Gettermethode für die x Koordinate.
     * 
     * @return x Koordinate
     */
    public int getX(){
        return this.x;
    }
    
    /**
     * Gettermethode für die y Koordinate. 
     * 
     * @return y Koordinate
     */
    public int getY(){
        return this.y;
    }

    /**
     * Liefert eine Stringrepräsentation des Punktes.
     * 
     * @return {@code String (x y)} 
     */
    public String toString(){
        return  "(" + String.valueOf(x) + ")  (" + String.valueOf(y) + ")";
    }
    
    /**
     * Diese Methode liefert einen Punkt, dessen Koordinaten aus den Summen
     * der x, bzw. y Koordinaten von {@code this} und dem als Parameter übergebenem
     * Punkt bestehen. Diese Methode wird zum Konstruieren der Testpunkte für den Durchmesser- 
     * und Vierecksalgorithmus benötigt.
     * 
     * @param o Punkt, dessen Koordinaten zu den Koordinaten von denen von {@code this} addiert werden
     * @return {@code Point} (x = this.x + p.x, y = this.y + p.y) 
     */
    public Point sumPoints(Point o) {
    	return new Point(this.getX() + o.getX(), this.getY() + o.getY());
    }
    
    /**
     * Diese Methode liefert einen Punkt, dessen Koordinaten aus den Differenzen
     * der x, bzw. y Koordinaten von {@code this} und dem als Parameter übergebenem
     * Punkt bestehen. Diese Methode wird zur Konstruktion der Testpunkte für den Durchmesser-
     * und Vierecksalgorithmus benötigt.
     * 
     * @param o Punkt, dessen Koordinaten zu den Koordinaten von denen von {@code this} subtrahiert werden
     * @return {@code Point} (x = this.x - p.x, y = this.y - p.y) 
     */
    public Point diffPoints(Point o) {
    	return new Point(this.getX() - o.getX(), this.getY() - o.getY());
    }
    
    /**
     * Liefert den HashCode eines Point Objektes. Die Überschreibung der Methode Object.hashCode()
     * ist nötig, da Punkte u.a. in LinkedHashSets gespeichert werden. Zur Wahrung der
     * Integrität dieser Datenstruktur ist es zwingend notwendig, hashCode() und  equals() konsistent
     * zu halten (siehe https://docs.oracle.com/javase/tutorial/collections/interfaces/order.html).
     * Identische Punkte (equals()) besitzen identischen hashCode().
     * 
     * @return {@code int} Hashcode des {@code Point}-Objekts.
     */
    @Override
	public int hashCode() {
		return Objects.hash(x, y); 
	}
    
    /**
     * Punkte müssen zwecks Eingabe in eine Punktmenge auf Gleichheit getestet werden können.
     * Dazu werden die Koorodinaten auf Gleichheit überprüft.
     * 
     * @param obj Punkt, der mit {@code this} bezüglich der lexikografischen Ordnung verglichen wird.
     * @return {@code true}, wenn {@code this} und {@code obj} Zustandsgleich sind, {@code false} sonst.
     */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) { // Referenzgleichheit
			return true;
		}
		if (!(obj instanceof Point)) { // Ausschluss von nicht-Pointobjekten
			return false;
		}
		Point other = (Point) obj;
		return x == other.x && y == other.y;
	}

	/**
	 * Liefert die Differenz zwischen der Y Koordinate von {@code this} und der
	 * y Koordinate des Punktes übergebenen Punktes p. Diese wird für die Berechnung des Links-Rechts-Tests
	 * und des Winkelvergleichstests benötigt.
	 *  
	 * @param p {@code Point}
	 * @return {@code long} Differenz this.y - p.y
	 */
    public long distanceY(Point p) {
        return (long) this.getY() - (long) p.getY(); // Cast der Operatoren notwendig, da sonst bei sehr großen Integer-
													 // Koordinaten ein Overflow auftreten kann!
    }
    
    /**
     * Liefert die Distanz zweier Punkte. Diese wird u.a. bei der Auswahl eines
     * Punktes auf der Zeichenfläche mittels Mauseingaben benötigt.
     * 
     * @param p {@code Point} 
     * @return {@code long} Distanz zweier Punkte ({@code this}, p)
     */
    public long distanceSQ(Point p) {
    	long sum1 = (long) this.x - (long) p.x;
    	long sum2 = (long) this.y -(long)  p.y;
    	long pow1 = (long) sum1 * (long) sum1;
    	long pow2 = (long) sum2 * (long) sum2;
    	long sum3 = (long) pow1 + (long) pow2;
    	return sum3;
    }

}


	

