package paneles.panelesmenu;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelManualJuego extends JPanel {

	private static final long serialVersionUID = 1L;
	public JLabel LabelFondo;
	public JLabel LabelTituloManual;
	public JLabel LabelTituloCombate;
	public JLabel LabelDescripcionAtacar;
	public JLabel LabelDescripcionDefensa;
	public JLabel LabelDescripcionDescansar;
	public JLabel LabelEstrategia;
	public JLabel LabelArcade;
	public JLabel LabelVolver;

	public PanelManualJuego() {
		setBounds(0, 0, 1003, 580);
		setLayout(null);

		LabelTituloManual = new JLabel("Manual del Juego");
		LabelTituloManual.setFont(new Font("FiraCode Nerd Font Mono SemBd", Font.BOLD, 25));
		LabelTituloManual.setBounds(15, 10, 380, 32);
		add(LabelTituloManual);

		LabelTituloCombate = new JLabel("Funcionamiento del combate y modos");
		LabelTituloCombate.setFont(new Font("FiraCode Nerd Font Mono SemBd", Font.BOLD, 17));
		LabelTituloCombate.setBounds(15, 45, 420, 30);
		add(LabelTituloCombate);

		LabelDescripcionAtacar = new JLabel("<html><p><b>Ataque:</b> Golpeas al rival con una fuerza aleatoria basada en tu "
				+ "<b>Potencia</b> y le restas esa vida. También consume esa misma cantidad de tu <b>cansancio</b>; si no tienes "
				+ "suficiente energía, el golpe falla.</p></html>");
		LabelDescripcionAtacar.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 13));
		LabelDescripcionAtacar.setBounds(15, 78, 555, 75);
		add(LabelDescripcionAtacar);

		LabelDescripcionDefensa = new JLabel("<html><p><b>Defensa:</b> Intentas bloquear o esquivar según tu <b>Velocidad</b>. "
				+ "Si tu defensa supera o iguala el ataque rival, frenas el daño; si es menor, solo recibes la diferencia. "
				+ "Consume la <b>mitad</b> del valor de defensa (redondeada al alza) en cansancio.</p></html>");
		LabelDescripcionDefensa.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 13));
		LabelDescripcionDefensa.setBounds(15, 158, 543, 80);
		add(LabelDescripcionDefensa);

		LabelDescripcionDescansar = new JLabel("<html><p><b>Descansar:</b> Recuperas <b>cansancio</b> de forma aleatoria según "
				+ "tu <b>Físico</b>, pero quedas expuesto si el rival decide atacar en ese turno.</p></html>");
		LabelDescripcionDescansar.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 13));
		LabelDescripcionDescansar.setBounds(15, 243, 527, 65);
		add(LabelDescripcionDescansar);

		LabelEstrategia = new JLabel("<html><p><b>Modos y Estrategia:</b> En <b>Historia</b> empiezas con los 5 personajes "
				+ "principales, superas 5 rivales aleatorios y te enfrentas a <b>M.Bison</b> para desbloquear un personaje. "
				+ "En <b>Enfrentamiento</b> eliges cualquier luchador y rival. Vigila tu barra de cansancio y no apures "
				+ "ataques sin energía; alterna defensa y descanso cuando el rival sea agresivo.</p></html>");
		LabelEstrategia.setFont(new Font("FiraCode Nerd Font Med", Font.PLAIN, 13));
		LabelEstrategia.setBounds(15, 315, 527, 125);
		add(LabelEstrategia);

		LabelArcade = new JLabel("");
		if (getClass().getResource("/recursos/arcade.gif") != null) {
			ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/recursos/arcade.gif"));
			Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 520, Image.SCALE_DEFAULT);
			ImageIcon iconEscalado = new ImageIcon(imagenRedimensionada);
			LabelArcade.setIcon(iconEscalado);
		}
		LabelArcade.setBounds(633, 140, 330, 440);
		add(LabelArcade);

		LabelVolver = new JLabel("<- Volver");
		LabelVolver.setFont(new Font("FiraCode Nerd Font", Font.BOLD, 18));
		LabelVolver.setBounds(15, 515, 140, 28);
		add(LabelVolver);

		LabelFondo = new JLabel("");
		LabelFondo.setBackground(new Color(255, 190, 111));
		LabelFondo.setOpaque(true);
		LabelFondo.setBounds(0, 0, 1003, 580);
		add(LabelFondo);
	}
}
