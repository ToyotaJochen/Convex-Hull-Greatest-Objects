package com.CHGO.view;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.TreeSet;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

import com.CHGO.control.Controller;
import com.CHGO.model.Edge;
import com.CHGO.model.Point;
import com.CHGO.model.Quadrangle;
import com.CHGO.model.Triangle;


/**
 * Diese Klasse implemetiert die Zeichenfläche der GUI.
 * 
 * @since Teil1
 *
 */
@SuppressWarnings("serial")
public class DrawPanel extends JPanel implements KeyListener {
	
	/**
	 * Das {@code Controller}-Objekt, welches die Eingaben aus der GUI an die Daten
	 * weiterleitet und die Berechnungen koordiniert.
	 */
	private Controller controller;
	
	/**
	 * Das Hauptfenster der GUI.
	 */
	private MainFrame frame;
	
	/**
	 * Flag, das anzeigt, ob Punkte verschoben werden dürfen.
	 */
	private boolean movePoints = false;
	
	/**
	 * Flag, das anzeigt, ob das Konturpolygon gezeichnet werden soll.
	 */
	private boolean showContour = false;
	
	/**
	 * Flag, das anzeigt, ob die konvexe Hülle gezeichnet werden soll.
	 */
	private boolean showHull = true;
	
	/**
	 * Flag, das anzeigt, ob der Durchmesser gezeichnet werden soll.
	 */
	private boolean showDiameter = true;
	
	/**
	 * Flag, das anzeigt, ob da dass Viereck gezeichnet werden soll.
	 */
	private boolean showQuadrangle = true;

	/**
	 * Flag, das anzeigt, ob da dass Dreieck gezeichnet werden soll.
	 */
	private boolean showTriangle = true;

	/**
	 * Der Punkt, der via Maus verschoben werden darf.
	 */
	private Point select;

	/**
	 * Die aktuelle Punktmenge.
	 */
	private TreeSet<Point> points;
	
	/**
	 * Die aktuelle Menge der Kanten des Konturpolygons.
	 */
	private ArrayList<Edge> contourEdges;
	
	/**
	 * Die aktuelle Menge der Kanten der konvexen Hülle.
	 */
	private ArrayList<Edge> hullEdges;
	
	/**
	 * Die aktuelle Menge der Punkte der konvexen Hülle.
	 */
	private ArrayList<Point> hullPoints;
	
	/**
	 * Der aktuelle Durchmesser.
	 */
	private Edge diameter;
	
	/**
	 * Das aktuelle größte Viereck.
	 */
	private Quadrangle quadrangle;

	/**
	 * Das aktuelle größte Dreieck.
	 */
	private Triangle triangle;
	
	/**
	 * Die maximale x Koordinate eines Punktes. Wird zur Berechnung der
	 * Größe der Zeichenfläche benötigt.
	 */
	private int maxX;
	
	/**
	 * Die maximale y Koordinate eines Punktes. Wird zur Berechnung der
	 * Größe der Zeichenfläche benötigt. 
	 */
	private int maxY;

	/**
	 * Konstruktor. Initialisert die Zeichenfläche mit den aktuellen Daten des {@code Controller}.
	 * 
	 * @param controller Der {@code Controller} liefert die Daten, welche gezeichnet werden sollen.
	 * @param frame Das Hauptfensterder GUI
	 */
	public DrawPanel(Controller controller, MainFrame frame) {
		this.frame = frame;
		this.controller = controller;
		this.controller.setPanel(this);
		
		addMouseListener(controller);
		addMouseMotionListener(controller);
		setFocusable(true);
		addKeyListener(this);
		setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));
		setBackground(Color.WHITE);
	}

	/**
	 * Setter Methode zum Setzen des showCountor-Flags.
	 * Wenn showCountur == {@code true}, wird das Konturpolygon der 
	 * aktuellen Punktmenge gezeichnet.
	 */
	public void setContour() {
		if(showContour) {
			showContour = false;
			repaint();
		} else {
			showContour = true;
			repaint();
		}
	}
	
	/**
	 * Setter Methode zum Setzen des showHull-Flags.
	 * Wenn showHull == {@code true}, wird die konvexe Hülle der 
	 * aktuellen Punktmenge gezeichnet.
	 */
	public void setHull() {
		if(showHull) {
			showHull = false;
			repaint();
		} else {
			showHull = true;
			repaint();
		}
	}
    
	/**
	 * Setter Methode zum Setzen des showDiameter-Flags.
	 * Wenn showDiameter == {@code true}, wird der Durchmesser der 
	 * aktuellen Punktmenge gezeichnet.
	 */
	public void setShowDiameter() {
		if(showDiameter) {
			showDiameter = false;
			repaint();
		} else {
			showDiameter = true;
			repaint();
		}
	}

	/**
	 * Setter Methode zum Setzen des showQuadrangle-Flags.
	 * Wenn showQuadrangle == {@code true}, wird das größte Viereck der 
	 * aktuellen Punktmenge gezeichnet.
	 */
	public void setShowQuadrangle() {
		if(showQuadrangle) {
			showQuadrangle = false;
			repaint();
		} else {
			showQuadrangle = true;
			repaint();
		}
	}

	/**
	 * Setter Methode zum Setzen des showTriangle-Flags.
	 * Wenn showQuadrangle == {@code true}, wird das größte Dreieck der
	 * aktuellen Punktmenge gezeichnet.
	 */
	public void setShowTriangle() {
		if(showTriangle) {
			showTriangle = false;
			repaint();
		} else {
			showTriangle = true;
			repaint();
		}
	}

	/**
	 * Settermethode zum Setzen des movePoints-Flags.
	 * 
	 * @param move Falls {@code true}, dürfen Punkte verschoben werden.
	 */
	private void setMovePoints(boolean move) {
		this.movePoints = move;
	}
	
	/**
	 * Gettermethode zum Abfragen des movePoints-Flags.
	 * 
	 * @return Falls {@code true}, dürfen Punkte verschoben werden.
	 */
	public boolean getMovePoints() {
		return movePoints;
	}
	
	/**
	 * Settermethode zum Setzen des aktuellen, durch Mausklick ausgewählten Punkt.
	 * Dieser markierte Punkt kann im Folgenden verschoben oder gelöscht werden.
	 * 
	 * @param p Durch Mausklick selektierter Punkt auf der Zeichenfläche
	 */
	public void setSelect(Point p) {
		this.select = p;
	}

	/**
	 * Gettermethode zum Abfragen des aktuell, durch den Nutzer auf der Zeichenfläche 
	 * ausgewählten Punktes.
	 * 
	 * @return Der durch Mausklick selektierte Punkt auf der Zeichenfläche
	 */
	public Point getSelect() {
		return this.select;
	}

	/**
	 * Methode zum Zurücksetzen der Status-Flags der Anzeigeoptionen und zum Anpassen
	 * des Panels an die aktuelle Fenstergröße.
	 */
	public void resetPanel() {
		showContour = false;
		showHull = true;
		showDiameter = true;
		showQuadrangle = true;
		showTriangle = true;
		
		// Wurde vor dem Reset eine .points Datei mit sehr großen Koordinaten geladen,
		// vergrößert sich das Panel entsprechend. Damit bei einem Reset die Panelgröße
		// angepasst wird, werden folgende Werte gesetzt:
		maxY = (int) frame.getScrollPane().getVisibleRect().getHeight();
		maxX = (int) frame.getScrollPane().getVisibleRect().getWidth();
		
	}

	/**
	 * Wenn sich durch Nutzereingaben Änderungen an den Daten ergeben,
	 * dann wird mittels dieser Methode die Referenzen der Zeichenfläche
	 * auf die Daten aktualisiert und anschließen wird die Anzeige aktualisiert.
	 */
	public void getUpdates() {
		points = controller.getPoints();
		if (points.size()  > 0) {
			for (Point p : points) {
				if (p.getX() > maxX) {
					maxX = p.getX() ;
				}
				if (p.getY() > maxY) {
					maxY = p.getY() ;
				}
			} 
			contourEdges = controller.getConvexHull().getContourEdges();
			hullEdges = controller.getConvexHull().getEdgesOfHull();
			hullPoints = controller.getConvexHull().getPointsOfHull();
			diameter = controller.getGreatestObjects().getDiameterEdge();
			quadrangle = controller.getGreatestObjects().getQuadrangle();
			triangle = controller.getGreatestObjects().getTriangle();
		}
		repaint();
	}

	/**
	 * Diese Methode implementiert das Zeichnen der Daten 
	 * (Punkte, Konturpolygon und konvexe Hülle, Durchmesser und Viereck) auf der Zeichenfläche.
	 * Nach jeder Änderung der Daten (getUpdates()) wird diese Methode mittels repaint() aufgerufen. 
	 */
	protected void paintComponent(Graphics g) { 
		super.paintComponent(g); //Bugfix Anzeige Panel in Windows
		Graphics2D graphics2D = (Graphics2D) g;
		RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		graphics2D.setRenderingHints(rh);
		setPreferredSize(new Dimension(maxX + 10, maxY + 10));

		if (points != null && points.size() > 0) {

			// KontourPolygon zeichnen
			if (showContour) {
				for (Edge e : contourEdges) {
					graphics2D.setColor(Color.orange);
					graphics2D.setStroke(new BasicStroke(3));
					graphics2D.drawLine( e.getFrom().getX() ,  e.getFrom().getY() , e.getTo().getX() , e.getTo().getY() );
				} 
			}

			// Konvexe Hülle zeichnen
			if (showHull) {
				for (Edge e : hullEdges) {
					graphics2D.setColor(Color.RED);
					graphics2D.setStroke(new BasicStroke(3));
					graphics2D.drawLine( e.getFrom().getX(),  e.getFrom().getY(),  e.getTo().getX(), e.getTo().getY());
				}
			}

			// Durchmesser zeichnen
			if (diameter != null && showDiameter && controller.getNrOfPoints() > 1 ) {
				graphics2D.setColor(Color.BLACK);
				graphics2D.setStroke(new BasicStroke(3));
				graphics2D.drawLine(diameter.getFrom().getX(), diameter.getFrom().getY(), diameter.getTo().getX(),
						diameter.getTo().getY());
			}

			// Viereck zeichnen
			if(quadrangle != null && showQuadrangle && controller.getConvexHull().getPointsOfHull().size() > 3) {
				graphics2D.setColor(Color.BLUE);
				graphics2D.setStroke(new BasicStroke(3));
				graphics2D.drawLine(quadrangle.getA().getX(), quadrangle.getA().getY(), quadrangle.getD().getX(), quadrangle.getD().getY());
				graphics2D.drawLine(quadrangle.getD().getX(), quadrangle.getD().getY(), quadrangle.getC().getX(), quadrangle.getC().getY());
				graphics2D.drawLine(quadrangle.getC().getX(), quadrangle.getC().getY(), quadrangle.getB().getX(), quadrangle.getB().getY());
				graphics2D.drawLine(quadrangle.getB().getX(), quadrangle.getB().getY(), quadrangle.getA().getX(), quadrangle.getA().getY());
			}

            // Dreieck zeichnen
			if(triangle != null && showTriangle && controller.getConvexHull().getPointsOfHull().size() > 2) {
				graphics2D.setColor(Color.GREEN);
				graphics2D.setStroke(new BasicStroke(3));
				graphics2D.drawLine(triangle.getA().getX(), triangle.getA().getY(), triangle.getB().getX(), triangle.getB().getY());
				graphics2D.drawLine(triangle.getB().getX(), triangle.getB().getY(), triangle.getC().getX(), triangle.getC().getY());
				graphics2D.drawLine(triangle.getC().getX(), triangle.getC().getY(), triangle.getA().getX(), triangle.getA().getY());
			}
			
			// Punkte zeichnen
			for (Point point : points) {
				graphics2D.setColor(Color.BLACK);
				graphics2D.fillOval(point.getX() - 5,  point.getY() - 5 , 8, 8);
                graphics2D.setColor(Color.red);
                graphics2D.drawString(point.getX() + "/" + point.getY(), point.getX() + 5,  point.getY() + 5);
			}

			// Punkte der konvexen Hülle hervorheben
			if (showHull) {
				for (Point p : hullPoints) {
					graphics2D.setColor(Color.RED);
					graphics2D.fillOval(p.getX() - 5, p.getY() - 5, 10, 10);
				} 
			}
			
			// Punkte des Vierecks hervorheben
			if(showQuadrangle && controller.getConvexHull().getPointsOfHull().size() > 3) {
				ArrayList<Point> qPoints = quadrangle.getPointsOfQuadrangle();
				for(Point p: qPoints) {
					graphics2D.setColor(Color.BLUE);
					graphics2D.fillOval(p.getX() - 5, p.getY() - 5, 10, 10);
				}
				
			}
			
		}
		frame.displayPointSetSize(); // Anzahl der Punkte in der InfoToolBar aktualisieren.
		revalidate();
	}
	
	/**
	 * Methode zum Setzen des movePoints-Flag. Wird die SHIFT Taste gedrückt,
	 * so können Punkte auf der Zeichenfläche mittels Maus verschoben werden.
	 */
	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_SHIFT) {
			setMovePoints(true);
		}
	}

	/**
	 * Methode zum Deaktivieren des movePoints-Flag. Nachdem die SHIFT Taste losgelassen wurde,
	 * können keine Punkte mehr verschoben werden.
	 */
	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_SHIFT) {
			setMovePoints(false);
		}	
	}
	
	@Override
	public void keyTyped(KeyEvent e){}

}
