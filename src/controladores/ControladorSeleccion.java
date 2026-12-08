package controladores;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractButton;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorSeleccion implements ActionListener {

	FramePrincipal frame;
	List<Personaje> listapersonajes;
	String modo;

	public ControladorSeleccion(FramePrincipal frame, List<Personaje> listapersonajes, String modo) {
		this.frame = frame;
		this.listapersonajes = listapersonajes;
		this.modo = modo;

		configurarListeners();
		configurarDisponibilidadPersonajes();

		for (Personaje p : this.listapersonajes) {
			p.reiniciar();
		}
	}

	private void registrarListenerUnico(AbstractButton boton) {
		for (ActionListener al : boton.getActionListeners()) {
			boton.removeActionListener(al);
		}
		boton.addActionListener(this);
	}

	private void configurarListeners() {
		registrarListenerUnico(frame.panelpersonajes.BtnRyu);
		registrarListenerUnico(frame.panelpersonajes.BtnKen);
		registrarListenerUnico(frame.panelpersonajes.BtnChunLi);
		registrarListenerUnico(frame.panelpersonajes.BtnGuile);
		registrarListenerUnico(frame.panelpersonajes.BtnBlanka);

		registrarListenerUnico(frame.panelpersonajes.BtnZangief);
		registrarListenerUnico(frame.panelpersonajes.BtnDhalsim);
		registrarListenerUnico(frame.panelpersonajes.BtnEHonda);
		registrarListenerUnico(frame.panelpersonajes.BtnCammy);
		registrarListenerUnico(frame.panelpersonajes.BtnDeejay);
		registrarListenerUnico(frame.panelpersonajes.BtnTHawk);
		registrarListenerUnico(frame.panelpersonajes.BtnBalrog);
		registrarListenerUnico(frame.panelpersonajes.BtnVega);
		registrarListenerUnico(frame.panelpersonajes.BtnSagat);
		registrarListenerUnico(frame.panelpersonajes.BtnMBison);

		registrarListenerUnico(frame.panelpersonajes.BtnSeleccionar);
		registrarListenerUnico(frame.panelpersonajes.BtnVolver);
	}

	private void configurarDisponibilidadPersonajes() {
		frame.panelpersonajes.BtnRyu.setEnabled(true);
		frame.panelpersonajes.BtnKen.setEnabled(true);
		frame.panelpersonajes.BtnChunLi.setEnabled(true);
		frame.panelpersonajes.BtnGuile.setEnabled(true);
		frame.panelpersonajes.BtnBlanka.setEnabled(true);

		boolean esEnfrentamiento = "Enfrentamiento".equals(modo);

		for (Personaje p : this.listapersonajes) {
			boolean disponible = esEnfrentamiento || p.isDesbloqueado();
			switch (p.getNombre()) {
				case "ZANGIEF":
					frame.panelpersonajes.BtnZangief.setEnabled(disponible);
					break;
				case "DHALSIM":
					frame.panelpersonajes.BtnDhalsim.setEnabled(disponible);
					break;
				case "HONDA":
					frame.panelpersonajes.BtnEHonda.setEnabled(disponible);
					break;
				case "CAMMY":
					frame.panelpersonajes.BtnCammy.setEnabled(disponible);
					break;
				case "DEEJAY":
					frame.panelpersonajes.BtnDeejay.setEnabled(disponible);
					break;
				case "THAWK":
					frame.panelpersonajes.BtnTHawk.setEnabled(disponible);
					break;
				case "BALROG":
					frame.panelpersonajes.BtnBalrog.setEnabled(disponible);
					break;
				case "VEGA":
					frame.panelpersonajes.BtnVega.setEnabled(disponible);
					break;
				case "SAGAT":
					frame.panelpersonajes.BtnSagat.setEnabled(disponible);
					break;
				case "MBISON":
					frame.panelpersonajes.BtnMBison.setEnabled(disponible);
					break;
				default:
					break;
			}
		}
	}

	private Personaje buscarRivalAleatorio(Personaje jugador, boolean excluirMBison) {
		List<Personaje> candidatos = new ArrayList<>();
		for (Personaje p : this.listapersonajes) {
			if (jugador != null && p.getNombre().equals(jugador.getNombre())) {
				continue;
			}
			if (excluirMBison && "MBISON".equals(p.getNombre())) {
				continue;
			}
			candidatos.add(p);
		}
		if (candidatos.isEmpty()) {
			return this.listapersonajes.get(0);
		}
		return candidatos.get((int) (Math.random() * candidatos.size()));
	}

	private void cargarRetratosCombate(Personaje jugador, Personaje cpu) {
		ImageIcon iconJugador = new ImageIcon(getClass().getResource(jugador.getUrlimagen()));
		Image imgJugador = iconJugador.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
		frame.panelenfrentamiento.LabelImagenJugador.setIcon(new ImageIcon(imgJugador));

		ImageIcon iconCpu = new ImageIcon(getClass().getResource(cpu.getUrlimagen()));
		Image imgCpu = iconCpu.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
		frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(new ImageIcon(imgCpu));
	}

	private void mostrarPanelEnfrentamiento() {
		frame.panelpersonajes.setVisible(false);
		frame.panelenfrentamiento.setVisible(true);
		frame.getContentPane().removeAll();
		frame.getContentPane().add(frame.panelenfrentamiento);
		frame.panelenfrentamiento.setVisible(true);
		frame.revalidate();
		frame.repaint();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();

		if (src == frame.panelpersonajes.BtnRyu) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnRyu, "ryu");
		} else if (src == frame.panelpersonajes.BtnKen) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnKen, "ken");
		} else if (src == frame.panelpersonajes.BtnChunLi) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnChunLi, "chun-li");
		} else if (src == frame.panelpersonajes.BtnGuile) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnGuile, "guile");
		} else if (src == frame.panelpersonajes.BtnBlanka) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnBlanka, "blanka");
		} else if (src == frame.panelpersonajes.BtnZangief) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnZangief, "zangief");
		} else if (src == frame.panelpersonajes.BtnDhalsim) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnDhalsim, "dhalsim");
		} else if (src == frame.panelpersonajes.BtnEHonda) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnEHonda, "honda");
		} else if (src == frame.panelpersonajes.BtnCammy) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnCammy, "cammy");
		} else if (src == frame.panelpersonajes.BtnDeejay) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnDeejay, "deejay");
		} else if (src == frame.panelpersonajes.BtnTHawk) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnTHawk, "thawk");
		} else if (src == frame.panelpersonajes.BtnBalrog) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnBalrog, "balrog");
		} else if (src == frame.panelpersonajes.BtnVega) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnVega, "vega");
		} else if (src == frame.panelpersonajes.BtnSagat) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnSagat, "sagat");
		} else if (src == frame.panelpersonajes.BtnMBison) {
			frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnMBison, "mbison");
		} else if (src == frame.panelpersonajes.BtnSeleccionar) {
			String nombre = frame.panelpersonajes.personajeMarcado;
			if (nombre == null || nombre.isBlank()) {
				JOptionPane.showMessageDialog(frame, "Selecciona un personaje primero.");
				return;
			}

			Personaje jugador = null;
			for (Personaje personaje : this.listapersonajes) {
				if (personaje.getNombre().equalsIgnoreCase(nombre)) {
					jugador = personaje;
					break;
				}
			}

			if (jugador == null) {
				return;
			}

			frame.panelpersonajes.LabelSeleccionado.setText(nombre.toUpperCase());

			if ("Enfrentamiento".equals(this.modo)) {
				Personaje cpu = buscarRivalAleatorio(jugador, false);
				cargarRetratosCombate(jugador, cpu);
				mostrarPanelEnfrentamiento();
				new ControladorEnfrentamiento(frame, jugador, cpu, "Enfrentamiento", this.listapersonajes);
			} else if ("Historia".equals(this.modo)) {
				Personaje cpu = buscarRivalAleatorio(jugador, true);
				cargarRetratosCombate(jugador, cpu);
				mostrarPanelEnfrentamiento();
				new ControladorEnfrentamiento(frame, jugador, cpu, "Historia", 1, this.listapersonajes);
			}

		} else if (src == frame.panelpersonajes.BtnVolver) {
			frame.getContentPane().removeAll();
			frame.getContentPane().add(frame.panelprincipal);
			frame.panelprincipal.setVisible(true);
			frame.revalidate();
			frame.repaint();
			new ControladorMenu(this.frame, this.listapersonajes);
		}
	}
}
