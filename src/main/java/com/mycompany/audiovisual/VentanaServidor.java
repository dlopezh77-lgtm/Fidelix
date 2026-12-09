package com.mycompany.audiovisual;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class VentanaServidor extends JFrame {

    private JButton btnIniciar;
    private JLabel lblEstado;
    private Servidor servidor;

    public VentanaServidor() {

        setTitle("Fideflix - Servidor");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new FlowLayout());

        lblEstado = new JLabel("Servidor detenido");

        btnIniciar = new JButton("Iniciar servidor");

        btnIniciar.addActionListener(e -> iniciarServidor());

        panel.add(lblEstado);
        panel.add(btnIniciar);

        add(panel);
    }

    private void iniciarServidor() {

        servidor = new Servidor();

        servidor.start();

        lblEstado.setText("Servidor en proceso de inicio");

        btnIniciar.setEnabled(false);

        VentanaInicioSesion ventana = new VentanaInicioSesion();
        ventana.setVisible(true);
    }
}