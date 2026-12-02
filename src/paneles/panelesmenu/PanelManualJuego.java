package paneles.panelesmenu;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Image;

import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;

public class PanelManualJuego extends JPanel {

	private static final long serialVersionUID = 1L;
	public JLabel LabelFondo;
	public JLabel LabelTituloManual;
	public JLabel LabelTituloCombate;
	public JLabel LabelDescripcionAtacar;
	public JLabel LabelDescripcionDescansar;
	public JLabel LabelArcade;
	public JLabel LabelVolver;
	private ImageIcon iconOriginal;
	private Image imagenRedimensionada;
	private ImageIcon iconEscalado;

	/**
	 * Create the panel.
	 */
	public PanelManualJuego() {
		setBounds(0, 0, 1003, 580);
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
				+ "aleatoria que maracara el atributo de Potencia y le restará <br> esa puntuacion de visa al rival"
				+ ". Además, esa putuacion se le  <br>  restará al propio jugador a su cansancio lo que hará <br> que en algun"
				+ " momento tenga que descansar. </p> </html>");
		LabelDescripcionAtacar.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 14));
		LabelDescripcionAtacar.setBounds(12, 78, 552, 116);
		add(LabelDescripcionAtacar);

		JLabel LabelDescripcionDefensa = new JLabel(
				"<html><p><b>Defensa</b>: EL luchador intentara bloquear el golpe <br> "
						+ "del rival. Esta accion tambíen aumenta el cansancio <br> y merma al jugador,pero la mitad. Esta, "
						+ "accion verá marcada por el atributo de Velocidad   que hara que al jugador <br> pueda esquivar el golpe del oponente. <br> En ese caso "
						+ "si el jugador defiende con <br> 26 de puntuación, se aumentaŕa a 13 de cansancio.. </p> </html>");
		LabelDescripcionDefensa.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 14));
		LabelDescripcionDefensa.setBounds(12, 183, 552, 140);
		add(LabelDescripcionDefensa);

		LabelDescripcionDescansar = new JLabel(
				"<html><p><b>Descansar</b>: EL luchador recupera nivel de casnancio.Tambien se realiza "
						+ "de manera aleatoria en función del atributo del jugador. En ese caso, quedaria indefenso si el rival decide pegar.</p> </html>");
		LabelDescripcionDescansar.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 14));
		LabelDescripcionDescansar.setBounds(12, 324, 534, 87);
		add(LabelDescripcionDescansar);

		LabelArcade = new JLabel("");
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/arcade.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(330, 530, Image.SCALE_DEFAULT);
		iconEscalado = new ImageIcon(imagenRedimensionada);
		LabelArcade.setIcon(iconEscalado);
		LabelArcade.setBounds(665, 88, 338, 469);
		add(LabelArcade);
		
		LabelVolver = new JLabel("<- Volver");
		LabelVolver.setFont(new Font("FiraCode Nerd Font", Font.BOLD, 18));
		LabelVolver.setBounds(12, 519, 118, 17);
		add(LabelVolver);

		LabelFondo = new JLabel("");
		LabelFondo.setBackground(new Color(255, 190, 111));
		LabelFondo.setOpaque(true);
		LabelFondo.setBounds(0, 0, 1003, 580);
		add(LabelFondo);
		
		
	}
}
