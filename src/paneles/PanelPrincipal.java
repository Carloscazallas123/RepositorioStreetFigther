package paneles;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class PanelPrincipal extends JPanel {

	private static final long serialVersionUID = 1L;
	public JLabel LabelFondo;
	public JButton BtnModoHistoria;
	public JButton BtnModoEnfrentamiento;
	public JLabel LabelGif;
	public JLabel LabelLogo;
	public JLabel LabelMusica;
	public JButton BtnMusica;
	public JLabel LabelInformacionPersonajes;
	public JLabel LabelManualJuego;

	/**
	 * Create the panel.
	 */
	public PanelPrincipal() {
		setBounds(100, 100, 1003, 580);
		setLayout(null);
		
		BtnModoEnfrentamiento = new JButton("Modo Enfrentamiento");
		BtnModoEnfrentamiento.setForeground(Color.BLACK);
		BtnModoEnfrentamiento.setFont(new Font("Impact", Font.BOLD, 20));
		BtnModoEnfrentamiento.setFocusPainted(false);
		BtnModoEnfrentamiento.setBackground(new Color(255, 215, 0));
		BtnModoEnfrentamiento.setBounds(97, 238, 259, 57);
		add(BtnModoEnfrentamiento);
		
		BtnModoHistoria = new JButton("Modo Historia");
		BtnModoHistoria.setBounds(97, 157, 259, 51);
		BtnModoHistoria.setBackground(new Color(255, 215, 0));
		BtnModoHistoria.setForeground(Color.BLACK);
		BtnModoHistoria.setFocusPainted(false);
		BtnModoHistoria.setFont(new Font("Impact", Font.BOLD, 20));
		add(BtnModoHistoria);
		
		LabelGif = new JLabel("");
		LabelGif.setBounds(539, 221, 394, 324);
		ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/recursos/GifMenu.gif"));
		Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
		ImageIcon iconEscalado = new ImageIcon(imagenRedimensionada);
		LabelGif.setIcon(iconEscalado);
		add(LabelGif);
		
		LabelLogo = new JLabel("");
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/ImagenLogo.png"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(420, 220, Image.SCALE_DEFAULT);
		iconEscalado = new ImageIcon(imagenRedimensionada);
		LabelLogo.setIcon(iconEscalado);
		LabelLogo.setBounds(485, 26, 465, 324);
		add(LabelLogo);
		
		LabelMusica = new JLabel("Musica:");
		LabelMusica.setForeground(new Color(0, 0, 0));
		LabelMusica.setBounds(12, 12, 88, 17);
		LabelMusica.setFont(new Font("Impact", Font.BOLD, 20));
		add(LabelMusica);
		
		BtnMusica = new JButton("ON");
		BtnMusica.setBounds(97, 7, 82, 27);
		BtnMusica.setBackground(new Color(255, 215, 0));
		BtnMusica.setForeground(Color.BLACK);
		BtnMusica.setFocusPainted(false);
		BtnMusica.setFont(new Font("Impact", Font.BOLD, 20));
		add(BtnMusica);
		
		LabelInformacionPersonajes = new JLabel("Informacion de los Personajes");
		LabelInformacionPersonajes.setForeground(new Color(0, 0, 0));
		LabelInformacionPersonajes.setBounds(12, 46, 284, 17);
		LabelInformacionPersonajes.setFont(new Font("Dialog", Font.BOLD, 17));
		add(LabelInformacionPersonajes);
		
		LabelManualJuego = new JLabel("Manual del Juego");
		LabelManualJuego.setForeground(Color.BLACK);
		LabelManualJuego.setFont(new Font("Dialog", Font.BOLD, 17));
		LabelManualJuego.setBounds(12, 75, 284, 17);
		add(LabelManualJuego);
		
		LabelFondo = new JLabel("");
		LabelFondo.setIcon(new ImageIcon(PanelPrincipal.class.getResource("/recursos/ImagenFondo.png")));
		LabelFondo.setBounds(0, 0, 1003, 580);
		add(LabelFondo);
	}
}
