// @author Alejandra Lozada
package com.example.vista;

import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;

import com.example.modelo.multasVO;
import com.example.controlador.multasDAO;
import com.example.controlador.sesion;

public class menu {

    // Esta clase se encarga de crear la interfaz gráfica principal del sistema, los
    // menús y submenús
    // vincula las acciones del usuario con las funcionalidades del sistema
    // (cargar, listar, editar, borrar y consultar multas).

    public static void crearYMostrarGUI() {
        // Muestra el formulario para cargar una nueva infracción.
        // Permite ingresar los datos de la multa, valida la información
        // mediante expresiones regulares y guarda el registro en la base
        // de datos asociándolo al usuario logueado.

        JFrame frame = new JFrame("Sistema de Infracciones");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);

        // Imagen de fondo
        ImageIcon originalIcon = new ImageIcon(menu.class.getResource("/imagenes/fondo2.jpg"));
        final Image imagenOriginal = originalIcon.getImage();

        JLabel fondo = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagenOriginal, 0, 0, getWidth(), getHeight(), this);
            }
        };

        fondo.setBounds(0, 0, frame.getWidth(), frame.getHeight());
        frame.setLayout(null);
        frame.add(fondo);

        JLayeredPane lp = frame.getLayeredPane();
        lp.add(fondo, new Integer(Integer.MIN_VALUE));

        // Panel principal

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setOpaque(false);
        frame.setContentPane(panelPrincipal);

        // Barra de menú

        JMenuBar menuBar = new JMenuBar();

        JMenu menuMultas = new JMenu("Infracciones");
        menuMultas.setFont(new Font("new tinement roman", Font.BOLD, 20));// realizar la fuente
        menuMultas.setForeground(new Color(25, 25, 112)); // regular color azul oscuro
        menuMultas.setBackground(new Color(176, 196, 222)); // color azul claro

        JMenuItem itemcargarMultas = new JMenuItem("Cargar Infracciones");
        JMenuItem itemlistarMultas = new JMenuItem("Listar Infracciones");
        JMenuItem itemborrarMultas = new JMenuItem("Borrar Infracciones");
        JMenuItem itemeditarMultas = new JMenuItem("Editar Infracciones");
        JMenuItem itemMultasExistentes = new JMenuItem("Multas Existentes");

        itemcargarMultas.addActionListener(e -> mostrarFormularioMultas());
        itemlistarMultas.addActionListener(e -> listarMultasEnVentana());
        itemborrarMultas.addActionListener(e -> BorrarMultasEnVentana());
        itemeditarMultas.addActionListener(e -> EditarMultasEnVentana());
        itemMultasExistentes.addActionListener(e -> mostrarMultasExistentes());

        menuMultas.add(itemcargarMultas);
        menuMultas.add(itemlistarMultas);
        menuMultas.add(itemborrarMultas);
        menuMultas.add(itemeditarMultas);
        menuMultas.add(itemMultasExistentes);

        JMenu menuArchivos = new JMenu("Acciones");
        // color, fuente, tamaño
        menuArchivos.setFont(new Font("new tinement roman", Font.BOLD, 20));// realizar la fuente
        menuArchivos.setForeground(new Color(25, 25, 112)); // regular color azul oscuro
        menuArchivos.setBackground(new Color(176, 196, 222)); // color azul claro
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivos.add(itemSalir);
        JMenu menuAlumno = new JMenu("Alumno");
        menuAlumno.setFont(new Font("new tinement roman", Font.BOLD, 20));// realizar la fuente
        menuAlumno.setForeground(new Color(25, 25, 112)); // regular color azul oscuro  
        menuAlumno.setBackground(new Color(176, 196, 222)); // color azul claro
        JMenuItem itemAlumno = new JMenuItem("Alejandra Lozada"); 
        menuAlumno.add(itemAlumno);

        menuBar.add(menuMultas);
        menuBar.add(menuArchivos);
        menuBar.add(menuAlumno);

        frame.setJMenuBar(menuBar);
        frame.setVisible(true);

        // Control de cierre de ventana
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e) {
                revisarAntesDeSalir();
            }
        });
    }

    // Muestra el formulario para cargar nuevas multas 
    private static void mostrarFormularioMultas() {

        JFrame frameMultas = new JFrame("Cargar Infracciones");
        frameMultas.setSize(500, 650);
        frameMultas.setLocationRelativeTo(null);

        // contenedor principal
        JPanel contenedor = new JPanel(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel lblfecha = new JLabel("Fecha:   AAAA-MM-DD");
        JTextField txtfecha = new JTextField();

        JTextField txtPatente = new JTextField();
        JLabel lblPatente = new JLabel("Patente:");

        JTextField txtcalle = new JTextField();
        JLabel lblcalle = new JLabel("Calle:");

        JTextField txtaltura = new JTextField();
        JLabel lblaltura = new JLabel("Altura:");

        JTextField txtvelocidadP = new JTextField();
        JLabel lblvelocidadP = new JLabel("Velocidad Permitida:  (Km/h)");

        JTextField txtvelocidadR = new JTextField();
        JLabel lblvelocidadR = new JLabel("Velocidad Registrada:    (Km/h)");

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {

            String fecha = txtfecha.getText().trim();
            String patente = txtPatente.getText().trim();
            String calle = txtcalle.getText().trim();
            String altura = txtaltura.getText().trim();
            String velocidadP = txtvelocidadP.getText().trim();
            String velocidadR = txtvelocidadR.getText().trim();

            // Expresiones Regulares
            String regexFecha = "^\\d{4}([-/])\\d{2}\\1\\d{2}$";
            String regexPatente = "^(" +
                    "[A-Z]{3}\\d{3}" +
                    "|" +
                    "[A-Z]{2}\\d{3}[A-Z]{2}" +
                    "|" +
                    "\\d{3}[A-Z]{3}" +
                    "|" +
                    "[A-Z]\\d{3}[A-Z]{3}" +
                    ")$";
            String regexCalle = "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9 ]{2,50}$";
            String regexAltura = "^\\d{1,5}$";
            String regexVelocidad = "^\\d{1,3}$";

            // Validaciones
            if (!fecha.matches(regexFecha)) {
                JOptionPane.showMessageDialog(frameMultas, "La fecha debe tener el formato AAAA-MM-DD o AAAA/MM/DD");
                txtfecha.setBackground(Color.yellow);
                txtfecha.requestFocusInWindow();
                return;
            } else {
                txtfecha.setBackground(Color.white);
            }

            if (!patente.matches(regexPatente)) {
                JOptionPane.showMessageDialog(frameMultas, "Patente inválida, formato incorrecto");
                txtPatente.setBackground(Color.yellow);
                txtPatente.requestFocusInWindow();
                return;
            } else {
                txtPatente.setBackground(Color.white);
            }

            if (!calle.matches(regexCalle)) {
                JOptionPane.showMessageDialog(frameMultas, "La calle solo puede contener letras, números y espacios");
                txtcalle.setBackground(Color.yellow);
                txtcalle.requestFocusInWindow();
                return;
            } else {
                txtcalle.setBackground(Color.white);
            }

            if (!txtaltura.getText().trim().matches(regexAltura)) {
                JOptionPane.showMessageDialog(frameMultas, "La altura debe ser numérica de entre 1 y 5 dígitos");
                txtaltura.setBackground(Color.yellow);
                txtaltura.requestFocusInWindow();
                return;
            } else {
                txtaltura.setBackground(Color.white);
            }

            if (!txtvelocidadR.getText().trim().matches(regexVelocidad)) {
                JOptionPane.showMessageDialog(frameMultas,"La velocidad registrada debe ser numérica de entre 1 y 3 dígitos");
                txtvelocidadR.setBackground(Color.yellow);
                txtvelocidadR.requestFocusInWindow();
                return;
            } else {
                txtvelocidadR.setBackground(Color.white);
            }

            if (!txtvelocidadP.getText().trim().matches(regexVelocidad)) {
                JOptionPane.showMessageDialog(frameMultas,"La velocidad permitida debe ser numérica de entre 1 y 3 dígitos");
                txtvelocidadP.setBackground(Color.yellow);
                txtvelocidadP.requestFocusInWindow();
                return;
            } else {
                txtvelocidadP.setBackground(Color.white);
            }

            multasVO multas = new multasVO();

            multas.setFecha(txtfecha.getText().trim());
            multas.setPatente(txtPatente.getText().trim());
            multas.setCalle(txtcalle.getText().trim());
            multas.setAltura(Integer.parseInt(altura));
            multas.setVel_permitida(Integer.parseInt(velocidadP));
            multas.setVel_registrada(Integer.parseInt(velocidadR));
            multas.setId_usuario(sesion.idUsuarioLogueado); // guardar id_usuario

            multasDAO dao = new multasDAO();
            int id = dao.insertarMulta(multas);

            if (id > 0) {
                JOptionPane.showMessageDialog(frameMultas,"Multa guardada correctamente. ID: " + id);
            } else {
                JOptionPane.showMessageDialog(frameMultas,"Error: velocidad registrada sin infracción");
            }

            frameMultas.dispose();
        });

        panel.add(lblfecha);
        panel.add(txtfecha);
        panel.add(lblPatente);
        panel.add(txtPatente);
        panel.add(lblcalle);
        panel.add(txtcalle);
        panel.add(lblaltura);
        panel.add(txtaltura);
        panel.add(lblvelocidadP);
        panel.add(txtvelocidadP);
        panel.add(lblvelocidadR);
        panel.add(txtvelocidadR);

        panel.add(new JLabel());
        panel.add(btnGuardar);

        JLabel lblAutor = new JLabel("Alejandra Lozada");
        lblAutor.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAutor.setFont(new Font("Arial", Font.BOLD, 12));

        contenedor.add(panel, BorderLayout.CENTER);
        contenedor.add(lblAutor, BorderLayout.SOUTH);

        frameMultas.add(contenedor);
        frameMultas.setVisible(true);
    }

    // Muestra el listado de multas cargadas
    // Recupera los datos desde la base de datos y los presenta en una tabla
    private static void listarMultasEnVentana() {

        JFrame frameLista = new JFrame("Listado de Multas");
        frameLista.setSize(800, 400);
        frameLista.setLocationRelativeTo(null);

        multasDAO dao = new multasDAO();
        ArrayList<multasVO> lista = dao.leerMultas(null);

        String[] columnas = {
                "ID", "Fecha", "Patente", "Calle", "Altura",
                "Vel Permitida", "Vel Registrada", "Valor Multa", "Usuario"
        };

        Object[][] datos = new Object[lista.size()][9];

        for (int i = 0; i < lista.size(); i++) {
            multasVO m = lista.get(i);
            datos[i][0] = m.getId_multa();
            datos[i][1] = m.getFecha();
            datos[i][2] = m.getPatente();
            datos[i][3] = m.getCalle();
            datos[i][4] = m.getAltura();
            datos[i][5] = m.getVel_permitida();
            datos[i][6] = m.getVel_registrada();
            datos[i][7] = m.getValor_multa();
            datos[i][8] = m.getUsuario();
        }

        JTable tabla = new JTable(datos, columnas);
        JLabel lblAutor = new JLabel("Alejandra Lozada");
        lblAutor.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAutor.setFont(new Font("Arial", Font.BOLD, 12));

        frameLista.add(lblAutor, BorderLayout.SOUTH);
        frameLista.add(new JScrollPane(tabla));
        frameLista.setVisible(true);
    }

    // Permite eliminar una multa existente.
    // Solicita al usuario el ID de la multa y la elimina de la base de datos
    private static void BorrarMultasEnVentana() {

        String idTexto = JOptionPane.showInputDialog("Ingrese ID de la multa a borrar");
        if (idTexto == null)
            return;

        multasDAO dao = new multasDAO();
        int borrado = dao.borrarMulta(Integer.parseInt(idTexto));

        if (borrado > 0) {
            JOptionPane.showMessageDialog(null, "Multa borrada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo borrar la multa");
        }
        
    }

    // Permite modificar los datos de una multa existente.
    // Valida los datos ingresados y actualiza el registro en la base
    private static void EditarMultasEnVentana() {

        JFrame frameEditar = new JFrame("Editar Multa");
        frameEditar.setSize(500, 600);
        frameEditar.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel lblId = new JLabel("ID de Multa:");
        JTextField txtId = new JTextField();

        JLabel lblfecha = new JLabel("Fecha:   (AAAA-MM-DD)");
        JTextField txtfecha = new JTextField();

        JTextField txtPatente = new JTextField();
        JLabel lblPatente = new JLabel("Patente:");

        JTextField txtcalle = new JTextField();
        JLabel lblcalle = new JLabel("Calle:");

        JTextField txtaltura = new JTextField();
        JLabel lblaltura = new JLabel("Altura:");

        JTextField txtvelocidadP = new JTextField();
        JLabel lblvelocidadP = new JLabel("Velocidad Permitida:   (Km/h)");

        JTextField txtvelocidadR = new JTextField();
        JLabel lblvelocidadR = new JLabel("Velocidad Registrada:    (Km/h)");

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> {
            String id = txtId.getText().trim();
            String fecha = txtfecha.getText().trim();
            String patente = txtPatente.getText().trim();
            String calle = txtcalle.getText().trim();
            String altura = txtaltura.getText().trim();
            String velocidadP = txtvelocidadP.getText().trim();
            String velocidadR = txtvelocidadR.getText().trim();

            // Expresiones Regulares
            String regexId = "^\\d+$"; // Asegura que el ID sea numérico
            String regexFecha = "^\\d{4}([-/])\\d{2}\\1\\d{2}$";
            String regexPatente = "^(" +
                    "[A-Z]{3}\\d{3}" +
                    "|" +
                    "[A-Z]{2}\\d{3}[A-Z]{2}" +
                    "|" +
                    "\\d{3}[A-Z]{3}" +
                    "|" +
                    "[A-Z]\\d{3}[A-Z]{3}" +
                    ")$";
            String regexCalle = "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9 ]{2,50}$";
            String regexAltura = "^\\d{1,5}$";
            String regexVelocidad = "^\\d{1,3}$";

            // Validaciones
            if (!id.matches(regexId)) {
                JOptionPane.showMessageDialog(frameEditar, "El ID debe ser numérico");
                txtId.setBackground(Color.yellow);
                txtId.requestFocusInWindow();
                return;
            } else {
                txtId.setBackground(Color.white);
            }

            if (!fecha.matches(regexFecha)) {
                JOptionPane.showMessageDialog(frameEditar, "La fecha debe tener el formato AAAA-MM-DD o AAAA/MM/DD");
                txtfecha.setBackground(Color.yellow);
                txtfecha.requestFocusInWindow();
                return;
            } else {
                txtfecha.setBackground(Color.white);
            }

            if (!patente.matches(regexPatente)) {
                JOptionPane.showMessageDialog(frameEditar, "Patente inválida, formato incorrecto");
                txtPatente.setBackground(Color.yellow);
                txtPatente.requestFocusInWindow();
                return;
            } else {
                txtPatente.setBackground(Color.white);
            }

            if (!calle.matches(regexCalle)) {
                JOptionPane.showMessageDialog(frameEditar, "La calle solo puede contener letras, números y espacios");
                txtcalle.setBackground(Color.yellow);
                txtcalle.requestFocusInWindow();
                return;
            } else {
                txtcalle.setBackground(Color.white);
            }

            if (!txtaltura.getText().trim().matches(regexAltura)) {
                JOptionPane.showMessageDialog(frameEditar, "La altura debe ser numérica de entre 1 y 5 dígitos");
                txtaltura.setBackground(Color.yellow);
                txtaltura.requestFocusInWindow();
                return;
            } else {
                txtaltura.setBackground(Color.white);
            }

            if (!txtvelocidadR.getText().trim().matches(regexVelocidad)) {
                JOptionPane.showMessageDialog(frameEditar,
                        "La velocidad registrada debe ser numérica de entre 1 y 3 dígitos");
                txtvelocidadR.setBackground(Color.yellow);
                txtvelocidadR.requestFocusInWindow();
                return;
            } else {
                txtvelocidadR.setBackground(Color.white);
            }

            if (!txtvelocidadP.getText().trim().matches(regexVelocidad)) {
                JOptionPane.showMessageDialog(frameEditar,
                        "La velocidad permitida debe ser numérica de entre 1 y 3 dígitos");
                txtvelocidadP.setBackground(Color.yellow);
                txtvelocidadP.requestFocusInWindow();
                return;
            } else {
                txtvelocidadP.setBackground(Color.white);
            }

            multasVO m = new multasVO();

            m.setId_multa(Integer.parseInt(id));
            m.setFecha(fecha);
            m.setPatente(patente);
            m.setCalle(calle);
            m.setAltura(Integer.parseInt(altura));
            m.setVel_permitida(Integer.parseInt(velocidadP));
            m.setVel_registrada(Integer.parseInt(velocidadR));
            m.setId_usuario(sesion.idUsuarioLogueado);

            multasDAO dao = new multasDAO();

            int valor = dao.calcularMulta(
                Integer.parseInt(velocidadP),
                Integer.parseInt(velocidadR));

            if (valor == -1) {
                JOptionPane.showMessageDialog(frameEditar,
                        "Error: la velocidad registrada no genera infracción");
                return;
            }

            m.setValor_multa(valor);

            int actualizado = dao.actualizarMulta(m);

            if (actualizado > 0) {
                JOptionPane.showMessageDialog(frameEditar,
                        "Multa actualizada correctamente. Nuevo valor: $" + valor);
                frameEditar.dispose();
            } else {
                JOptionPane.showMessageDialog(frameEditar,
                        "Error al actualizar la multa");
            }
            

        });

        panel.add(lblId);
        panel.add(txtId);
        panel.add(lblfecha);
        panel.add(txtfecha);
        panel.add(lblPatente);
        panel.add(txtPatente);
        panel.add(lblcalle);
        panel.add(txtcalle);
        panel.add(lblaltura);
        panel.add(txtaltura);
        panel.add(lblvelocidadP);
        panel.add(txtvelocidadP);
        panel.add(lblvelocidadR);
        panel.add(txtvelocidadR);

        panel.add(new JLabel());
        panel.add(btnGuardar);

        JLabel lblAutor = new JLabel("Alejandra Lozada");
        lblAutor.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAutor.setFont(new Font("Arial", Font.BOLD, 12));

        frameEditar.add(panel, BorderLayout.CENTER);
        frameEditar.add(lblAutor, BorderLayout.SOUTH);

        frameEditar.add(panel);
        frameEditar.setVisible(true);
    }

    // Indica la cantidad total de multas registradas y la suma total de sus
    // valores.
    private static void mostrarMultasExistentes() {

        JFrame frame = new JFrame("Multas Existentes");
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        multasDAO dao = new multasDAO();
        ArrayList<multasVO> lista = dao.leerMultas(null);

        int cantidad = lista.size();
        double total = 0;

        for (multasVO m : lista) {
            total += m.getValor_multa();
        }

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));

        JLabel lblCantidad = new JLabel("Cantidad de multas: " + cantidad);
        JLabel lblTotal = new JLabel("Suma total de multas: $" + total);

        lblCantidad.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotal.setHorizontalAlignment(SwingConstants.CENTER);

        lblCantidad.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));

        panel.add(lblCantidad);
        panel.add(lblTotal);

        frame.add(panel);
        frame.setVisible(true);
    }

    // método que revisa si se desea guardar los cambios antes de salir
    private static void revisarAntesDeSalir() {
        int opcion = JOptionPane.showConfirmDialog(null,
                "¿Desea guardar los cambios antes de salir?",
                "Confirmar salida",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            // guardarDatosALosArchivos(); // futuro
        } else if (opcion == JOptionPane.CANCEL_OPTION) {
            return; // No salir
        }

        System.exit(0);
    }

}
