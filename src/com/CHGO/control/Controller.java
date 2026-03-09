package com.CHGO.control;

import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.TreeSet;

import javax.swing.event.MouseInputAdapter;

import com.CHGO.model.ConvexHullCalculator;
import com.CHGO.model.GreatestObjectsCalculator;
import com.CHGO.model.Point;
import com.CHGO.model.PointComparator;
import com.CHGO.view.MainFrame;
import com.CHGO.view.DrawPanel;

/**
 * <p>Diese Klasse implementiert die Kommunikation zwischen der GUI und den Daten. 
 * In Anlehnung an das MVC-Muster übernimmt diese Funktion der Controller. 
 * Die Attribute dieser Klasse enthalten zu jeder Zeit Referenzen auf die 
 * aktuelle Punktmenge (pointSet), die zur Punktmenge zugehörige konvexe Hülle
 * (convexHull), des Durchmessers und des maximalen Vierecks der Punktmenge.
 * 
 * <p>Zusätzlich überwacht der Controller die Mauseingaben im Zeichenpanel der GUI 
 * und leitet sie an die Daten weiter. Zu diesem Zweck erweitert Controller 
 * MouseInputAdapter, wodurch die entsprechenden Listenermethoden für die Mauseingaben
 * implementiert werden. Ausserdem implementiert diese Klasse das Undo/Redo.
 * 
 * @see MouseInputAdapter
 * @since Teil1
 */

public class Controller extends MouseInputAdapter  {
	
	/**
	 * Die aktuelle Punktmenge. Die Punkte werden lexikografisch sortiert (nach aufsteigender
	 * X Koordinate, bzw. bei Gleichheit der X-Koordinaten, nach aufsteigender Y Koordinate)
	 * in einem TreeSet gespeichert. Dies ist die Eingabe für den Algorithmus der konvexen Hülle.
	 */
	private TreeSet<Point> pointSet = new TreeSet<>(new PointComparator());
	
	/**
	 * Referenz auf das ConvexHullCalculator-Objekt der aktuellen Punktmenge. 
	 */
	private ConvexHullCalculator convexHull;
	
	/**
	 * Referenz auf das GreatestObjects Objekt, welches die Informationen bezüglich des
	 * Durchmessers und des maximalen Vierecks der aktuellen Punktmenge speichert.
	 */
	private GreatestObjectsCalculator greatestObjects;
	
	/**
	 * Zeichenpanel der GUI, welches den aktuellen Zustand des Programms (Punktmenge, Konturpolygon, 
	 * Konvexe Hülle, Durchmesser und Viereck) zeichnet und Nutzereingaben via Mausklick entgegennimmt.
	 */
	private DrawPanel panel;
	
	/**
	 * Hauptfenster der GUI. Über diese Referenz werden Informationen über die aktuellen
	 * Mauskoordinaten, der Anzahl der Punkte, sowie der Name der aktuell geöffneten Datei
	 * zur Anzeige in der InfoToolbar an das MainFrame weitergegeben.
	 */
	private MainFrame frame;
	
	/**
	 * Stack für die Undo Operationen. 
	 */
	private LinkedList<PointSetConfig> undoStack = new LinkedList<>();
	
	/**
	 * Stack für die Redo Operationen.
	 */
	private LinkedList<PointSetConfig> redoStack = new LinkedList<>();
	
	/**
	 * PointFileWriter, welcher die Koordinaten der Punktmenge in eine .points Datei schreibt.
	 */
	private PointFileWriter writer;
	
	/**
	 * Aktuell geöffnete .points Datei.
	 */
	private Path openFile;
	
	/**
	 * Settermethode zum Setzen des Dateinamen der geöffneten .points Datei (openFile).
	 * Beim öffnen einer .points Datei wird deren Name gespeichert, um eventuelle "Speichern"-Aktionen
	 * an dieser vorzunehmen.
	 *   
	 * @param name Pfad der aktuell geöffneten .points Datei
	 */
	public void setOpenFile(Path name) {
		openFile = name;
	}
	
	/**
	 * Gettermethode zum Erfragen des Dateinamen der derzeit geöffneten .points datei (openFile).
	 * Dient dem {@code DrawPanel} zur Anzeige des aktuellen Filenames in der InfoToolBar und bei der
	 * Aktion "Speichern" werden vorhandene Änderungen in diese Datei geschrieben.
	 * 
	 * @return openFile Pfad der aktuell geöffneten .points Datei
	 */
	public Path getOpenFileName() {
		return openFile;
	}
	
	/**
	 * Settermethode zum Setzen einer Referenz auf die Zeichenfläche der GUI des Programms.
	 * Diese Referenz wird zum Verarbeiten der Mauseingaben benötigt. 
	 * 
	 * @param panel Zeichenfläche der GUI
	 */
	public void setPanel(DrawPanel panel) {
		this.panel = panel; 
	}
	
	/**
	 * Settermethode zum Setzen einer Referenz auf das Hauptfenster der GUI.
	 * 
	 * @param frame MainFrame
	 */
	public void setFrame(MainFrame frame) {
		this.frame = frame;
	}
	
	/**
	 * Gettermethode für die Referenz auf das aktuelle ConvexHullCalculator-Objekt.
	 * Dient in erste Linie der Zeichenfläche für die Information über die zu zeichnende Hülle.
	 * Ausserdem werden über diese Methode beim Aufruf des Testinterfaces die berechnete Hülle als
	 * Ergebnis übertragen.
	 * 
	 * @return convexHull Datenobjekt der aktuellen Konvexen Hülle
	 */
	public ConvexHullCalculator getConvexHull() {
		return convexHull;
	}
	
	/**
	 * Gettermethode für die Referenz auf das aktuelle GreatestObjectsCalculator-Objekts.
	 * Dient in erste Linie der Zeichenfläche für die Information über den zu zeichnenden
	 * Durchmesser und des Vierecks. Ausserdem werden über diese Methode beim Aufruf des 
	 * Testinterfaces der berechnete Durchmesser und das Viereck Ergebnisse übertragen.
	 * 
	 * @return greatestObjects Datenobjekt für den Durchmesser und das maximale Viereck
	 */
	public GreatestObjectsCalculator getGreatestObjects() {
		return greatestObjects;
	}
	
	/**
	 * Gettermethode für die Referenz auf die aktuelle Punktmenge (pointSet).
	 * Dient als Information für die GUI zum Zeichnen der Punkte.
	 *  
	 * @return pointSet Die aktuelle Menge der Punkte
	 */
	public TreeSet<Point> getPoints(){
		return pointSet;
	}
	
	/**
	 * Liefert die Anzahl der Punkte in der aktuellen Punktmenge.
	 * Die Anzahl der Punkte werden in der InfoToolbar der GUI angezeigt.
	 *
	 * @return int Anzahl der Punkte
	 */
	public int getNrOfPoints() {
		return pointSet.size();	
	}
	
	/**
	 * Der aktuelle Zustand des Programms (Punktmenge, konvexe Hülle, 
	 * Viereck und Durchmesser) wird gespeichert. Vor jeder Nutzereingabe, welche den Zustand
	 * der Punktmenge ändert, wird der aktuelle Zustand des Programms, in Form eines 
	 * {@code PointSetConfig}-Objektes auf dem undo-Stack gesichert.
	 */
	private void save() {
		undoStack.push(createCurrentPointSetConfig());
		redoStack.clear(); //Löschen des redo-Stacks, um Inkonsistenzen zu vermeiden
	}

	/**
	 * Die letzte Eingabe wird rückkängig gemacht, in dem der Zustand vor der
	 * Eingabe als aktueller Zustand gesetzt wird. Ausserdem wird der aktuelle Zustand (vor dem
	 * undo) auf den redo-Stack gespeichert, wodurch diese undo-Operation bei Bedarf rückgängig
	 * gemacht werden kann. 
	 */
	public void undo() {
		if (undoStack.size() > 0) {
			redoStack.push(createCurrentPointSetConfig());
			setState(undoStack.pop());
		}
	}

	/**
	 * Die Redo-Operation macht die zuletzt ausgeführte undo-Operation rückgängig.
	 * Dazu wird der aktuelle Zustand (vor dem redo) auf dem undo-stack gespeichert und
	 * anschließend der Zustand des Programms auf den Zustand nach der letzten 
	 * undo-Operation gesetzt.
	 */
	public void redo() {
		if(redoStack.size() > 0 ){
			undoStack.push(createCurrentPointSetConfig());
			setState(redoStack.pop());
		}
	}

	/**
	 * Diese Methode ersetzt den aktuellen Programmzustand (Punktmenge, konvexe Hülle, 
	 * Viereck und Durchmesser) durch den im Parameter {@code config} gespeicherten
	 * Zustand. Wird für undo/redo-Operationen benötigt.
	 *
	 *@param config Der zu setzende Programmzustand 
	 */
	private void setState(PointSetConfig config) {
		this.pointSet = config.getPointSet();
		this.convexHull = config.getConvexHull();
		this.greatestObjects = config.getGreatestObjects();
	}
	
	/**
	 * Diese Methode erzeugt ein {@code PointSetConfig}-Objekt, welches den aktuellen
	 * Zustand des Programms kodiert. Dies wird für undo/redo benötigt.
	 * 
	 * @return der aktuelle Zustand des Programms 
	 */
	private PointSetConfig createCurrentPointSetConfig() {
		TreeSet<Point> currentPointSet = new TreeSet<>(new PointComparator());
		currentPointSet.addAll(pointSet);
		return new PointSetConfig(currentPointSet, this.convexHull, this.greatestObjects);
	}
	
	/**
	 * Der Punkt p wird	der aktuellen Punktmenge hinzugefügt und anschließend werden die
	 * konvexe Hülle, Durchmesser und Viereck aktualisiert.
	 * 
	 * @param p Neu hinzugefügter Punkt
	 */
	public void addPoint(Point p) {
		save(); //der Zustand vor Eingabe des Punktes wird auf dem undo-Stack gesichert.
		pointSet.add(p);
		calcHullAndGreatestObjects();
	}
	
	/**
	 * Der Punkt p wird aus der aktuellen Punktmenge entfernt und anschließend werden die
	 * konvexe Hülle, Durchmesser und Viereck aktualisiert.
	 * 
	 * @param p Zu löschender Punkt
	 */
	public void removePoint(Point p) {
		save(); //der Zustand vor Entfernen des Punktes wird auf dem undo-Stack gesichert.
		pointSet.remove(p);
		calcHullAndGreatestObjects();
	}
	
	/**
	 * Alle Punkte der aktuellen Punktmenge werden gelöscht. Anschließend werden Konvexe
	 * Hülle, Durchmesser und Viereck zurückgesetzt.
	 * Dies wird für die "Neu" Aktion in GUI benötigt.
	 */
	public void clear() {
		undoStack.clear();
		redoStack.clear();
		pointSet.clear();
		openFile = null;
	}

	/**
	 * Diese Methode liest die Punktmenge aus der mit "file" bezeichneten Datei
	 * und fügt sie der aktuellen Punktmenge hinzu. Anschließend werden die konvexe Hülle, Durchmesser
	 * und Viereck aktualisiert.
	 * Dies wird für die Implementierung des ProPra-Testinterfaces benötigt.
	 * 
	 * @param file Name der .points Datei, dessen Punkte zur aktuellen Punktmenge hinzugefügt werden
	 * @throws IOException Fehler beim Lesen der Datei
	 */
	public void addPointsFromFile(String file) throws IOException {
		PointFileReader reader = new PointFileReader(Paths.get(file));
		pointSet.addAll(reader.readPoints());
		calcHullAndGreatestObjects(); // Neuberechnung der Hülle und des Durchmessers/Vierecks
	}
	
	/**
	 * Diese Methode liest eine Punktmenge aus der in "file" spezifizierten
	 * .points Datei. Diese stellt dann die aktuelle Punktmenge des Programms dar.
	 * Wird zum laden von .points Files in die GUI benötigt.
	 * 
	 * @param file Spezifikation der einzulesenden .points Datei
	 * @throws IOException Fehler beim Lesen der Datei
	 */
	public void readPointsFromFile(Path file) throws IOException {
		PointFileReader reader = new PointFileReader(file);
		pointSet = reader.readPoints();
		openFile = file;
		calcHullAndGreatestObjects(); // Neuberechnung der Hülle und des Durchmessers/Vierecks
	}
	
	/**
	 * Diese Methode speichert die aktuelle Punktmenge der GUI in der übergebenen Dateispezifikation.
	 * Wird für die Aktion "Speichern unter" benötigt.
	 * 
	 * @param file Zieldatei, in welche die Punkte geschrieben werden
	 */
	public void writePointsToFile(Path file) {
		if(pointSet.size() > 0) {
		    writer = new PointFileWriter(pointSet, file);
			writer.writePoints();
		}
	}
	
	/**
	 * Diese Methode überschreibt die aktuell in der GUI geöffnete .points Datei. So
	 * werden Änderungen an einer bestehenden Datei gespeichert.
	 * Wird für die Aktion "Speichern" benötigt.
	 */
	public void overwriteFile() {
		writer = new PointFileWriter(pointSet, openFile);
		writer.writePoints();
	}

	/**
	 * Diese Methode generiert eine Menge an zufälligen Punkten, dessen x-, bzw. y-Koordinaten 
	 * innerhalb des aktuell sichtbaren Bereiches der Zeichenfläche liegen. Diese Menge wird der aktuellen
	 * Punktmenge hinzugefügt und anschließend werden die konvexe Hülle, Durchmesser und Viereck
	 * neu berechnet.
	 *   
	 * @param size Anzahl der zu generierenden zufälligen Punkte
	 */
	public void generateRandomPointSet(int size) {
		save(); // zustand vor der Eingabe der zufälligen Punktmenge auf dem undo-Stack sichern
		
		// Begrenzung auf den aktuell sichtbaren Bereich inkl. eines Offsets zu der Begrenzung des Panels
		
		int h = (int) frame.getScrollPane().getVisibleRect().getHeight() - 50;
		int w = (int) frame.getScrollPane().getVisibleRect().getWidth() - 50;
		
		int vScroll = frame.getScrollPane().getVerticalScrollBar().getValue();
		int hScroll = frame.getScrollPane().getHorizontalScrollBar().getValue();
		
		// Erzeugung der Punktmenge
		TreeSet<Point> randomSet = new TreeSet<>(new PointComparator());
		
		while (randomSet.size() < size) {
			int x = (int) (Math.random() * w + hScroll +10);
			int y = (int) (Math.random() * h + vScroll +10);
			Point n = new Point(x, y);
			randomSet.add(n);
		}	
		pointSet.addAll(randomSet);
		calcHullAndGreatestObjects();
	}
	
	/**
	 * Liefert den Punkt der aktuellen Punktmenge, der die kürzeste Distanz zum Punkt (x, y) hat: Vorrausetzung ist,
	 * dass der zu liefernde Punkt innerhalb eines Quadrates mit Seitenlänge von 40 Pixeln, dessen Mittelpunkt (x, y) ist,
	 * liegt. Mit dieser Methode wird das Auswählen von Punkten der aktuellen Punktmenge mithilfe des Mauscursors in der GUI zum
	 * Löschen und Verschieben von Punkten implementiert. Dazu wird zunächst ein Quadrat mit Mittelpunkt (x, y) und einer 
	 * Seitenlänge von 40 Pixeln nach vorhandenen Punkten durchsucht. Anschließen wird der Punkt mit der kürzesten Distanz
	 * zu (x, y) gesucht und ausgegeben.
	 * Ist kein Punkt in der Nähe des Mausklicks, wird null ausgegeben.
	 * 
	 * @param x Koordinate des Mausklicks
	 * @param y Koordinate des Mausklicks
	 * @return Punkt mit der geringsten Distanz zu den Mauskoordinaten 
	 */
	public Point getNearestPoint(int x, int y) {
		final int OFFSET = 20;  // Klick-Toleranz in Pixeln in alle Himmelsrichtungen von (x, y) aus.
		Point click = new Point(x,y); //Koordinaten der Maus
		
		LinkedList<Point> candidates = new LinkedList<>();
		long minDistanceSoFar = 1000;
		Point nearest = null;
		
		// Das Quadrat mit Seitenlänge 40 Pixel, dessen Mittelpunkt (x,y) ist, wird nach Punkten aus der aktuellen Punktmenge abgesucht.
		// Dazu wird das Quadrat in 4 Quadranten eingeteilt und durchsucht:
		for(Point p: pointSet) {
			// 1.Quadrant
			if((p.getX() >= click.getX() && p.getX() <= click.getX() + OFFSET) && (p.getY() >= click.getY() && p.getY() <= click.getY() + OFFSET)) {
				candidates.add(p);
			// 2.Quadrant	
			} else if((p.getX() >= click.getX() && p.getX() <= click.getX() + OFFSET) && (p.getY() <= click.getY() && p.getY() >= click.getY() - OFFSET)) {
				candidates.add(p);
			// 3.Quadrant	
			} else if((p.getX() <= click.getX() && p.getX() >= click.getX() - OFFSET) && (p.getY() <= click.getY() && p.getY() >= click.getY() - OFFSET)) {
				candidates.add(p);
			//4.Quadrant	
			} else if((p.getX() <= click.getX() && p.getX() >= click.getX() - OFFSET) && (p.getY() >= click.getY() && p.getY() <= click.getY() + OFFSET)) {
				candidates.add(p);
			}
		}
		// Den Punkt innerhalb des Quadretes mit kürzseter Distanz zu (x,y) suchen:
		if (candidates.size() > 1) {
			for (Point p : candidates) {
				long currentDistance = p.distanceSQ(click);
				if (currentDistance < minDistanceSoFar) {
					minDistanceSoFar = currentDistance;
					nearest = p;
				}
			} 
		} else if(candidates.size() == 1) {
			nearest = candidates.getFirst();
			return nearest;
		}
		return nearest;
	}
	
	/**
	 * Methode zum Anstoßen der Berechnungen für konvexen Hülle, Durchmessers und des größten Vierecks.
	 */
	public void calcHullAndGreatestObjects() {
		if(pointSet.size() > 0) { 
			convexHull = new ConvexHullCalculator(pointSet);
			convexHull.calcConHull();
			greatestObjects = new GreatestObjectsCalculator(convexHull.getPointsOfHull());
		}
	}
	
	/**
	 * Diese Methode überwacht die Mausklicks auf dem {@code DrawPanel}. Bei einem Klick
	 * mit der linken Maustaste auf die Zeichenfläche wird ein Punkt der Punktmenge
	 * hinzugefügt und anschliessend werden Hülle/Durchmesser/Viereck neu berechnet und gezeichnet.
	 * Bei einem Rechtsklick auf einen Punkt der Zeichenfläche wird der Punkt aus der
	 * Menge entfernt und anschließend werden Hülle/Durchmesser/Viereck neu berechnet und gezeichnet.
	 * 
	 * @see MouseInputAdapter
	 */
	@Override
	public void mouseClicked(MouseEvent e) {
		// Linksklick erzeugt einen neuen Punkt
		if (e.getButton() == 1) {
			Point point = new Point(e.getX(), e.getY());
			addPoint(point);
			panel.getUpdates();
			panel.setSelect(null);
		}		
		// Rechtsklick enfernt (falls vorhanden) den in der nähe des Klicks gelegen Punkt
		if (e.getButton() == 3) {
			Point dataPoint = new Point(e.getX(), e.getY());
			Point nearest = getNearestPoint(dataPoint.getX(), dataPoint.getY());
			if (nearest != null) {
				removePoint(nearest);
				panel.getUpdates();
			}
		}
	}

	/**
	 * Diese Methode markiert bei einem Linksklick, in der Nähe eines vorhandenen Punktes, 
	 * diesen Punkt auf der Zeichenfläche als ausgewählt. Diese Markierung dient dem {@code DrawPanel}
	 * als Information darüber, welcher Punkt bei einem ziehen des Mauscursors (mouseDragged) entfernt 
	 * und neu gezeichnet werden darf. So wird verhindert, dass beim verschieben des Punktes andere 
	 * Punkte in der Nähe verschobe oder gelöscht werden (Schwamm-, Radiereffekt).
	 * 
	 * @see MouseInputAdapter
	 */
	@Override
	public void mousePressed(MouseEvent e) {
		if (e.getButton() == 1) {
			Point dataPoint = new Point(e.getX(), e.getY());
			Point select = getNearestPoint(dataPoint.getX(), dataPoint.getY()); // Zusicherung der Klicktoleranz bei Auswahl eines Punktes auf der Zeichenfläche
			if (select != null) {
				panel.setSelect(select);
				save();
			} 
		}
	}
	
	/**
	 * Diese Methode implementiert das Verschieben eines Punktes auf der Zeichenfläche.
	 * Dazu wird zunächst der als letztes markierte Punkt gelöscht und dann ein neuer 
	 * Punkt auf den aktuellen Mauskooridnaten erzeugt und der Menge hinzugefügt.
	 * Anschliessend werden die konvexe Hülle, Durchmesser und Viereck neu berechnet 
	 * und gezeichnet. Dies wird solange wiederholt, bis die Maus- und Shifttaste 
	 * losgelassen werden. 
	 * 
	 * @see MouseInputAdapter
	 */
	@Override
	public void mouseDragged(MouseEvent e) {
		if (panel.getMovePoints()) {
			
			//Punkte werden nur innerhalb der sichtbaren Zeichenfläche verschoben
			int vScroll = frame.getScrollPane().getVerticalScrollBar().getValue();
			int hScroll = frame.getScrollPane().getHorizontalScrollBar().getValue();
			int visibleViewWidth = (int) frame.getScrollPane().	getVisibleRect().getWidth();
			int visibleViewtHeight = (int) frame.getScrollPane().getVisibleRect().getHeight();
			
			Point n = new Point(e.getX(), e.getY());
			
			if (n.getX() < hScroll + visibleViewWidth - 20 && n.getY() < vScroll + visibleViewtHeight - 20 
					&& n.getX() > hScroll && n.getY() > vScroll) { // Zusicherung, dass ein Punkt nur innerhalb des 
																   // aktuelle sichtbaren Bereichs der Zeichenfläche 
																   // verschoben werden darf.
				if (panel.getSelect() != null) {
					removePoint(panel.getSelect());
					//undo auslassen, damit nur Start und Endposition des Punktes per Undo/Redo erreicht werden
					undoStack.pop();
					panel.getUpdates();
					if (!pointSet.contains(n)) {
						addPoint(n);
						//undo auslassen, damit nur Start und Endposition des Punktes per Undo/Redo erreicht werden
						undoStack.pop();
						panel.setSelect(n);
						panel.getUpdates();
					}
				}
				//frame.setCurrentCoordinates(String.valueOf(n.getX()) + "/" + String.valueOf(n.getY()));
			} 
		}
	}
	
	
	/**
	 * Diese Methode sichert zu, dass der zuletzt erzeugte Punkt beim verschieben eines Punktes
	 * als "nicht ausgewählt" markiert wird. Dies dient dem {@code DrawPanel} als Information,
	 * dass nach dem Verschieben, die endgültige Position des verschobenen Punktes erreicht wurde,
	 * und dieser bei erneutem Verschieben eines anderen Punktes, nicht entfernt wird.
	 * 
	 * @see MouseInputAdapter
	 */
	@Override
	public void mouseReleased(MouseEvent e) {
		panel.setSelect(null);
	}
	
	/**
	 * Wird der Mauscursor über das  {@code DrawPanel} bewegt, wird die aktuelle Position
	 * dem {@code MainFrame} zur Anzeige der Maus-Koordinaten in der InfoToolbar übermittelt. 
	 * 
	 * @see MouseInputAdapter
	 */
	@Override
	public void mouseMoved(MouseEvent e) {
		panel.requestFocusInWindow (); // Dem Zeichenpanel muss der KeyBoard Focus zugewisen werden, 
		                               // damit es später beim Verschieben eines Punktes die Tastatureingaben empfangen kann.
		Point data = new Point(e.getX(), e.getY());
		//frame.setCurrentCoordinates(String.valueOf(data.getX()) + "/" + String.valueOf(data.getY()));
	}
	
	/**
	 * Beim Verlassen der Zeichenfläche mit der Maus wird die Anzeige der Koordinaten
	 * in der InfoToolbar deaktiviert.
	 * 
	 * @see MouseInputAdapter
	 */
	// @Override
	// public void mouseExited(MouseEvent e) {
	// 	frame.setCurrentCoordinates("/");
	// }
	
	
}
