package com.CHGO.view;

import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;


/**
 * Diese Klasse implementiert den Dateiauswahldialog zum
 * Speichern einer .ponts Datei.
 * 
 * @since Teil1
 *
 */
@SuppressWarnings("serial")
public class FileChooserSave extends JFileChooser {
	
	/**
	 * Plattformabhängiges Trennzeichen für Pfadangaben. 
	 */
	private static String sep = File.separator;
	
	/**
	 * Plattformabhängiges Wurzelverzeichnis.
	 */
	private static File parent = new File(System.getProperty("user.dir"));
	
	/**
	 * FileExtensionFilter für .points Files.
	 */
	private static FileNameExtensionFilter filter = new FileNameExtensionFilter("PointFiles", "points");
	
	/**
	 * Der parameterlose Konstruktor initialisert einen JFileChooser im Verzeichnis ../ProPra-SS22-Basis/data
	 * 
	 */
	public FileChooserSave() {
		super(new File(parent + sep, "ProPra-SS22-Basis" + sep + "data" + sep));
		setDialogType(JFileChooser.SAVE_DIALOG);
		setFileFilter(filter);
	}

}
