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
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import modelo.Usuario;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private IUsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    public LoginFrame() {
        setTitle("Login de Usuarios");
        setSize(400, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(173, 194, 224));
        panel.setLayout(null);
        setContentPane(panel);

        JLabel lblTitulo = new JLabel("LOGIN");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(25, 42, 86));
        lblTitulo.setBounds(50, 35, 300, 35);
        panel.add(lblTitulo);

        JLabel lblUser = new JLabel("Nombre de Usuario:");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUser.setBounds(50, 95, 300, 20);
        panel.add(lblUser);

        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        txtUsuario.setBounds(50, 120, 300, 40);
        panel.add(txtUsuario);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPass.setBounds(50, 175, 300, 20);
        panel.add(lblPass);

        txtContrasena = new JPasswordField();
        txtContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtContrasena.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        txtContrasena.setBounds(50, 200, 300, 40);
        panel.add(txtContrasena);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnEntrar.setBackground(new Color(52, 73, 94));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEntrar.setBounds(50, 265, 300, 42);
        panel.add(btnEntrar);

        JButton btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrarse.setForeground(new Color(25, 42, 86));
        btnRegistrarse.setContentAreaFilled(false);
        btnRegistrarse.setBorderPainted(false);
        btnRegistrarse.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrarse.setHorizontalAlignment(SwingConstants.CENTER);
        btnRegistrarse.setBounds(50, 320, 300, 30);
        panel.add(btnRegistrarse);

        btnEntrar.addActionListener(e -> iniciarSesion());
        btnRegistrarse.addActionListener(e -> {
            this.dispose();
            VentanaFactory.crearVentana(TipoVentana.REGISTRO).setVisible(true);
        });
    }

    private void iniciarSesion() {
        String user = txtUsuario.getText().trim();
        String pass = new String(txtContrasena.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "debe ingresar su usuario y contraseña, si no está registrado debe registrarse",
                "Campos vacíos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario u = usuarioDAO.login(user, pass);
        if (u != null) {
            this.dispose();
            VentanaFactory.crearVentana(TipoVentana.PRINCIPAL).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                "Usuario o contraseña incorrectos. Si no está registrado debe registrarse.",
                "Error de acceso",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaFactory.crearVentana(TipoVentana.LOGIN).setVisible(true);
        });
    }
}