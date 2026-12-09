package com.mycompany.audiovisual;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class VentanaAudiovisual extends JFrame {

    private JComboBox<String> cmbTipo;
    private JTextField txtId;
    private JTextField txtTitulo;
    private JTextField txtAnio;
    private JTextField txtGenero;
    private JTextArea txtResultados;

    private Cliente cliente = new Cliente();

    public VentanaAudiovisual() {

        setTitle("Fideflix - Gestion de audiovisuales");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        cmbTipo = new JComboBox<>(
                new String[]{"pelicula", "documental", "serie"});

        txtId = new JTextField();
        txtTitulo = new JTextField();
        txtAnio = new JTextField();
        txtGenero = new JTextField();

        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));

        formulario.add(new JLabel("Tipo:"));
        formulario.add(cmbTipo);

        formulario.add(new JLabel("ID:"));
        formulario.add(txtId);

        formulario.add(new JLabel("Titulo:"));
        formulario.add(txtTitulo);

        formulario.add(new JLabel("Anio:"));
        formulario.add(txtAnio);

        formulario.add(new JLabel("Genero:"));
        formulario.add(txtGenero);

        JButton btnCrear = new JButton("Crear");
        JButton btnConsultar = new JButton("Consultar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnAtras = new JButton("Atras");

        JPanel botones = new JPanel(new FlowLayout());

        botones.add(btnCrear);
        botones.add(btnConsultar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnAtras);

        txtResultados = new JTextArea();
        txtResultados.setEditable(false);

        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);

        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(txtResultados), BorderLayout.CENTER);

        btnCrear.addActionListener(e -> crear());
        btnConsultar.addActionListener(e -> consultar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnAtras.addActionListener(e -> dispose());
    }

    private String obtenerTipo() {
        return (String) cmbTipo.getSelectedItem();
    }

    private void validarCampos() {

        String titulo = txtTitulo.getText().trim();
        String genero = txtGenero.getText().trim();

        if (titulo.isEmpty() || genero.isEmpty()
                || txtAnio.getText().isBlank()) {
            throw new IllegalArgumentException(
                    "Complete todos los campos requeridos.");
        }

        if (titulo.contains("|") || genero.contains("|")
                || titulo.contains(";") || genero.contains(";")) {
            throw new IllegalArgumentException(
                    "No utilice los caracteres | o ;");
        }
    }

    private void crear() {

        try {
            validarCampos();

            String respuesta = cliente.crearAudiovisual(
                    obtenerTipo(),
                    txtTitulo.getText().trim(),
                    Integer.parseInt(txtAnio.getText().trim()),
                    txtGenero.getText().trim());

            JOptionPane.showMessageDialog(this, respuesta);

            consultar();

        } catch (IOException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void consultar() {

        try {
            String respuesta = cliente.consultarAudiovisual(
                    obtenerTipo());

            if (respuesta == null) {
                txtResultados.setText("Sin respuesta del servidor.");
            } else {
                txtResultados.setText(
                        respuesta.replace(" ; ", "\n"));
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void actualizar() {

        try {
            validarCampos();

            String respuesta = cliente.actualizarAudiovisual(
                    obtenerTipo(),
                    Integer.parseInt(txtId.getText().trim()),
                    txtTitulo.getText().trim(),
                    Integer.parseInt(txtAnio.getText().trim()),
                    txtGenero.getText().trim());

            JOptionPane.showMessageDialog(this, respuesta);

            consultar();

        } catch (IOException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void eliminar() {

        try {
            int id = Integer.parseInt(txtId.getText().trim());

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "Desea eliminar este registro?",
                    "Confirmar eliminacion",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {

                String respuesta = cliente.eliminarAudiovisual(
                        obtenerTipo(), id);

                JOptionPane.showMessageDialog(this, respuesta);

                consultar();
            }

        } catch (IOException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}