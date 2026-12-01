package frameprincipal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controladores.ControladorMenu;
import paneles.PanelPrincipal;

public class FramePrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	public PanelPrincipal panelprincipal = new PanelPrincipal();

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
		add(panelprincipal);
		

	}

}
