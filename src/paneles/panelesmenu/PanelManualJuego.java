package paneles.panelesmenu;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Image;

import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;

public class PanelManualJuego extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel LabelFondo;
	private JLabel LabelTituloManual;
	private JLabel LabelTituloCombate;
	private JLabel LabelDescripcionAtacar;

	/**
	 * Create the panel.
	 */
	public PanelManualJuego() {
		setBounds(100, 100, 1003, 580);
		setLayout(null);
		
		LabelTituloManual = new JLabel("Manual del Juego");
		LabelTituloManual.setFont(new Font("FiraCode Nerd Font Mono SemBd", Font.BOLD, 25));
		LabelTituloManual.setBounds(12, 12, 338, 32);
		add(LabelTituloManual);
		
		LabelTituloCombate = new JLabel("Funcionamiento del combate");
		LabelTituloCombate.setBounds(12, 45, 299, 44);
		LabelTituloCombate.setFont(new Font("FiraCode Nerd Font Mono SemBd", Font.BOLD, 17));
		add(LabelTituloCombate);
		LabelDescripcionAtacar = new JLabel("<html><p><b>Ataque</b>: EL jugador pegara al rival con una fuerza<br> "
				+ "aleatoria que maracara el atributo de Potencia y le restará <br> esa puntuacion </p> </html>");
		LabelDescripcionAtacar.setBounds(12, 86, 709, 44);
		add(LabelDescripcionAtacar);
		
		LabelFondo = new JLabel("");
		LabelFondo.setBackground(new Color(255, 190, 111));
		LabelFondo.setOpaque(true);
		LabelFondo.setBounds(0, 0, 1003, 580);
		add(LabelFondo);
		ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/recursos/FondoManual.png"));
		Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(1020, 630, Image.SCALE_DEFAULT);
		ImageIcon iconEscalado = new ImageIcon(imagenRedimensionada);
	}

}
