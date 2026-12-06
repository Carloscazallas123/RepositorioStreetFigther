package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.ColorConvertOp;
import javax.swing.ImageIcon;

import javax.swing.JOptionPane;
import javax.swing.Timer;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorEnfrentamiento implements ActionListener {

	FramePrincipal frame;
	List<Personaje> listapersonajes;
	String modo;
	Personaje jugador = null;
	Personaje cpu = null;
	int numeropelea;
	boolean victoria;
	int siguienteCombate;

	public ControladorEnfrentamiento(FramePrincipal frame, Personaje j, Personaje c, String modo,
			List<Personaje> lista) {
		this.frame = frame;
		this.modo = modo;
		this.listapersonajes = lista;
		frame.panelenfrentamiento.BtnAtacar.setEnabled(true);
		frame.panelenfrentamiento.BtnDefender.setEnabled(true);
		frame.panelenfrentamiento.BtnDescansar.setEnabled(true);
		for (Personaje p : this.listapersonajes) {
			if (p.getNombre().equals(j.getNombre())) {
				this.jugador = p;
			}

			if (p.getNombre().equals(c.getNombre())) {
				this.cpu = p;
			}
		}

		actualizarBarras();

		for (ActionListener al : frame.panelenfrentamiento.BtnAtacar.getActionListeners()) {
			frame.panelenfrentamiento.BtnAtacar.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnAtacar.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnDefender.getActionListeners()) {
			frame.panelenfrentamiento.BtnDefender.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnDefender.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnDescansar.getActionListeners()) {
			frame.panelenfrentamiento.BtnDescansar.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnDescansar.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnVolver.getActionListeners()) {
			frame.panelenfrentamiento.BtnVolver.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnVolver.addActionListener(this);

		frame.panelenfrentamiento.LabelKO.setText("VS");
		frame.panelenfrentamiento.LabelInformacion.setText("");
	}

	public ControladorEnfrentamiento(FramePrincipal frame, Personaje j, Personaje c, String modo, int numeropelea,
			List<Personaje> lista) {
		this.frame = frame;
		this.numeropelea = numeropelea;
		this.modo = modo;
		this.cpu = c;
		this.listapersonajes = lista;
		frame.panelenfrentamiento.BtnAtacar.setEnabled(true);
		frame.panelenfrentamiento.BtnDefender.setEnabled(true);
		frame.panelenfrentamiento.BtnDescansar.setEnabled(true);
		for (Personaje p : this.listapersonajes) {
			if (p.getNombre().equals(j.getNombre())) {
				this.jugador = p;
			}
		}
		ImageIcon iconOriginal = new ImageIcon(getClass().getResource(this.cpu.getUrlimagen()));
		Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
		this.frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(new ImageIcon(imagenRedimensionada));
		this.jugador.reiniciar();
		this.cpu.reiniciar();
		actualizarBarras();

		for (ActionListener al : frame.panelenfrentamiento.BtnAtacar.getActionListeners()) {
			frame.panelenfrentamiento.BtnAtacar.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnAtacar.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnDefender.getActionListeners()) {
			frame.panelenfrentamiento.BtnDefender.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnDefender.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnDescansar.getActionListeners()) {
			frame.panelenfrentamiento.BtnDescansar.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnDescansar.addActionListener(this);

		for (ActionListener al : frame.panelenfrentamiento.BtnVolver.getActionListeners()) {
			frame.panelenfrentamiento.BtnVolver.removeActionListener(al);
		}
		frame.panelenfrentamiento.BtnVolver.addActionListener(this);

		frame.panelenfrentamiento.LabelKO.setText("VS");
		frame.panelenfrentamiento.LabelInformacion.setText("");
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == frame.panelenfrentamiento.BtnAtacar) {
			turno("atacar");
		}
		if (e.getSource() == frame.panelenfrentamiento.BtnDefender) {
			turno("defender");
		}
		if (e.getSource() == frame.panelenfrentamiento.BtnDescansar) {
			turno("descansar");
		}

		if (e.getSource() == frame.panelenfrentamiento.BtnVolver) {
			frame.getContentPane().removeAll();
			frame.getContentPane().add(frame.panelprincipal);
			frame.panelprincipal.setVisible(true);
			frame.revalidate();
			frame.repaint();

		}
	}

	public void turno(String accionJugador) {

		if (jugador.getVida() <= 0 || cpu.getVida() <= 0) {
			frame.getContentPane().removeAll();
			frame.getContentPane().add(frame.panelprincipal);
			frame.panelprincipal.setVisible(true);
			frame.revalidate();
			frame.repaint();
			return;
		}

		int valorJugador = 0;
		int valorCpu = 0;
		String accionCpu = "";
		int numero = (int) (Math.random() * 3);

		switch (numero) {
		case 0:
			accionCpu = "atacar";
			break;
		case 1:
			accionCpu = "defender";
			break;
		case 2:
			accionCpu = "descansar";
			break;
		}

		if (accionJugador.equals("atacar")) {
			if (jugador.getEnergia() < 0) {
				System.out.println("Falta de energia");
			} else {
				valorJugador = (int) (Math.random() * jugador.getPotencia());
			}

		}
		if (accionJugador.equals("defender")) {
			if (jugador.getEnergia() <= 0) {
				System.out.println("Falta de energia");
			} else {
				valorJugador = (int) (Math.random() * jugador.getVelocidad());
			}
		}
		if (accionJugador.equals("descansar")) {
			valorJugador = (int) (Math.random() * jugador.getFisico());
		}

		if (accionCpu.equals("atacar")) {
			if (jugador.getEnergia() <= 0) {
				System.out.println("Falta de energia");
			} else {
				valorCpu = (int) (Math.random() * cpu.getPotencia());
			}
		}

		if (accionCpu.equals("defender")) {
			if (jugador.getEnergia() <= 0) {
				System.out.println("Falta de energia");
			} else {
				valorCpu = (int) (Math.random() * cpu.getVelocidad());
			}

		}
		if (accionCpu.equals("descansar")) {
			valorCpu = (int) (Math.random() * cpu.getFisico());
		}

		if (accionJugador.equals("atacar") && accionCpu.equals("atacar")) {
			if (!(jugador.getEnergia() < valorJugador)) {
				cpu.setVida(cpu.getVida() - valorJugador);
				jugador.setEnergia(jugador.getEnergia() - valorJugador);
			}
			if (!(cpu.getEnergia() < valorCpu)) {
				jugador.setVida(jugador.getVida() - valorCpu);
				cpu.setEnergia(cpu.getEnergia() - valorCpu);
			}
		}

		if (accionJugador.equals("atacar") && accionCpu.equals("defender")) {
			if (cpu.getEnergia() > valorCpu && jugador.getEnergia() > valorJugador) {
				cpu.setEnergia(cpu.getEnergia() - valorCpu / 2);
				if (valorJugador > valorCpu) {
					cpu.setVida(cpu.getVida() - (valorJugador - valorCpu));
					jugador.setEnergia(jugador.getEnergia() - valorJugador);
				}
			}
		}

		if (accionJugador.equals("atacar") && accionCpu.equals("descansar")) {
			cpu.setEnergia(cpu.getEnergia() + valorCpu);
			if (!(jugador.getEnergia() < valorJugador)) {
				cpu.setVida(cpu.getVida() - valorJugador);
				jugador.setEnergia(jugador.getEnergia() - valorJugador);
			}
		}

		if (accionJugador.equals("defender") && accionCpu.equals("atacar")) {
			jugador.setEnergia(jugador.getEnergia() - valorJugador / 2);
			if (valorCpu > valorJugador) {
				if (!(cpu.getEnergia() < valorCpu)) {
					jugador.setVida(jugador.getVida() - (valorCpu - valorJugador));
					cpu.setEnergia(cpu.getEnergia() - valorCpu);
				}
			}
		}

		if (accionJugador.equals("defender") && accionCpu.equals("defender")) {
			if (jugador.getEnergia() > valorJugador / 2) {
				jugador.setEnergia(jugador.getEnergia() - valorJugador / 2);
			}
			if (cpu.getEnergia() > valorCpu / 2) {
				cpu.setEnergia(cpu.getEnergia() - valorCpu / 2);
			}
		}

		if (accionJugador.equals("defender") && accionCpu.equals("descansar")) {
			if (jugador.getEnergia() > valorJugador / 2) {
				jugador.setEnergia(jugador.getEnergia() - valorJugador / 2);
			}
			cpu.setEnergia(cpu.getEnergia() + valorCpu);
		}

		if (accionJugador.equals("descansar") && accionCpu.equals("atacar")) {
			jugador.setEnergia(jugador.getEnergia() + valorJugador);
			if (!(cpu.getEnergia() < valorCpu)) {
				jugador.setVida(jugador.getVida() - valorCpu);
				cpu.setEnergia(cpu.getEnergia() - valorCpu);
			}
		}

		if (accionJugador.equals("descansar") && accionCpu.equals("defender")) {
			jugador.setEnergia(jugador.getEnergia() + valorJugador);
			if (cpu.getEnergia() > valorCpu / 2) {
				cpu.setEnergia(cpu.getEnergia() - valorCpu / 2);
			}
		}

		if (accionJugador.equals("descansar") && accionCpu.equals("descansar")) {
			jugador.setEnergia(jugador.getEnergia() + valorJugador);
			cpu.setEnergia(cpu.getEnergia() + valorCpu);
		}

		String resultado = "Tu: " + accionJugador + " (" + valorJugador + ")   CPU: " + accionCpu + " (" + valorCpu
				+ ")";
		frame.panelenfrentamiento.LabelInformacion.setText(resultado);
		actualizarBarras();

		if (jugador.getVida() <= 0 || cpu.getVida() <= 0) {
			frame.panelenfrentamiento.BtnAtacar.setEnabled(false);
			frame.panelenfrentamiento.BtnDefender.setEnabled(false);
			frame.panelenfrentamiento.BtnDescansar.setEnabled(false);
			victoria = false;
			frame.panelenfrentamiento.LabelKO.setText("KO");
			String resultadofinal = "";
			if (jugador.getVida() <= 0 && cpu.getVida() <= 0) {
				if (valorCpu > valorJugador) {
					frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(
							convertirAGris((ImageIcon) frame.panelenfrentamiento.LabelImagenEnemigo.getIcon()));
					resultadofinal = "¡HAS GANADO! " + jugador.getNombre() + " derrota a " + cpu.getNombre();
					frame.panelenfrentamiento.LabelInformacion.setText(resultadofinal);
					victoria = true;
				} else {
					frame.panelenfrentamiento.LabelImagenJugador.setIcon(
							convertirAGris((ImageIcon) frame.panelenfrentamiento.LabelImagenJugador.getIcon()));
					resultadofinal = "¡HAS PERDIDO! " + cpu.getNombre() + " derrota a " + jugador.getNombre();
					frame.panelenfrentamiento.LabelInformacion.setText(resultadofinal);
				}
			} else if (cpu.getVida() <= 0) {
				frame.panelenfrentamiento.LabelImagenEnemigo
						.setIcon(convertirAGris((ImageIcon) frame.panelenfrentamiento.LabelImagenEnemigo.getIcon()));
				resultadofinal = "¡HAS GANADO! " + jugador.getNombre() + " derrota a " + cpu.getNombre();
				frame.panelenfrentamiento.LabelInformacion.setText(resultadofinal);
				victoria = true;

			} else {
				frame.panelenfrentamiento.LabelImagenJugador
						.setIcon(convertirAGris((ImageIcon) frame.panelenfrentamiento.LabelImagenJugador.getIcon()));
				resultadofinal = "¡HAS PERDIDO! " + cpu.getNombre() + " derrota a " + jugador.getNombre();
				frame.panelenfrentamiento.LabelInformacion.setText(resultadofinal);
			}

			if (modo.equals("Enfrentamiento")) {
				Timer timer = new Timer(3000, e -> {
					frame.getContentPane().removeAll();
					frame.getContentPane().add(frame.panelprincipal);
					frame.panelprincipal.setVisible(true);
					frame.revalidate();
					frame.repaint();
				});
				timer.setRepeats(false);
				timer.start();
				return;
			} else if (modo.equals("Historia")) {
				siguienteCombate = numeropelea + 1;

				if (siguienteCombate > 5) {
					String mensajeFinal = "¡Felicidades! Has completado el Modo Historia";
					frame.panelenfrentamiento.LabelInformacion.setText(mensajeFinal);
					Timer timerFin = new Timer(4000, e -> {	
						desbloquearpersonajealeatorio(this.listapersonajes);
						frame.getContentPane().removeAll();
						frame.getContentPane().add(frame.panelpersonajes);
						frame.panelpersonajes.setVisible(true);
						frame.revalidate();
						frame.repaint();
						ControladorSeleccion controladorseleccion = new ControladorSeleccion(this.frame,
								this.listapersonajes, modo);
					});
					timerFin.setRepeats(false);
					timerFin.start();

				} else {
					Timer timerSiguiente = new Timer(3000, e -> {
						jugador.setVida(100);
						jugador.setEnergia(100);

						if (siguienteCombate != 5) {
							Personaje nextjugador = this.listapersonajes.get((int) (Math.random() * this.listapersonajes.size()));
							while (nextjugador.getNombre().equals("MBISON")) {
								nextjugador = this.listapersonajes.get((int) (Math.random() * this.listapersonajes.size()));
							}
							cpu = nextjugador;
						} else {
							cpu = this.listapersonajes.get((int) (Math.random() * this.listapersonajes.size()));
							while (!cpu.getNombre().equals("MBISON")) {
								cpu = this.listapersonajes.get((int) (Math.random() * this.listapersonajes.size()));
							}
							frame.panelenfrentamiento.LabelInformacion.setText("ULTIMO COMBATE");
						}

						if (victoria == true) {
							new ControladorEnfrentamiento(frame, jugador, cpu, "Historia", siguienteCombate,
									this.listapersonajes);
							return;
						} else {
							siguienteCombate = 0;
							frame.getContentPane().removeAll();
							frame.getContentPane().add(frame.panelpersonajes);
							frame.panelpersonajes.setVisible(true);
							frame.revalidate();
							frame.repaint();
							ControladorSeleccion controladorseleccion = new ControladorSeleccion(this.frame,
									this.listapersonajes, modo);

						}

					});
					timerSiguiente.setRepeats(false);
					timerSiguiente.start();
				}
				return;
			}

		}

	}

	public void actualizarBarras() {
		frame.panelenfrentamiento.BarraVidaJugador.setValue(jugador.getVida());
		frame.panelenfrentamiento.LabelVidaJugador.setText("" + jugador.getVida());
		if (jugador.getEnergia() > 0) {
			frame.panelenfrentamiento.BarraEnergiaJugador.setValue(jugador.getEnergia());
			frame.panelenfrentamiento.LabelEnergiaJugador.setText("" + jugador.getEnergia());
		} else {
			frame.panelenfrentamiento.BarraEnergiaJugador.setValue(0);
			frame.panelenfrentamiento.LabelEnergiaJugador.setText("" + 0);
		}
		frame.panelenfrentamiento.BarraVidaEnemigo.setValue(cpu.getVida());
		frame.panelenfrentamiento.LabelVidaEnemigo.setText("" + cpu.getVida());
		if (cpu.getEnergia() > 0) {
			frame.panelenfrentamiento.BarraEnergiaEnemigo.setValue(cpu.getEnergia());
			frame.panelenfrentamiento.LabelEnergiaEnemigo.setText("" + cpu.getEnergia());
		} else {
			frame.panelenfrentamiento.BarraEnergiaEnemigo.setValue(0);
			frame.panelenfrentamiento.LabelEnergiaEnemigo.setText("" + 0);
		}

	}

	public ImageIcon convertirAGris(ImageIcon iconOriginal) {
		Image image = iconOriginal.getImage();

		BufferedImage bufferedImage = new BufferedImage(image.getWidth(null), image.getHeight(null),
				BufferedImage.TYPE_INT_ARGB);

		Graphics2D g2d = bufferedImage.createGraphics();
		g2d.drawImage(image, 0, 0, null);
		g2d.dispose();

		ColorConvertOp op = new ColorConvertOp(ColorSpace.getInstance(ColorSpace.CS_GRAY), null);
		BufferedImage imagenGris = op.filter(bufferedImage, null);

		return new ImageIcon(imagenGris);
	}
	
	public void desbloquearpersonajealeatorio(List<Personaje>listapersonaje) {
	int alet = (int)(Math.random()*listapersonajes.size());
	if(listapersonaje.get(alet).isDesbloqueado() != false) {
		desbloquearpersonajealeatorio(listapersonajes);
	} else {
		listapersonaje.get(alet).setDesbloqueado(true);
		System.out.println("Personaje Desbloqueado: " + listapersonaje.get(alet).getNombre());
	}
	}
}