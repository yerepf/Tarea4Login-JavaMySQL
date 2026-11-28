package dao;

import java.util.List;
import modelo.Usuario;

public interface IUsuarioDAO {
    boolean registrar(Usuario u);
    Usuario login(String userName, String password);
    List<Usuario> listarTodos();
    boolean actualizar(Usuario u);
    boolean eliminar(int idUser);
}