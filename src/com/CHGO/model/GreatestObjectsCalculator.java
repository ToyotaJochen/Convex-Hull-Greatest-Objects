package com.CHGO.model;

import java.util.ArrayList;

/**
 * <p>Diese Klasse implementiert die Algorithmen zur Berechnung des Durchmessers eines konvexen
 * Polygons und des größten darin enthaltenen Vierecks.
 * 
 * <p><strong>Hinweis zur Notation:</strong>
 * Die Punkte a und c werden für die Suche nach dem Durchmesser genutzt. Jedes Antipodenpaar (a,c)
 * ist ein potenzieller Kandidat für den Durchmesser des Polygons. Die Punkte b und d stellen das
 * Antipodenpaar (b,d) dar, welches zusammen mit dem Antipodenpaar (a,c) ein potenzieller Kandidat
 * für das größte Viereck im Polygon ist.
 * 
 * @since Teil2
 */
public class GreatestObjectsCalculator {

	/**
	 * Quadratische Länge des Durchmessers.
	 */
	private long diameter = 0;
	
	/**
	 * {@code Edge}-Datenobjekt des Durchmessers.
	 */
	private Edge diameterEdge;
	
	/**
	 * Vergleichswert für die Vierecksfläche.
	 */
	private long quadrangleCompareValue = 0;
	
	/**
	 * Fläche des größten gefundenen Vierecks.
	 */
	private double quadrangleArea = 0;

	/**
	 * Vergleichswert für die Dreiecksfläche.
	 */
	private long triangleCompareValue = 0;

	/**
	 * Fläche des größten Dreiecks.
	 */
	private double triangleArea = 0;
	
	/**
	 * {@code Quadrangle}-Datenobjekt des Vierecks.
	 */
	private Quadrangle quadrangle;

	/**
	 * {@code Triangle}-Datenobjekt des Dreiecks.
	 */
	private Triangle triangle;
	
	/**
	 * Punkt a des Antipodenpaars (a,c), welches zur Suche nach dem Durchmesser benutzt wird.
	 */
	private Point a;
	
	/**
	 * Punkt c des Antipodenpaars (a,c), welches zur Suche nach dem Durchmesser benutzt wird.
	 */
	private Point c;
	
	/**
	 * Punkt b des Antipodenpaars (b,d), welches zur Suche nach dem Viereck benutzt wird.
	 */
	private Point b;
	
	/**
	 * Punkt d des Antipodenpaars (b,d), welches zur Suche nach dem Viereck benutzt wird.
	 */
	private Point d;

	/**
	 * Der auf b nachfolgende Punkt auf der gegen den Uhrzeigersinn sortierten Menge der Hüllenpunkte.
	 */
	private Point nextB;
	
	/**
	 * Der auf d nachfolgende Punkt auf der gegen den Uhrzeigersinn sortierten Menge der Hüllenpunkte.
	 */
	private Point nextD;
	
	/**
	 * Der Konstruktor initialisiert ein {@code GreatestObjectsCalculator}-Objekt,
	 * welches zu der übergebenen Punktmenge den Durchmesser und das größte Viereck
	 * berechnet. Voraussetzung ist, dass die übergebene Punktemenge ein konvexes
	 * Polygon bildet (konvexe Hülle), dessen Punkte gegen den Uhrzeigersinn sortiert sind.
	 * 
	 * @param hullPointsCounterClock {@code ArrayList<Point>} Die Punkte der konvexen Hülle (gegen den Uhrzeigersinn sortiert)
	 */
	public GreatestObjectsCalculator(ArrayList<Point> hullPointsCounterClock) {
        calculateDiameterAndQuadrangle(hullPointsCounterClock);
		calcTriangle(hullPointsCounterClock);
	}
	
	/**
	 * Gettermethode für die Länge des Durchmessers.
	 * Wird für die Implementierung des IHullCalculator-Interfaces benötigt.
	 * 
	 * @return {@code long} Durchmesser
	 */
	public long getDiameter() {
		return diameter;
	}
	
	/**
	 * Gettermethode für das Datenobjekt des Durchmessers.
	 * 
	 * @return {@code Edge} Durchmesser-Objekt
	 */
	public Edge getDiameterEdge() {
		return diameterEdge;
	}
	
	/**
	 * Gettermethode für das Datenobjekt des größten Vierecks.
	 * 
	 * @return {@code Quadrangle} Vierecks-Objekt
	 */
	public Quadrangle getQuadrangle() {
		return quadrangle;
	}
	
	/**
	 * Gettermethode für den Wert der Fläche des größten Vierecks.
	 * 
	 * @return {@code double} Vierecksfläche
	 */
	public double getQuadrangleArea() {
		return quadrangleArea;
	}

	public Triangle getTriangle() { return triangle; }

	public double getTriangleArea() {return triangleArea; }
	
	/**
	 * Diese Methode implementiert die Formel für die Dreicksfläche mit Vorzeichen. Im Kontext
	 * dieser Klasse werden damit die Winkelvergleichstests bei der Bestimmung der Antipodenpaare
	 * umgesetzt.
	 * 
	 * @param a {@code Point} 
	 * @param b {@code Point} 
	 * @param c {@code Point} 
	 * @return {@code long} vorzeichenbehaftete Dreiecksfläche
	 */
	private long signedTriangleFormula(Point a, Point b, Point c){
		long dfv = (long) ((long) a.getX() * (long) b.distanceY(c)) + (long) ( (long) b.getX() * (long) c.distanceY(a)) + (long) ((long) c.getX() * (long) a.distanceY(b));
		return dfv;
	}

	/**
	 * Diese Methode implementiert den Algorithmus zur Berechnung des Durchmessers und des maximalen Vierecks.
	 * Die Algorithmen werden zusammengeführt, sodass während jeder Station der Messschieber, auf der
	 * Suche nach dem Durchmesser, das zweite Antipodenpaar zur Bestimmung des Vierecks gesucht und geprüft wird.
	 * 
	 * @param hullPointsCounterClock - Die gegen den Uhrzeigersinn sortierte Menge der Hüllenpunkte (Eingabe für Durchmesser- und Viereckalgorithmus)
	 */
	private void calculateDiameterAndQuadrangle(ArrayList<Point> hullPointsCounterClock){
	    
		// Zunächst werden die Sonderfälle (k=1, k=2, k=3) für das Viereck behandelt:
		// Der Fall k=0, wird für das Viereck, sowohl wie für die konvexe Hülle als auch für den Durchmesser in den entsprechenden Methoden 
		// in der Klasse HullCalculator (welches das ProPra-Basis-Interface IHullCalculator implementiert) abgehandelt.
		boolean checkQuadrangle;

		if(hullPointsCounterClock.size() == 1) {
			quadrangle = new Quadrangle(hullPointsCounterClock.get(0), hullPointsCounterClock.get(0),hullPointsCounterClock.get(0),hullPointsCounterClock.get(0));
			checkQuadrangle = false;
		} else if (hullPointsCounterClock.size() == 2) {
			quadrangle = new Quadrangle(hullPointsCounterClock.get(0), hullPointsCounterClock.get(0),hullPointsCounterClock.get(1),hullPointsCounterClock.get(1));
			checkQuadrangle = false;
		} else if (hullPointsCounterClock.size() == 3) {
			quadrangle = new Quadrangle(hullPointsCounterClock.get(0), hullPointsCounterClock.get(1),hullPointsCounterClock.get(2),hullPointsCounterClock.get(0));
			checkQuadrangle = false;
		} else {
			checkQuadrangle = true;
		}

		// Initialisierung des Durchmesser-Algorithmus an den lexikografischen Extrempunkten der Punktmenge:
		Point minP = hullPointsCounterClock.get(0); 
		Point maxP = hullPointsCounterClock.get(0);
		PointComparator pc = new PointComparator();
		
		for(Point p: hullPointsCounterClock) {
			if(pc.compare(p, minP) == -1) {
				minP = p;
			}
			if(pc.compare(p, maxP) == 1) {
				maxP = p;
			}
			
		}
		
		//Iteratoren für die Punkte a und c (Durchmesser-Antipodenpaar)
		InfinityIterator<Point> iteratorA = new InfinityIterator<>(hullPointsCounterClock, minP);
		InfinityIterator<Point> iteratorC = new InfinityIterator<>(hullPointsCounterClock, maxP);
		
		//Ersten Durchmesserkandidat berechnen
		diameterEdge = new Edge(minP, maxP);
		diameter = diameterEdge.getFrom().distanceSQ(diameterEdge.getTo());
		a = minP;
		c = maxP;

		// Initialisierung des Antipodenpaars (b,d) zur Suche nach dem größten Viereck:
		b = a;
		d = c;

		//Iteratoren für die Punkte b und d (Viereck-Antipodenpaar)
		InfinityIterator<Point> iteratorB = new InfinityIterator<>(hullPointsCounterClock, minP);
		InfinityIterator<Point> iteratorD = new InfinityIterator<>(hullPointsCounterClock, maxP);
		//Iteratoren b und d starten jew. nach a bzw. c
		iteratorB.getNext();
		iteratorD.getNext();
		nextB = iteratorB.getNext();
		nextD = iteratorD.getNext();
		
		// Das erste Viereck testen:
		if (checkQuadrangle) {
			// b und d wandern weiter, anschließend wird das erste Viereck geprüft.
			moveAntiPodB(iteratorB);
			moveAntiPodD(iteratorD);
			checkQuadrangle(a, b, c, d);
		}

		
		//Rotieren der Messschieber (Rotating Calipers)
		while(!a.equals(maxP) & !c.equals(minP)) {
			Point nextA = iteratorA.getNext();
			iteratorA.setPrev();
			Point spanPoint = c.sumPoints(a).diffPoints(iteratorC.getNext()); // Dieser Punkt wird später zusammen mit a, nextA für den Winkelvergleichstest benötigt
			iteratorC.setPrev();
			long angleCompareVal = signedTriangleFormula(a, nextA, spanPoint); //Ergebnis des Winkelvergleichstests

			if(angleCompareVal > 0) {
				// a wandert weiter, der nächste Durchmesser-Kandidat wird gemessen und, 
				// falls größer als diameter, gespeichert als aktueller Durchmesser.
				a = iteratorA.getNext();
				checkDiameter(a, c);
				
				if (checkQuadrangle) {
					// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
					moveAntiPodB(iteratorB);
					moveAntiPodD(iteratorD);
					checkQuadrangle(a, b, c, d);
				}
			} else if(angleCompareVal < 0) {
				// c wandert weiter, der nächste Durchmesser-Kandidat wird gemessen und, 
				// falls größer als diameter, gespeichert als aktueller Durchmesser.
				c = iteratorC.getNext();
				checkDiameter(a, c);

				if (checkQuadrangle) {
					// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
					moveAntiPodB(iteratorB);
					moveAntiPodD(iteratorD);
					checkQuadrangle(a, b, c, d);
				}
			} else { //WinkelVergleichsTest ergibt 0
				nextA = iteratorA.getNext();
				iteratorA.setPrev();
				Point nextC = iteratorC.getNext();
				iteratorC.setPrev();

				if(a.distanceSQ(nextA) < c.distanceSQ(nextC)) { // Die Gerade (a, nachA) ist kleiner als (c, nachC)
					//zunächst wandert a weiter
					a = iteratorA.getNext();
					checkDiameter(a, c);

					if (checkQuadrangle) {
						// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
						moveAntiPodB(iteratorB);
						moveAntiPodD(iteratorD);
						checkQuadrangle(a, b, c, d);
					}					
					//Jetzt wandert c weiter
					c = iteratorC.getNext();
					checkDiameter(a, c);

					if (checkQuadrangle) {
						// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
						moveAntiPodB(iteratorB);
						moveAntiPodD(iteratorD);
						checkQuadrangle(a, b, c, d);
					}
				} else { // Die Gerade (a, nachA) ist größer als (c, nachC)
					// zunächst wandert c weiter
					c = iteratorC.getNext();
					checkDiameter(a, c);
					
					if (checkQuadrangle) {
						// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
						moveAntiPodB(iteratorB);
						moveAntiPodD(iteratorD);
						checkQuadrangle(a, b, c, d);
					}
					// Jetzt wandert a weiter
					a = iteratorA.getNext();
					checkDiameter(a, c);

					if (checkQuadrangle) {
						// b und d wandern weiter, anschließend wird das neue Viereck geprüft.
						moveAntiPodB(iteratorB);
						moveAntiPodD(iteratorD);
						checkQuadrangle(a, b, c, d);
					}
				}
			}	
		}
	}

	/**
	 * Diese Methode implementiert das Vorrücken der Antipode (Punkt b) für
	 * den Vierecksalgorithmus. Voraussetzung ist, dass ein entsprechender
	 * {@code InfinityInterator<Point>} übergeben wird, der auf die aktuelle
	 * Position von Punkt b zeigt.
	 * 
	 * @param iter {@code InfinityInterator<Point>} für Punkt b
	 */
    private void moveAntiPodB(InfinityIterator<Point> iter){
        Point spanPoint = c.sumPoints(b).diffPoints(a);
        while(signedTriangleFormula(spanPoint, b, nextB) > 0) {
            b = nextB;
            nextB = iter.getNext();
            spanPoint = c.sumPoints(b).diffPoints(a);
        }
    }

    /**
	 * Diese Methode implementiert das Vorrücken der Antipode (Punkt d) für
	 * den Vierecksalgorithmus. Voraussetzung ist, dass ein entsprechender
	 * {@code InfinityInterator<Point>} übergeben wird, der auf die aktuelle
	 * Position von Punkt d zeigt.
	 * 
	 * @param iter {@code InfinityInterator<Point>} für Punkt d
	 */
    private void moveAntiPodD (InfinityIterator<Point> iter ){
        Point spanPoint = a.sumPoints(d).diffPoints(c);
        while(signedTriangleFormula(spanPoint, d, nextD) > 0) {
            d = nextD;
            nextD = iter.getNext();
            spanPoint = a.sumPoints(d).diffPoints(c);
        }
    }

	/**
	 * Implementierung des Algorithmus zum Finden des größten Dreiecks in einem konvexen Polygon.
	 * Algorithmus nach Dobkin/Snyder[1979]. {Gegenbeweis in Kheika et. al. [2021]}
	 * @param hullPointsCounterClock Punktmenge der Hülle
	 * @author Miles Buhr
	 * @since post due
	 */
	private void calcTriangle(ArrayList<Point> hullPointsCounterClock) {
		// ###################### Konventionen für kleine Mengen < 3 ##################################################
		if (hullPointsCounterClock.size() == 1) {
			triangle = new Triangle(hullPointsCounterClock.get(0), hullPointsCounterClock.get(0),
					hullPointsCounterClock.get(0));
		} else if (hullPointsCounterClock.size() == 2) {
			triangle = new Triangle(hullPointsCounterClock.get(0), hullPointsCounterClock.get(1),
			(hullPointsCounterClock.get(0)));
		}


		// ######## Initialisierung des Dreiecksalgorithmus an der Wurzel a und dessen Nachfolgern b und c. ###########
		if(hullPointsCounterClock.size() > 2) {
			Point rootVertex = hullPointsCounterClock.get(0);
			Point a = hullPointsCounterClock.get(0);
			Point b = hullPointsCounterClock.get(1);
			Point c = hullPointsCounterClock.get(2);
			Triangle m = new Triangle(a, b, c);
			triangle = m;
			triangleCompareValue = Math.abs(signedTriangleFormula(a, b, c));

			InfinityIterator<Point> aNextIter = new InfinityIterator<>(hullPointsCounterClock, a);
			InfinityIterator<Point> bNextIter = new InfinityIterator<>(hullPointsCounterClock, b);
			InfinityIterator<Point> cNextIter = new InfinityIterator<>(hullPointsCounterClock, c);
			Point aNext = aNextIter.getNext();
			Point bNext = bNextIter.getNext();
			Point cNext = cNextIter.getNext();
			aNext = aNextIter.getNext();
			bNext = bNextIter.getNext();
			cNext = cNextIter.getNext();


			// ##################### Ablauf des Algorithmus - Dobkin/Snyder [1979] #####################################
			while (true) {
				while (Math.abs(signedTriangleFormula(a, b, cNext)) > Math.abs(signedTriangleFormula(a, b, c)) ||
						Math.abs(signedTriangleFormula(a, bNext, c)) > Math.abs(signedTriangleFormula(a, b, c))) {

					if (Math.abs(signedTriangleFormula(a, b, cNext)) > Math.abs(signedTriangleFormula(a, b, c))) {
						c = cNext;
						cNext = cNextIter.getNext();
					} else {
						b = bNext;
						bNext = bNextIter.getNext();
					}
				}
				if (Math.abs(signedTriangleFormula(a, b, c)) > triangleCompareValue) {
					triangleCompareValue = Math.abs(signedTriangleFormula(a, b, c));
					triangleArea = (double) triangleCompareValue / 2;
					triangle = new Triangle(a, b, c);
				}
				a = aNextIter.getNext();
				if (a.equals(rootVertex)) {
					return;
				}
			}
		}
	}
	
    /**
     * Diese Methode überprüft, ob die übergebenen Punkte einen größeren Durchmesser 
     * darstellen, als der bisher größte gefundene Durchmesser und, falls ja diese als
     * neuen Durchmesser speichert.
     * 
     * @param a Startpunkt des Durchmessers
     * @param c Endpunkt des Durchmessers
     */
	private void checkDiameter(Point a, Point c){
        long diameterTemp = a.distanceSQ(c); 
        if(diameterTemp > diameter){
            diameterEdge = new Edge(a,c);
            diameter = diameterTemp;
        }
    }

	/**
	 * Diese Methode überprüft, ob die übergebenen Punkte ein größeres Viereck
     * darstellen, als das bisher größte gefundene Viereck und, falls ja diese als
     * neues Viereck speichert.
	 * 
	 * @param a Eckpunkt des Vierecks
	 * @param b Eckpunkt des Vierecks
	 * @param c Eckpunkt des Vierecks
	 * @param d Eckpunkt des Vierecks
	 */
	private void checkQuadrangle(Point a, Point b, Point c, Point d) {
		long currentQuadrangle = (long) signedTriangleFormula(a, b, c) + (long) signedTriangleFormula(a, c, d);
		if (currentQuadrangle > quadrangleCompareValue) {
			quadrangleCompareValue = currentQuadrangle;
			quadrangleArea = quadrangleCompareValue / 2;
			quadrangle = new Quadrangle(a, b, c, d);
		} 
	}

}