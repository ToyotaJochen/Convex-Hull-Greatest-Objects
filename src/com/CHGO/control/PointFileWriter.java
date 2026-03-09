package com.CHGO.control;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.TreeSet;

import com.CHGO.model.Point;

/**
 * Diese Klasse implementiert eine Schnittstelle zum Speichern von Punktmengen als .point Dateien.
 * Die Punkte einer Punktmenge werden dazu zeilenweise in eine vorhandene, oder neu erstellte Textdatei geschrieben.
 * 
 * 
 * @since Teil1
 *
 */
public class PointFileWriter {
	
	/**
	 * Zu speichernde Punktmenge.
	 */
	private TreeSet<Point> points;
	
	/**
	 * Spezifikation der der zu schreibenden Datei.
	 */
	private Path file;
	
	/**
	 * Der Konstruktor initialsiert ein PointFileWriter Objekt, dass die Punktmenge {@code points}
	 * in {@code path} schreibt.
	 * 
	 * @param points Zu speichernde Punktmenge
	 * @param file Pfadspezifikation der der zu schreibenden Datei
	 */
	public PointFileWriter(TreeSet<Point> points, Path file) {
		this.points = points;
		this.file = file;
	}
	
	/**
	 * Settermethode zum setzen eines alternativen Pfades, falls die Datei nicht nach
	 * ../ProPra-SS22-Basis/data geschrieben werden soll.
	 * 
	 * @param path alternativer Pfad
	 */
	public void setPath(Path path) {
		this.file = path;
	}
	
	/**
	 * Die Methode schreibt, mithilfe eines BufferedWriter, die zu speichernden Punkte 
	 * zeilenweise nach dem Schema: "X-Koordinate[Leerzeichen]Y-Koordinate" in eine .points Datei.
	 * 
	 * @see BufferedWriter
	 */
	public void writePoints() {
		try { 
		    BufferedWriter outfile = Files.newBufferedWriter(this.file);
		    for(Point p: points) {
		    	outfile.write(String.valueOf(p.getX()));
		    	outfile.write(" ");
		    	outfile.write(String.valueOf(p.getY()));
		    	outfile.newLine();
		    }
			outfile.close();
		} 
			catch(IOException e) {
			System.out.print(e.getMessage());
		} 
	}

}
