package factory;

import javax.swing.JFrame;
import models.entities.Usuario;
import views.frmMenuCliente;

public class ClienteRolFactory implements RolFactory {
    @Override
    public JFrame crearMenu(Usuario usuario) {
        return new frmMenuCliente(usuario);
    }

    @Override
    public PerfilAcceso crearPerfil(Usuario usuario) {
        return new PerfilCliente(usuario.getPersona());
    }
    
}
