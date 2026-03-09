package com.CHGO.main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import propra22.interfaces.IHullCalculator;
import com.CHGO.control.HullCalculator;
import com.CHGO.view.MainFrame;
import propra22.tester.Tester;

/**
 * Diese Klasse enthält die Main-Methode für den Programmstart. 
 * 
 * Wenn der Main-Methode der Parameter "-t" übergeben wird, startet das
 * ProPra-Basis Testinterface. Ansonsten wird die GUI gestartet.
 *
 */

public class ConvexHullGreatestObjects {
	
	/**
	 * Main-Methode zum Start der Anwednung. Wird der Methode kein Parameter übergeben, 
	 * dann startet die GUI der Anwendung. Wird der Parameter "-t" übergeben, wird das 
	 * Testinterface geladen und ausgeführt. Alternativ kann zusätzlich zum Parameter "-t" 
	 * noch eine String übergeben werden, womit nur die durch den String benannte Testdatei 
	 * geladen und ausgeführt wird.
	 * 
	 * @param args - null, um die GUI zu starten, -t, -t [Test] um das Testinterface zu starten
	 */

	public static void main(String[] args) {
		if (args.length > 0 && "-t".equals(args[0])) {
			IHullCalculator calculator = new HullCalculator();
			Tester tester = new Tester(args, calculator);
			System.out.println(tester.test());
		} else
			try { // Den Code zum Setzen des Look & Feels und die Deklaration der entsprechenden Catch-Blöcke habe
				  // ich aus folgender Quelle übernommen: https://docs.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
				  // UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
				UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			}
			catch (UnsupportedLookAndFeelException e) {
				e.printStackTrace();
		    }
		    catch (ClassNotFoundException e) {
		    	e.printStackTrace();
		    }
		    catch (InstantiationException e) {
		    	e.printStackTrace();
		    }
		    catch (IllegalAccessException e) {
		    	e.printStackTrace();
			} finally {
		    	SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						new MainFrame();
					}
				});

		    }
	}

}

