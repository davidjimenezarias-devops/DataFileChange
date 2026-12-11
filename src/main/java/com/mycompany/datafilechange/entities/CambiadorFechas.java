/**
 *
 * @author David Jiménez
 */

package com.mycompany.datafilechange.entities;


import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class CambiadorFechas extends JFrame {
    private JTextField txtRuta;
    private JTextField txtFecha;
    private JButton btnExaminar;
    private JButton btnModificar;

    public CambiadorFechas() {
        // Configuración de la ventana principal
        setTitle("Modificador de Fecha de Archivos");
        //Imagen png de la aplicacion
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/intercambiar.png"));
        setIconImage(icon.getImage());
        setSize(550, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        // Impide redimensionar la ventana
        setResizable(false);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Componentes de la interfaz
        JLabel lblRuta = new JLabel("Archivo:");
        txtRuta = new JTextField(25);
        btnExaminar = new JButton("Buscar...");

        JLabel lblFecha = new JLabel("Nueva Fecha (AAAA-MM-DD HH:MM:SS):");
        txtFecha = new JTextField("2026-09-04 10:30:00", 20); // Valor por defecto
        btnModificar = new JButton("Modificar Fechas");

        // Añadir componentes a la ventana
        gbc.gridx = 0; gbc.gridy = 0; add(lblRuta, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; add(txtRuta, gbc);
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0; add(btnExaminar, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(lblFecha, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; add(txtFecha, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(btnModificar, gbc);

        // Acción del botón Examinar (Abrir selector de archivos)
        btnExaminar.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int seleccion = fileChooser.showOpenDialog(this);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                File archivoSeleccionado = fileChooser.getSelectedFile();
                txtRuta.setText(archivoSeleccionado.getAbsolutePath());
            }
        });

        // Acción del botón Modificar
        btnModificar.addActionListener(e -> cambiarFechasArchivo());
    }

    private void cambiarFechasArchivo() {
        String rutaString = txtRuta.getText().trim();
        String fechaString = txtFecha.getText().trim();

        if (rutaString.isEmpty() || fechaString.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Path ruta = Path.of(rutaString);
            if (!Files.exists(ruta)) {
                JOptionPane.showMessageDialog(this, "El archivo especificado no existe.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Convertir el texto ingresado en un objeto de fecha y hora
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime localDateTime = LocalDateTime.parse(fechaString, formatter);
            long millis = localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            FileTime fileTime = FileTime.fromMillis(millis);

            // Cambiar los atributos de Creación y Modificación de forma nativa
            Files.setAttribute(ruta, "basic:creationTime", fileTime);
            Files.setAttribute(ruta, "basic:lastModifiedTime", fileTime);

            JOptionPane.showMessageDialog(this, "¡Fechas modificadas con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al procesar la fecha. Usa el formato AAAA-MM-DD HH:MM:SS\nDetalle: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}