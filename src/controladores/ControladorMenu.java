package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorMenu implements ActionListener, MouseListener {

	private FramePrincipal frameprincipal;
	private List<Personaje> listapersonajes;
	private Clip clip;

	public ControladorMenu(FramePrincipal frameprincipal)
			throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		this.frameprincipal = frameprincipal;
		this.clip =  reproducirmusica();
		this.listapersonajes = rellenarPersonajes();
		this.frameprincipal.panelprincipal.BtnMusica.addActionListener(this);
		this.frameprincipal.panelprincipal.BtnModoEnfrentamiento.addActionListener(this);
		this.frameprincipal.panelprincipal.BtnModoHistoria.addActionListener(this);
		this.frameprincipal.panelprincipal.LabelInformacionPersonajes.addMouseListener(this);
		this.frameprincipal.panelprincipal.LabelManualJuego.addMouseListener(this);
		this.frameprincipal.manualjuego.LabelVolver.addMouseListener(this);

	}
	
	public ControladorMenu(FramePrincipal frameprincipal,List<Personaje>listap) {
		this.frameprincipal = frameprincipal;
		this.listapersonajes = listap;
		this.frameprincipal.panelprincipal.BtnMusica.addActionListener(this);
		this.frameprincipal.panelprincipal.BtnModoEnfrentamiento.addActionListener(this);
		this.frameprincipal.panelprincipal.BtnModoHistoria.addActionListener(this);
		this.frameprincipal.panelprincipal.LabelInformacionPersonajes.addMouseListener(this);
		this.frameprincipal.panelprincipal.LabelManualJuego.addMouseListener(this);
		this.frameprincipal.manualjuego.LabelVolver.addMouseListener(this);

	}


	@Override
	public void mouseClicked(MouseEvent arg0) {
		if (arg0.getSource() == frameprincipal.panelprincipal.LabelInformacionPersonajes) {
			frameprincipal.getContentPane().removeAll(); 
			frameprincipal.getContentPane().add(frameprincipal.paneldatospersonajes); 
			frameprincipal.paneldatospersonajes.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
			ControladorDatosPersonajes controladorpersonajes = new ControladorDatosPersonajes(this.frameprincipal,this.listapersonajes);
		}

		if (arg0.getSource() == frameprincipal.panelprincipal.LabelManualJuego) {
			frameprincipal.getContentPane().removeAll(); 
			frameprincipal.getContentPane().add(frameprincipal.manualjuego); 
			frameprincipal.manualjuego.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
			
		}
		
		if(arg0.getSource() == frameprincipal.manualjuego.LabelVolver) {
			frameprincipal.getContentPane().removeAll(); 
			frameprincipal.getContentPane().add(frameprincipal.panelprincipal); 
			frameprincipal.panelprincipal.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
		}
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {

	}

	@Override
	public void mouseExited(MouseEvent arg0) {

	}

	@Override
	public void mousePressed(MouseEvent arg0) {

	}

	@Override
	public void mouseReleased(MouseEvent arg0) {

	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == frameprincipal.panelprincipal.BtnMusica) {
			if (clip.isRunning()) {
				clip.stop();
				frameprincipal.panelprincipal.BtnMusica.setText("OFF");
			} else {
				clip.start();
				clip.loop(Clip.LOOP_CONTINUOUSLY);
				frameprincipal.panelprincipal.BtnMusica.setText("ON");
			}

		}

		if (arg0.getSource() == frameprincipal.panelprincipal.BtnModoEnfrentamiento) {
			frameprincipal.getContentPane().removeAll(); 
			frameprincipal.getContentPane().add(frameprincipal.panelpersonajes); 
			frameprincipal.panelpersonajes.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
			ControladorSeleccion controladorseleccion = new ControladorSeleccion(frameprincipal,this.listapersonajes,"Enfrentamiento");
		}

		if (arg0.getSource() == frameprincipal.panelprincipal.BtnModoHistoria) {
			frameprincipal.getContentPane().removeAll(); 
			frameprincipal.getContentPane().add(frameprincipal.panelpersonajes); 
			frameprincipal.panelpersonajes.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
			this.listapersonajes = rellenarPersonajes();
			ControladorSeleccion controladorseleccion = new ControladorSeleccion(frameprincipal,this.listapersonajes,"Historia");
		}

	}

	public static Clip reproducirmusica() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		InputStream archivomusica = ControladorMenu.class.getResourceAsStream("/recursos/MusicaFondo.wav");
		AudioInputStream audioIn = AudioSystem.getAudioInputStream(archivomusica);
		Clip clip = AudioSystem.getClip();
		clip.open(audioIn);
		clip.start();
		clip.loop(Clip.LOOP_CONTINUOUSLY);
		return clip;
	}

	public static List<Personaje> rellenarPersonajes() {
		List<Personaje> listaPersonajes = new ArrayList<>();
		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/ryu.gif", "RYU", "JAPÓN", 26, 1.75, 85, 30, 29,
				31,
				"Luchador entrenado por Gouken famoso por su potente Hadoken, golpe ganador con el que derrotó a Sagat en el primer torneo y lo hirió gravemente.",true));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/ken.gif", "KEN", "EEUU", 25, 1.75, 86, 32, 31,
				27,
				"Descendiente de una rica familia estadounidense, su padre pagó para formarle en kárate. Discípulo de Gouken igual que Ryu pretende ser el mejor luchador del mundo, por encima de Ryu.",true));

	
		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/guile.gif", "GUILE", "EEUU", 42, 1.85, 100, 34,
				25, 31,
				"Ingresa al torneo para poner a M.Bison bajo custodia por ser el asesino de su mejor amigo Charlie, sólo la victoria sobre el mismo le hará enfrentarse a él y poder derrotarlo.",true));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/chun-li.gif", "CHUN-LI", "CHINA", 19, 1.65, 58,
				20, 35, 35,
				"Artista marcial experta y oficial de la Interpol. Sin descanso, ella busca venganza por la muerte de su padre a manos del líder de la organización criminal Shadaloo, M.Bison.",true));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/ehonda.gif", "HONDA", "JAPÓN", 40, 1.89, 170,
				40, 20, 30,
				"Luchador de sumo profesional de Japón que entra al torneo para demostrar que el sumo es el mejor estilo de lucha del mundo por lo que retará a todo el que pretenda enfrentarse a él.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/dhalsim.gif", "DHALSIM", "INDIA", 58, 1.76, 65,
				27, 34, 29,
				"Pacifista pero entró a un torneo de lucha para recaudar dinero para su aldea empobrecida. Ha dedicado su vida a la meditación lo que le permite expulsar fuego por la boca y estirar su cuerpo.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/blanka.gif", "BLANKA", "BRASIL", 27, 1.84, 98,
				29, 34, 27,
				"Hombre brasileño cuyo cuerpo ha sido infectado con demasiada clorofila proveniente de las selvas donde vive. Es famoso por su movimiento especial eléctrico y sus movimientos rodantes.",true));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/vega.gif", "VEGA", "ESPAÑA", 24, 1.86, 80, 27,
				39, 24,
				"Luchador español contratado por Shadaloo que utiliza un estilo de lucha muy particular en el que mezcla una rápida habilidad de esquiva parecida a la esgrima con una potente garra.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/zangief.gif", "ZANGIEF", "RUSIA", 44, 2.13, 160,
				38, 22, 30,
				"Luchador ruso acostumbrado a entrenar con grandes osos. Es un luchador lento, pero si logra agarrarte, estás acabado. Ingresa al evento por motivos económicos.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/deejay.gif", "DEEJAY", "JAMAICA", 31, 1.89, 87,
				28, 28, 34,
				"Cantante que se interesó en un torneo de lucha como medio para ganar popularidad. Su fortaleza viene de un desastre en un concierto que le hizo ganar una onda expansiva en sus puños.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/thawk.gif", "THAWK", "MEXICO", 39, 2.06, 112,
				36, 24, 30,
				"Ingresa al torneo para vengar a sus compatriotas indios nativos, ya que M.Bison destruyó su asentamiento por el oro y la cantidad de riquezas que poseían.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/cammy.gif", "CAMMY", "REINO UNIDO", 26, 1.68,
				65, 23, 40, 27,
				"Tiene algunos lazos misteriosos con M.Bison, es una especialista de las fuerzas especiales del ejército británico conocido como Delta Red.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/balrog.gif", "BALROG", "EEUU", 35, 1.98, 118,
				39, 24, 27,
				"Ex boxeador profesional que trabaja bajo las órdenes de M.Bison en la organización criminal de Shadaloo. Lucha pura y exclusivamente con los puños.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/sagat.gif", "SAGAT", "TAILANDIA", 49, 2.25, 150,
				37, 31, 22,
				"Integrante de Shadaloo, ingresa al torneo por venganza contra Ryu que años antes en una pelea le causó la cicatriz que tiene en el pecho.",false));

		listaPersonajes.add(new Personaje("/recursos/imagenespersonajes/mbison.gif", "MBISON", "DESCONOCIDA", 51, 2.10,
				115, 34, 32, 34,
				"Líder de la organización criminal de Shadaloo. Es el organizador principal del torneo, aunque realmente es una tapadera, es un contrabandista de armas y drogas cegado por el poder.",false));

		return listaPersonajes;
	}
	
	
	
	public static void abrirmenu(FramePrincipal principal) {
		principal.panelprincipal.setVisible(true);
		principal.panelprincipal.setOpaque(true);
		principal.panelprincipal.setEnabled(true);
	}
	
	public static void cerrarmanual(FramePrincipal principal) {
		principal.manualjuego.setVisible(false);
		principal.manualjuego.setOpaque(false);
		principal.manualjuego.setEnabled(false);
		}
		
		public static void abrirmanual(FramePrincipal principal) {
			principal.manualjuego.setVisible(true);
			principal.manualjuego.setOpaque(true);
			principal.manualjuego.setEnabled(true);
		}
}
