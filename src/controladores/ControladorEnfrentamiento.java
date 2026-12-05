package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Random;

import javax.swing.JOptionPane;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorEnfrentamiento implements ActionListener {

	FramePrincipal frame;
	List<Personaje> listapersonajes;
	Personaje jugador = null;
	Personaje cpu = null;

	public ControladorEnfrentamiento(FramePrincipal frame, Personaje j, Personaje c) {
		this.frame = frame;
		this.listapersonajes = ControladorMenu.rellenarPersonajes();

		for (Personaje p : this.listapersonajes) {
			if (p.getNombre().equals(j.getNombre())) {
				this.jugador = new Personaje(p.getUrlimagen(), p.getNombre(), p.getNacionalidad(), p.getEdad(),
						p.getAltura(), p.getPeso(), p.getPotencia(), p.getVelocidad(), p.getFisico(),
						p.getDescripcion());
			}

			if (p.getNombre().equals(c.getNombre())) {
				this.cpu = new Personaje(p.getUrlimagen(), p.getNombre(), p.getNacionalidad(), p.getEdad(),
						p.getAltura(), p.getPeso(), p.getPotencia(), p.getVelocidad(), p.getFisico(),
						p.getDescripcion());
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
		

		
		
		String resultado = "Tu: " + accionJugador + " (" + valorJugador + ")   CPU: " + accionCpu + " (" + valorCpu + ")";
		frame.panelenfrentamiento.LabelInformacion.setText(resultado);
		actualizarBarras();

		if (jugador.getVida() <= 0 || cpu.getVida() <= 0) {
			frame.panelenfrentamiento.LabelKO.setText("KO");

			if (jugador.getVida() <= 0 && cpu.getVida() <= 0) {
				if (valorCpu > valorJugador) {
					JOptionPane.showMessageDialog(frame,
							"¡HAS GANADO! " + jugador.getNombre() + " derrota a " + cpu.getNombre());
				} else {
					JOptionPane.showMessageDialog(frame,
							"¡HAS PERDIDO! " + cpu.getNombre() + " derrota a " + jugador.getNombre());
				}
			} else if (cpu.getVida() <= 0) {
				JOptionPane.showMessageDialog(frame,
						"¡HAS GANADO! " + jugador.getNombre() + " derrota a " + cpu.getNombre());
			} else {
				JOptionPane.showMessageDialog(frame,
						"¡HAS PERDIDO! " + cpu.getNombre() + " derrota a " + jugador.getNombre());
			}
			frame.getContentPane().removeAll();
			frame.getContentPane().add(frame.panelprincipal);
			frame.panelprincipal.setVisible(true);
			frame.revalidate();
			frame.repaint();
			return;
		}
	}

	public void actualizarBarras() {
		System.out.println("Vida del jugador: " + jugador.getVida());
		frame.panelenfrentamiento.BarraVidaJugador.setValue(jugador.getVida());
		frame.panelenfrentamiento.LabelVidaJugador.setText("" + jugador.getVida());
		if (jugador.getEnergia() > 0) {
			frame.panelenfrentamiento.BarraEnergiaJugador.setValue(jugador.getEnergia());
			frame.panelenfrentamiento.LabelEnergiaJugador.setText("" + jugador.getEnergia());
		} else {
			frame.panelenfrentamiento.BarraEnergiaJugador.setValue(0);
			frame.panelenfrentamiento.LabelEnergiaJugador.setText("" + 0);
		}

		System.out.println("Vida del cpu: " + cpu.getVida());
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
}