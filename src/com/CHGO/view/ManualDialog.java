package com.CHGO.view;

import java.awt.BorderLayout;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Diese Klasse implementiert den Dialog zur Anzeige der Bedienungsanleitung.
 * @since Teil1
 *
 */
@SuppressWarnings("serial")
public class ManualDialog extends JDialog {

	/**
	 * Konstruktor zur Initialisierung und Anzeige des Hilfedialogs.
	 * 
	 * @param frame Das Hauptfenster der Anwendung
	 */
	public ManualDialog(MainFrame frame) {
		super(frame);
      
        JTextArea text = new JTextArea();
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setEditable(false);
        
        // Einlesen des Hilfetextes
		InputStream in = this.getClass().getResourceAsStream("manual.txt");
		try {
			text.read(new InputStreamReader(in), null);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		// Komposition der Komponenten und Konfiguration der Anzeige des Fensters
		JScrollPane scrollPane = new JScrollPane(text);
		add(scrollPane, BorderLayout.CENTER);	
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(850, 600);
		setTitle("Bedienungsanleitung - Convex Hull Greatest Objects");
		setModal(true); //Während die Bedienungsanleitung geöffnet wird, ist die Zeichenfläche für Eingaben gesperrt.
		setLocationRelativeTo(getOwner());
		setVisible(true);
	}
	
	
}
