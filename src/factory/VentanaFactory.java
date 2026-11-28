package factory;

import javax.swing.JFrame;
import vista.LoginFrame;
import vista.PrincipalFrame;
import vista.RegistroFrame;

public class VentanaFactory {

    public enum TipoVentana {
        LOGIN,
        REGISTRO,
        PRINCIPAL
    }

    public static JFrame crearVentana(TipoVentana tipo) {
        switch (tipo) {
            case LOGIN:
                return new LoginFrame();
            case REGISTRO:
                return new RegistroFrame();
            case PRINCIPAL:
                return new PrincipalFrame();
            default:
                throw new IllegalArgumentException("Tipo de ventana no soportado");
        }
    }
}