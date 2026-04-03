// @author Alejandra Lozada
package com.example.vista;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.*;

import com.example.controlador.usuarioDAO;
import com.example.modelo.usuarioVO;
import com.example.controlador.sesion;

public class login {
    // Método principal que inicia la aplicación.
    // Se encarga de ejecutar la creación y visualización de la GUI de Login.

    public static void main(String[] args) {
        // Crear y mostrar la ventana principal
        SwingUtilities.invokeLater(() -> {
            crearYMostrarGUILogin();
        });
    }

    // Crea y muestra la interfaz gráfica del Login.
    // Configura la ventana, los componentes, eventos y acciones de los botones.

    private static void crearYMostrarGUILogin() {

        JFrame frameLogin = new JFrame("Login al Sistema de Infracciones");
        frameLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameLogin.setSize(900, 500);
        frameLogin.setLocationRelativeTo(null);

        // Imagen de fondo
        ImageIcon icono = new ImageIcon(menu.class.getResource("/imagenes/fondologin2.jpg"));
        Image imagenFondo = icono.getImage();

        // PANEL DE FONDO
        JPanel panelFondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panelFondo.setLayout(new BorderLayout());
        frameLogin.setContentPane(panelFondo);

        // PANEL DERECHO (formulario)
        JPanel panelDerecha = new JPanel();
        panelDerecha.setOpaque(false);
        panelDerecha.setLayout(new GridBagLayout());
        panelDerecha.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        frameLogin.add(panelDerecha, BorderLayout.EAST);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // LABELS
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setForeground(Color.WHITE);
        lblClave.setFont(new Font("Arial", Font.BOLD, 16));

        // TEXTFIELDS
        JTextField txtUsuario = new JTextField();
        txtUsuario.setPreferredSize(new Dimension(200, 35));
        txtUsuario.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        txtUsuario.setBackground(new Color(255, 255, 255, 220));
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 16));

        JPasswordField txtClave = new JPasswordField();
        txtClave.setPreferredSize(new Dimension(200, 35));
        txtClave.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        txtClave.setBackground(new Color(255, 255, 255, 220));
        txtClave.setFont(new Font("Arial", Font.PLAIN, 16));

        // ORDEN DE AGREGADO
        panelDerecha.add(lblUsuario, gbc);
        gbc.gridy++;
        panelDerecha.add(txtUsuario, gbc);
        gbc.gridy++;

        panelDerecha.add(lblClave, gbc);
        gbc.gridy++;
        panelDerecha.add(txtClave, gbc);
        gbc.gridy++;

        // BOTÓN LOGIN
        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setPreferredSize(new Dimension(120, 40));
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setBackground(new Color(240, 240, 240));
        btnLogin.setFocusPainted(false);

        // ACCIÓN DEL BOTÓN
        btnLogin.addActionListener(e -> {

            String usuario = txtUsuario.getText().trim();
            String clave = new String(txtClave.getPassword()).trim();

            if (usuario.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(frameLogin,
                        "Complete usuario y clave",
                        "Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            usuarioVO usuarioLogin = new usuarioVO();
            usuarioLogin.setUsuario_sistema(usuario);
            usuarioLogin.setUsuario_clave(clave);

            usuarioDAO usuDAO = new usuarioDAO();
            int idUsuario = usuDAO.leerUsuario(usuarioLogin);

            if (idUsuario == -1) {
                JOptionPane.showMessageDialog(frameLogin,
                        "Usuario o clave incorrectos",
                        "Login inválido",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                sesion.idUsuarioLogueado = idUsuario;
                sesion.usuarioLogueado = usuario;

                frameLogin.dispose();
                menu.crearYMostrarGUI();
            }
        });

        gbc.anchor = GridBagConstraints.CENTER;
        panelDerecha.add(btnLogin, gbc);

        JButton btnAle = new JButton("ALEJANDRA LOZADA");
        btnAle.setPreferredSize(new Dimension(120, 40));
        btnAle.setFont(new Font("Arial", Font.BOLD, 10));
        btnAle.setBackground(new Color(240, 240, 240));
        btnAle.setFocusPainted(false);
        frameLogin.add(btnAle, BorderLayout.SOUTH);
        frameLogin.setVisible(true);
    }

}
