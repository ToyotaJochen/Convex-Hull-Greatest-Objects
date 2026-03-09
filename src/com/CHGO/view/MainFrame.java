package com.CHGO.view;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.CHGO.control.Controller;

/**
 * <p>Diese Klasse implmentiert das Hauptfenster der GUI. Alle Eingaben, die nicht die Zeichenfläche betreffen (DrawPanel)
 * werden von dieser Klasse umgesetzt. Dies beinhaltet insb. die DropDown Menüs, sowie die ToolBar.
 * 
 * <p>Die benutzten Icons der Toolbar sind Lizenzfrei und stammen von <a target="_blank" href="https://icons8.com">Icons8</a>
 * (siehe Quellen.txt)
 * @since Teil1
 *
 */
@SuppressWarnings("serial")
public class MainFrame extends JFrame implements ActionListener {
	
	/**
	 * Referenz auf das {@code Controller}-Objekt.
	 * Dient der Kommunikation mit den Daten.
	 */
	private Controller controller;
	
	/**
	 * Das ScrollPane, welches die Zeichenfläche enthält.
	 */
	private JScrollPane scrollPane;
	
	/**
	 * Das {@code DrawPanel}, welches die Ausgabe in der GUI zeichnet und Eingaben entgegennimmt.
	 */
	private DrawPanel panel;
	
	/**
	 * Das MenuItem zum Reset der GUI.
	 */
	private JMenuItem newItem;
	
	/**
	 * Das MenuItem für das Öffnen einer .points Datei.
	 */
	private JMenuItem openItem; 
	
	/**
	 * Das MenuItem zum Überschreiben (Speichern) der aktuellen .points Datei.
	 */
	private JMenuItem saveItem;
	
	/**
	 * Das MenuItem zum Speichern einer .points Datei (Speichern unter...).
	 */
	private JMenuItem saveAsItem;
	
	/**
	 * Das MenuItem zur Eingabe von 10 zufälligen Punkte auf der (sichtbaren) Zeichenfläche.
	 */
	private JMenuItem randomItem10;
	
	/**
	 * Das MenuItem zur Eingabe von 50 zufälligen Punkte auf der (sichtbaren) Zeichenfläche.
	 */
	private JMenuItem randomItem50;
	
	/**
	 * Das MenuItem zur Eingabe von 100 zufälligen Punkte auf der (sichtbaren) Zeichenfläche.
	 */
	private JMenuItem randomItem100;
	
	/**
	 * Das MenuItem zur Eingabe von 500 zufälligen Punkte auf der (sichtbaren) Zeichenfläche.
	 */
	private JMenuItem randomItem500;
	
	/**
	 * Das MenuItem zur Eingabe von 1000 zufälligen Punkte auf der (sichtbaren) Zeichenfläche.
	 */
	private JMenuItem randomItem1000;
	
	/**
	 * Das MenuItem zum Aufrufen der Bedienungsanleitung.
	 */
	private JMenuItem manualItem;

	private JMenuItem resultItem;
	
	/**
	 * CheckBox zur Einstellung der Anzeigeoption für das Konturpolygon.
	 */
	private JCheckBox showContourButton;
	
	/**
	 * CheckBox zur Einstellung der Anzeigeoption für die konvexe Hülle.
	 */
	private JCheckBox showHullButton;
	
	/**
	 * CheckBox zur Einstellung der Anzeigeoption für den Durchmesser.
	 */
	private JCheckBox showDiameterButton; 
	
	/**
	 * CheckBox zur Einstellung der Anzeigeoption für das größte Viereck.
	 */
	private JCheckBox showQuadrangleButton;

	/**
	 * CheckBox zur Einstellung der Anzeigeoption für das größte Dreieck.
	 */
	private JCheckBox showTriangleButton;
	
	/**
	 * Button für den Reset der GUI.
	 */
	private JButton newButton;
	
	/**
	 * Button für das Öffnen einer .points Datei.
	 */
	private JButton open;
	
	/**
	 * Button ür das überschreiben (Speichern) der aktuellen .points Datei.
	 */
	private JButton save;
	
	/**
	 * Button für das Speichern (Speichern unter..) einer .points Datei.
	 */
	private JButton saveAs;
	
	/**
	 * Button für das Auslösen einer Undo-Operation.
	 */
	private JButton undo;
	
	/**
	 * Button für das Auslösen einer Redo-Operation.
	 */
	private JButton redo;
	
	/**
	 * Textfeld für die Anzeige der aktuellen Anzahl der Punkte auf der Zeichenfläche.
	 */
	private JTextArea size;
	
	/**
	 * Textfeld zur Anzeige der aktuellen Koordinaten des Mauscursors auf der Zeichenfläche.
	 */
	private JTextArea mouseCoordinates;
	
	/**
	 * Textfeld zur Anzeige des Dateinamens der aktuell geöffneten .points Datei. 
	 * Ist keine geöffnet, wird standardmäßig "unbenannt.points" angezeigt.
	 */
	private JTextArea openFile;
	
	/**
	 * Die InfoToolBar, welche die Anzahl der Punkte, die Mauskoordinaten und den .points Dateinamen anzeigt
	 */
	JToolBar toolInfo;
	
	/**
	 * Die ToolBar zur Bedienung des Programmes.
	 */
	JToolBar toolbar;

	/**
	 * Der Aufruf des parameterlosen Konsruktors startet die GUI und somit das Pragramm.
	 * Ausserdem werden alle Komponenten des Haupfensters initialsiert.
	 */
	public MainFrame() {
		super("Convex Hull Greatest Objects");
		controller = new Controller();
		panel = new DrawPanel(this.controller, this);
		controller.setFrame(this);

		// Datei-Menu
		JMenu fileMenu = new JMenu("Datei");
		newItem = new JMenuItem("Neu");
		openItem = new JMenuItem("Öffnen"); 
		saveItem = new JMenuItem("Speichern");
		saveAsItem = new JMenuItem("Speichern unter...");
		fileMenu.add(newItem);
		fileMenu.add(openItem);
		fileMenu.add(saveItem);
		fileMenu.add(saveAsItem);
		newItem.addActionListener(this);
		openItem.addActionListener(this);
		saveItem.addActionListener(this);
		saveAsItem.addActionListener(this);

		// Anzeige Menu
		JMenu showMenu = new JMenu("Anzeige");
		resultItem = new JMenuItem("Ergebnisse");
		showMenu.add(resultItem);
		resultItem.addActionListener(this);

		
		
		// Zufallseingabe-Menu
		JMenu random = new JMenu("Eingabe");
		randomItem10 = new JMenuItem("10 Punkte");
		randomItem50 = new JMenuItem("50 Punkte");
		randomItem100 = new JMenuItem("100 Punkte");
		randomItem500 = new JMenuItem("500 Punkte");
		randomItem1000 = new JMenuItem("1000 Punkte");
		random.add(randomItem10);
		random.add(randomItem50);
		random.add(randomItem100);
		random.add(randomItem500);
		random.add(randomItem1000);
		randomItem10.addActionListener(this);
		randomItem50.addActionListener(this);
		randomItem100.addActionListener(this);
		randomItem500.addActionListener(this);
		randomItem1000.addActionListener(this);
		
		
		// Hilfe-Menu
		JMenu helpMenu = new JMenu("Hilfe");
		manualItem = new JMenuItem("Bedienungsanleitung");
		helpMenu.add(manualItem);
		manualItem.addActionListener(this);
		
		
		// Menu-Bar
		JMenuBar menuBar = new JMenuBar();
		menuBar.add(fileMenu);
		menuBar.add(random);
		menuBar.add(helpMenu);
		menuBar.add(showMenu);
		setJMenuBar(menuBar);
		
		//Toolbar zur Bedienung des Programms
		toolbar = new JToolBar(JToolBar.HORIZONTAL);
		
		//CheckBoxes
		showContourButton = new JCheckBox();
		JLabel showCountourLabel = new JLabel("Konturpolygon");
		showContourButton.setActionCommand("contour");
		showContourButton.setSelected(false);
		showContourButton.addActionListener(this);	
				
		showHullButton = new JCheckBox();		
		JLabel showHullLabel = new JLabel("Konvexe Hülle");
		showHullButton.setSelected(true);
		showHullButton.setActionCommand("hull");
		showHullButton.addActionListener(this);
		
		showDiameterButton = new JCheckBox();		
		JLabel showDiameterLabel = new JLabel("Durchmesser");
		showDiameterButton.setSelected(true);
		showDiameterButton.setActionCommand("diameter");
		showDiameterButton.addActionListener(this);
		
		showQuadrangleButton = new JCheckBox();
		JLabel showQuadrangleLabel = new JLabel("Viereck");
		showQuadrangleButton.setSelected(true);
		showQuadrangleButton.setActionCommand("quadrangle");
		showQuadrangleButton.addActionListener(this);

		showTriangleButton = new JCheckBox();
		JLabel showTriangleLabel = new JLabel("Dreieck");
		showTriangleButton.setSelected(true);
		showTriangleButton.setActionCommand("triangle");
		showTriangleButton.addActionListener(this);
		
		//Icons und Buttons
		
		URL deleteImgURL = this.getClass().getResource("icons/reset.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/delete-sign.png
	    ImageIcon deleteIcon =  new ImageIcon(deleteImgURL, "delete");
		newButton = new JButton(deleteIcon);
        newButton.setToolTipText("Zeichenfläche resetten.");
		
		URL openImgURL = this.getClass().getResource("icons/openFile.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/add-folder--v1.png
		ImageIcon openIcon =  new ImageIcon(openImgURL, "open");
		open = new JButton(openIcon);
        open.setToolTipText(".points Datei öffnen");
		
		URL	saveImgURL = this.getClass().getResource("icons/saveFile.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/save.png
		ImageIcon saveIcon =  new ImageIcon(saveImgURL, "save");
		save = new JButton(saveIcon);
        save.setToolTipText("Aktuelle Punktmenge speichern.");
		
		URL	saveAsImgURL = this.getClass().getResource("icons/saveAsFile.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/save-as.png
		ImageIcon saveAsIcon =  new ImageIcon(saveAsImgURL, "saveAs");
		saveAs = new JButton(saveAsIcon);
        saveAs.setToolTipText("Speichern unter...");
		
		URL	undoImgURL = this.getClass().getResource("icons/left.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/left-squared.png
		ImageIcon undoIcon =  new ImageIcon(undoImgURL, "undo");
		undo = new JButton(undoIcon);
        undo.setToolTipText("Die letzte Eingabe rückgängig machen");
		
		URL	redoImgURL = this.getClass().getResource("icons/right.png"); // Quelle für Icon: https://img.icons8.com/ultraviolet/40/000000/right-squared.png
		ImageIcon redoIcon =  new ImageIcon(redoImgURL, "redo");
		redo = new JButton(redoIcon);
        redo.setToolTipText("Den letzten Undo rückgängig machen.");
		
		newButton.addActionListener(this);
		open.addActionListener(this);
		save.addActionListener(this);
		saveAs.addActionListener(this);
		undo.addActionListener(this);
		redo.addActionListener(this);
		
		toolbar.setMargin(new Insets(5,5,5,5));
		toolbar.setBorderPainted(true);
		toolbar.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
		toolbar.add(newButton);
		toolbar.add(open);
		toolbar.add(save);
		toolbar.add(saveAs);
		toolbar.add(new JLabel("                  "));
		toolbar.add(showContourButton);
		toolbar.add(showCountourLabel);
		toolbar.add(showHullButton);
		toolbar.add(showHullLabel);
		toolbar.add(showDiameterButton);
		toolbar.add(showDiameterLabel);
		toolbar.add(showQuadrangleButton);
		toolbar.add(showQuadrangleLabel);
		toolbar.add(showTriangleButton);
		toolbar.add(showTriangleLabel);
		toolbar.add(new JLabel("                  "));
		toolbar.add(undo);
		toolbar.add(redo);
		toolbar.setFloatable(false);
		
		
		//ToolBar zur Ausgabe von Informationen
		toolInfo = new JToolBar(JToolBar.HORIZONTAL);
		
		size = new JTextArea();
		size.setEditable(false);
		size.setBackground(getBackground());
		JLabel sizeLabel = new JLabel("Anzahl der Punkte: ");
		
		// mouseCoordinates = new JTextArea();
		// mouseCoordinates.setEditable(false);
		// mouseCoordinates.setBackground(getBackground());
		// JLabel mouseCoordinatesLabel = new JLabel("Aktuelle Mauskoordinaten: ");
		
		openFile = new JTextArea();
		openFile.setEditable(false);
		openFile.setBackground(getBackground());
		openFile.setText("unbenannt.points");
		JLabel openFileLabel = new JLabel("Datei: ");
		
		toolInfo.setBorderPainted(true);
		toolInfo.setMargin(new Insets(5,5,5,5));
		
		toolInfo.add(sizeLabel);
		toolInfo.add(size);
		
		//toolInfo.add(mouseCoordinatesLabel);
		//toolInfo.add(mouseCoordinates);
		
		toolInfo.add(openFileLabel);
		toolInfo.add(openFile);
		
		toolInfo.setFloatable(false);
		toolInfo.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);	
		
		
		// Komposition aller Komponenten des MainFrames
		setLayout(new BorderLayout());
		scrollPane = new JScrollPane(panel);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scrollPane.getVerticalScrollBar().setUnitIncrement(10);
		scrollPane.getHorizontalScrollBar().setUnitIncrement(10);
		
		getContentPane().setLayout(new BorderLayout());
		getContentPane().add(toolbar, BorderLayout.PAGE_START);
		getContentPane().add(scrollPane, BorderLayout.CENTER);
		getContentPane().add(toolInfo, BorderLayout.PAGE_END);

		// Grundlegende Eigenschaften zur Anzeige des MainFrames
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setMinimumSize(new Dimension(1100,800));
		setLocationRelativeTo(null);
		setVisible(true);

		//controller.setFrameAndVTrans(this);
	}

	public Controller getController() {
		return this.controller;
	}
	
	/**
	 * Gettermethode zum Abfragen einer Referenz auf das JScrollPane.
	 * Dient dem Controller bei der Berechnung einer Zufallspunktmenge, 
	 * die aktuell sichtbare Fläche der Zeichenfläche zu bestimmen bzw.
	 * das Verschieben von Punkten auf den aktuell sichtbaren Bereich der Zeichenfläche zu begrenzen.
	 * 
	 * @return {@code JScrollPane} Das JScrollPane der Zeichenfläche
	 */
	public JScrollPane getScrollPane() {
		return scrollPane;
	}
	
	/**
	 * Diese Methode setzt die CheckBoxes zur Auswahl der Anzeige auf den Initialzustand zurück.
	 * Wird die "Neu" Funktion in der GUI zum Löschen der aktuellen Eingabe wird diese Methode zum
	 * Reset der Anzeige-CheckBoxes genutzt. 
	 */
	public void resetCheckBoxes() {
		showContourButton.setSelected(false);
		showHullButton.setSelected(true);
		showDiameterButton.setSelected(true);
		showQuadrangleButton.setSelected(true);
		showTriangleButton.setSelected(true);
	}
	
	/**
	 * Bei einem Reset der GUI durch die Aktion "Neu" wird der .points Dateiname zurückgesetzt.
	 */
	public void resetFileName() {
		openFile.setText("unbenannt.points");
	}
	
	/**
	 * Diese Methode gibt die aktuelle Anzahl an Punkten in der Punktmenge
	 * in der Infoleiste der GUI aus.
	 */
	public void displayPointSetSize() {
		size.setText(String.valueOf(controller.getNrOfPoints()));
	}
	
	/**
	 * Diese Methode gibt die aktuellen Mauskoordinaten in der Infoleiste der
	 * GUI aus.
	 * 
	 * @param coordinates Stringrepräsentation der aktuellen Mauskoordinaten
	 */
	// public void setCurrentCoordinates(String coordinates) {
	// 	mouseCoordinates.setText(coordinates);
	// }
	
	/**
	 * Diese Methode gibt den Namen und den Pfad der aktuell geöffneten
	 * .points Datei in der Infoleiste der GUI aus.
	 * 
	 * @param path aktuell geöffnete .points Datei
	 */
	public void displayFileName(Path path) {
		controller.setOpenFile(path);
		openFile.setText(controller.getOpenFileName().toString());
	}

	/**
	 * Diese Methode fängt alle Mauseingaben auf dem MainFrame ab und löst die
	 * entsprechenden Aktionen beim Controller oder MainPanel aus, bzw. initialisert einen
	 * Dateiauswahldialog (Öffnen, Speichern unter...).
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		// Eine vorhandene .points Datei öffnen und anzeigen.
		if(e.getSource() == openItem | e.getSource() == open) {
			FileChooserOpen chooser = new FileChooserOpen();
			int returnVal = chooser.showOpenDialog(this);
			if(returnVal == JFileChooser.APPROVE_OPTION) {
				try {
					Path file = Paths.get(chooser.getSelectedFile().getPath());
					controller.readPointsFromFile(file);
					displayFileName(file);
					panel.getUpdates();
					resetCheckBoxes();
				} catch (IOException ex) {
					ex.printStackTrace();
				}
			}
			// Änderungen an einer geöffneten .points Datei speichern.
			// Ist keine Datei geöffnet, wird die aktuelle Punktmenge
			// in ../ProPra-SS22-Basis/data/unbenannt.points gespeichert.
		} else if (e.getSource() == saveItem | e.getSource() == save) {
			if(controller.getOpenFileName() == null) { // keine Datei geöffnet
				String sep = File.separator;
				Path defaultPath = Paths.get(System.getProperty("user.dir")).getParent();
				controller.writePointsToFile(Paths.get(defaultPath + sep, "ProPra-SS22-Basis" + sep + "data" + sep + "unbenannt.points"));
			} else { // geöffnete Datei überschreiben
				controller.overwriteFile();
			}
			// Die aktuelle Punktmenge in einer neuen .points Datei speichern.	
		} else if (e.getSource() == saveAsItem | e.getSource() == saveAs) {
			FileChooserSave chooser = new FileChooserSave(); 
			int returnVal = chooser.showSaveDialog(this);
			if(returnVal == JFileChooser.APPROVE_OPTION) {
				Path path = Paths.get(chooser.getSelectedFile().toString() + ".points");
				controller.setOpenFile(path);
				controller.writePointsToFile(path);
				displayFileName(controller.getOpenFileName());
			}
			//Die aktuelle Punktmenge löschen und die GUI zurücksetzen
		} else if(e.getSource() == newItem | e.getSource() == newButton) {
			controller.clear();
			panel.resetPanel();
			panel.getUpdates();
			resetCheckBoxes();
			resetFileName();

			// Abhandeln einer Undo Operation
		} else if(e.getSource() == undo) {
			controller.undo();
			panel.getUpdates();

			// Abhandeln einer Redo Operation
		} else if(e.getSource() == redo) {
			controller.redo();
			panel.getUpdates();

			// Eingabe von zufälligen Punkten auf der Zeichenfläche
		} else if(e.getSource() == randomItem10) {
			controller.generateRandomPointSet(10);
			panel.getUpdates();
		} else if(e.getSource() == randomItem50) {
			controller.generateRandomPointSet(50);
			panel.getUpdates();
		} else if(e.getSource() == randomItem100) {
			controller.generateRandomPointSet(100);
			panel.getUpdates();
		} else if(e.getSource() == randomItem500) {
			controller.generateRandomPointSet(500);
			panel.getUpdates();
		} else if(e.getSource() == randomItem1000) {
			controller.generateRandomPointSet(1000);
			panel.getUpdates();

			// Aufruf der Bedienungsanleitung
		} else if(e.getSource() == manualItem) {
			new ManualDialog(this);
			
			// CheckBoxes zum Setzen der Anzeigeoptionen
		} else if(e.getActionCommand() == "contour") {
			panel.setContour();
		} else if(e.getActionCommand() == "hull") {
			panel.setHull();
		} else if (e.getActionCommand() == "diameter") {
			panel.setShowDiameter();
		} else if(e.getActionCommand() == "quadrangle") {
			panel.setShowQuadrangle();
		} else if (e.getActionCommand() == "triangle") {
			panel.setShowTriangle();
		} else if(e.getSource() == resultItem) {
			new ResultView(this);
		}
		

	}


}
