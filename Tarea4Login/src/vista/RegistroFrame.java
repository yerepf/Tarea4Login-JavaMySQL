package vista;

import dao.IUsuarioDAO;
import dao.UsuarioDAOImpl;
import factory.VentanaFactory;
import factory.VentanaFactory.TipoVentana;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import modelo.Usuario;

public class RegistroFrame extends JFrame {
    private JTextField txtNombre, txtApellido, txtUsuario, txtTelefono, txtCorreo;
    private JPasswordField txtContrasena, txtConfirmar;
    private IUsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    public RegistroFrame() {
        setTitle("Registro de Usuario");
        setSize(430, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(173, 194, 224));
        panel.setLayout(null);
        setContentPane(panel);

        JLabel lblTitulo = new JLabel("REGISTRO");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(25, 42, 86));
        lblTitulo.setBounds(45, 20, 330, 35);
        panel.add(lblTitulo);

        txtNombre = crearCampoTexto(panel, "Nombre:", 65);
        txtApellido = crearCampoTexto(panel, "Apellido:", 128);
        txtUsuario = crearCampoTexto(panel, "Nombre de Usuario:", 191);
        txtTelefono = crearCampoTexto(panel, "Número de Teléfono:", 254);
        txtCorreo = crearCampoTexto(panel, "Correo Electrónico:", 317);
        txtContrasena = crearCampoPassword(panel, "Contraseña:", 380);
        txtConfirmar = crearCampoPassword(panel, "Confirmar Contraseña:", 443);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnRegistrar.setBackground(new Color(52, 73, 94));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.setBounds(45, 515, 160, 40);
        panel.add(btnRegistrar);

        JButton btnVolver = new JButton("Volver al Login");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.setBackground(new Color(127, 140, 141));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.setBounds(215, 515, 160, 40);
        panel.add(btnVolver);

        btnRegistrar.addActionListener(e -> registrarUsuario());
        btnVolver.addActionListener(e -> {
            this.dispose();
            VentanaFactory.crearVentana(TipoVentana.LOGIN).setVisible(true);
        });
    }

    private JTextField crearCampoTexto(JPanel panel, String etiqueta, int y) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setBounds(45, y, 330, 18);
        panel.add(lbl);

        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        txt.setBounds(45, y + 20, 330, 34);
        panel.add(txt);
        return txt;
    }

    private JPasswordField crearCampoPassword(JPanel panel, String etiqueta, int y) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setBounds(45, y, 330, 18);
        panel.add(lbl);

        JPasswordField txt = new JPasswordField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        txt.setBounds(45, y + 20, 330, 34);
        panel.add(txt);
        return txt;
    }

    private void registrarUsuario() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String user = txtUsuario.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String pass = new String(txtContrasena.getPassword()).trim();
        String confirm = new String(txtConfirmar.getPassword()).trim();

        if (nombre.isEmpty()) { mostrarError("El campo 'Nombre' es obligatorio."); return; }
        if (apellido.isEmpty()) { mostrarError("El campo 'Apellido' es obligatorio."); return; }
        if (user.isEmpty()) { mostrarError("El campo 'Nombre de Usuario' es obligatorio."); return; }
        if (telefono.isEmpty()) { mostrarError("El campo 'Número de Teléfono' es obligatorio."); return; }
        if (correo.isEmpty()) { mostrarError("El campo 'Correo Electrónico' es obligatorio."); return; }
        if (pass.isEmpty()) { mostrarError("El campo 'Contraseña' es obligatorio."); return; }
        if (confirm.isEmpty()) { mostrarError("El campo 'Confirmar Contraseña' es obligatorio."); return; }

        if (!pass.equals(confirm)) {
            mostrarError("La contraseña y la confirmación de contraseña no coinciden.");
            return;
        }

        Usuario nuevo = new Usuario(0, user, nombre, apellido, telefono, correo, pass);
        if (usuarioDAO.registrar(nuevo)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado exitosamente.");
            this.dispose();
            VentanaFactory.crearVentana(TipoVentana.LOGIN).setVisible(true);
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Validación", JOptionPane.WARNING_MESSAGE);
    }
}