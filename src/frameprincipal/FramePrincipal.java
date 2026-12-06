package frameprincipal;

import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

import controladores.ControladorMenu;
import objetos.Personaje;
import paneles.PanelEnfrentamiento;
import paneles.PanelPrincipal;
import paneles.panelesmenu.PanelDatosPersonajes;
import paneles.panelesmenu.PanelManualJuego;
import paneles.panelesmenu.PanelPersonajes;

public class FramePrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	public PanelPrincipal panelprincipal = new PanelPrincipal();
	public PanelManualJuego manualjuego = new PanelManualJuego();
	public PanelPersonajes panelpersonajes = new PanelPersonajes();
	public PanelEnfrentamiento panelenfrentamiento = new PanelEnfrentamiento();
	public PanelDatosPersonajes paneldatospersonajes = new PanelDatosPersonajes();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FramePrincipal frame = new FramePrincipal();
					ControladorMenu controladormenu = new ControladorMenu(frame);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FramePrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1003, 580);
		setTitle("Street Fighter");
		panelprincipal.setBounds(0, 0, 1003, 580);
		add(panelprincipal);
		

	}

}
