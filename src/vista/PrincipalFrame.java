package vista;

import dao.IUsuarioDAO;
import dao.UsuarioDAOImpl;
import factory.VentanaFactory;
import factory.VentanaFactory.TipoVentana;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import modelo.Usuario;

public class PrincipalFrame extends JFrame {
    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;
    private IUsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    public PrincipalFrame() {
        setTitle("Clientes Registrados - Sistema");
        setSize(820, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        setContentPane(panel);

        JLabel lblTitulo = new JLabel("Clientes Registrados");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(25, 42, 86));
        lblTitulo.setBounds(30, 20, 400, 35);
        panel.add(lblTitulo);

        modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Nombre", "Apellido", "Teléfono", "Correo electrónico", "Usuario"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaUsuarios.setRowHeight(28);
        tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = tablaUsuarios.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(52, 98, 168));
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        scrollPane.setBounds(30, 70, 745, 280);
        panel.add(scrollPane);

        JButton btnNuevo = crearBoton("NUEVO", 30, new Color(36, 71, 128));
        JButton btnActualizar = crearBoton("ACTUALIZAR", 220, new Color(36, 71, 128));
        JButton btnEliminar = crearBoton("ELIMINAR", 410, new Color(180, 45, 45));
        JButton btnCerrarSesion = crearBoton("CERRAR SESIÓN", 600, new Color(52, 73, 94));

        panel.add(btnNuevo);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnCerrarSesion);

        btnNuevo.addActionListener(e -> nuevoUsuario());
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnCerrarSesion.addActionListener(e -> {
            this.dispose();
            VentanaFactory.crearVentana(TipoVentana.LOGIN).setVisible(true);
        });

        cargarTabla();
    }

    private JButton crearBoton(String texto, int x, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBounds(x, 375, 175, 42);
        return btn;
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Usuario> lista = usuarioDAO.listarTodos();
        for (Usuario u : lista) {
            modeloTabla.addRow(new Object[]{
                u.getId(),
                u.getNombre(),
                u.getApellido(),
                u.getTelefono(),
                u.getCorreo(),
                u.getNombreUsuario()
            });
        }
    }

    private void nuevoUsuario() {
        JTextField txtNombre = new JTextField();
        JTextField txtApellido = new JTextField();
        JTextField txtTelefono = new JTextField();
        JTextField txtCorreo = new JTextField();
        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JPasswordField txtConfirm = new JPasswordField();

        Object[] campos = {
            "Nombre:", txtNombre,
            "Apellido:", txtApellido,
            "Teléfono:", txtTelefono,
            "Correo electrónico:", txtCorreo,
            "Nombre de Usuario:", txtUser,
            "Contraseña:", txtPass,
            "Confirmar Contraseña:", txtConfirm
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Nuevo Usuario", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            String nom = txtNombre.getText().trim();
            String ape = txtApellido.getText().trim();
            String tel = txtTelefono.getText().trim();
            String cor = txtCorreo.getText().trim();
            String usr = txtUser.getText().trim();
            String pas = new String(txtPass.getPassword()).trim();
            String con = new String(txtConfirm.getPassword()).trim();

            if (nom.isEmpty() || ape.isEmpty() || tel.isEmpty() || cor.isEmpty() || usr.isEmpty() || pas.isEmpty() || con.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!pas.equals(con)) {
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Usuario u = new Usuario(0, usr, nom, ape, tel, cor, pas);
            if (usuarioDAO.registrar(u)) {
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Usuario agregado correctamente.");
            }
        }
    }

    private void actualizarUsuario() {
        int fila = tablaUsuarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla para actualizar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        JTextField txtNombre = new JTextField(modeloTabla.getValueAt(fila, 1).toString());
        JTextField txtApellido = new JTextField(modeloTabla.getValueAt(fila, 2).toString());
        JTextField txtTelefono = new JTextField(modeloTabla.getValueAt(fila, 3).toString());
        JTextField txtCorreo = new JTextField(modeloTabla.getValueAt(fila, 4).toString());
        JTextField txtUser = new JTextField(modeloTabla.getValueAt(fila, 5).toString());

        Object[] campos = {
            "Nombre:", txtNombre,
            "Apellido:", txtApellido,
            "Teléfono:", txtTelefono,
            "Correo electrónico:", txtCorreo,
            "Nombre de Usuario:", txtUser
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Actualizar Usuario", JOptionPane.OK_CANCEL_OPTION);
        if (opcion == JOptionPane.OK_OPTION) {
            String nom = txtNombre.getText().trim();
            String ape = txtApellido.getText().trim();
            String tel = txtTelefono.getText().trim();
            String cor = txtCorreo.getText().trim();
            String usr = txtUser.getText().trim();

            if (nom.isEmpty() || ape.isEmpty() || tel.isEmpty() || cor.isEmpty() || usr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ningún campo puede quedar vacío.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Usuario u = new Usuario(id, usr, nom, ape, tel, cor, "");
            if (usuarioDAO.actualizar(u)) {
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente.");
            }
        }
    }

    private void eliminarUsuario() {
        int fila = tablaUsuarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        String usuario = modeloTabla.getValueAt(fila, 5).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Seguro que deseas eliminar al usuario '" + usuario + "'?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (usuarioDAO.eliminar(id)) {
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
            }
        }
    }
}