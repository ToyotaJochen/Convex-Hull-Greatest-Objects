package com.CHGO.control;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.TreeSet;
import java.util.regex.*;

import com.CHGO.model.Point;
import com.CHGO.model.PointComparator;
	 		 	
/**
 * Diese Klasse implementiert eine Schnittstelle zum Einlesen von Punktmengen aus .point Dateien.
 * Die Koordinaten werden dazu zeilenweise aus der .points Datei gelesen und (lexikographisch sortiert)
 * in einem TreeSet abgelegt.
 * 
 * @since Teil1
 */	 	
public class PointFileReader {
	
	/**
	 * Regulärer Ausdruck, welcher alle Eingabezeilen, die dem Schema: 
	 * [Leerzeichen*]Ganzzahl[Leerzeichen+]Ganzzahl[Leerzeichen/Kommentar*] entsprechen, kodiert.
	 * Alle Zeilen, die nicht diesem Schema entsprechen werden beim Einlesen ignoriert.
	 */
    private Pattern pattern = Pattern.compile("\s*(-?|\\+?)(\\d+)\s+(-?|\\+?)(\\d+)((\s+.*)|(\s*))"); 
    
    /**
     * Pfadspezifikation der zu lesenden .points Datei.
     */
    private Path file;
    
    /**
     * Parametrisierter Konstruktor, welcher ein PointFileReader zum Einlesen der in "file"
     * spezifizierten Datei initialisiert.
     * 
     * @param file Spezifikation der zu lesenden .points Datei
     */
    public PointFileReader(Path file) {
        this.file = file;
    }

    /**
     * Die Methode liest die Koordinaten aus der mit this.file spezifizierten
     * .points Datei und speichert diese (lex. sortiert) in einem TreeSet und liefert
     * dieses zurück.
     * 
     * @return Die lexikographisch sortierte Menge der eingelesenen Punkte
     * @throws IOException Fehler beim Einlesen der Punkte
     */
    public TreeSet<Point> readPoints() throws IOException {
    	TreeSet<Point> pointSet = new TreeSet<Point>(new PointComparator());
    	String c;
    	try {
    		BufferedReader br = Files.newBufferedReader(file);
    		while ((c = br.readLine()) != null) {
    			Matcher matcher = pattern.matcher(c);
    			if(matcher.matches()) {
    				String[] line = c.split("\\s+");
    				int x;
    				int y;
    				
    				if (line[0] != "") { 
    					
    					// Zeile beginnt regulär mit einer Ganzzahl
						x = Integer.parseInt(String.valueOf(line[0]));
						y = Integer.parseInt(String.valueOf(line[1]));
						Point point;
						if (x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE && y >= Integer.MIN_VALUE && y <= Integer.MAX_VALUE) { // Koordinaten müssen int sein
							point = new Point(x, y);
							pointSet.add(point);
						}
						
					} else { 
						
						// Zeile beginnt mit einem oder mehreren Leerzeichen. Um eine
						// NumberFormatException, die beim Einlesen des Strings "" auftreten würde,
						// wird der erste Eintrag des String Arrays ignoriert.
						x = Integer.parseInt(String.valueOf(line[1]));
						y = Integer.parseInt(String.valueOf(line[2]));
						Point point;
						if (x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE && y >= Integer.MIN_VALUE && y <= Integer.MAX_VALUE) { // Koordinaten müssen int sein
							point = new Point(x, y);
							pointSet.add(point);
						}
					}
    			} 

    		}
    		br.close();
    	} catch (NumberFormatException e) {

    	} catch (IOException e) {
  
    	}
    	return pointSet;
    }
    
}
