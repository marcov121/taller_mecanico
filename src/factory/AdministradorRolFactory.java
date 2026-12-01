package factory;

import javax.swing.JFrame;
import models.entities.Usuario;
import views.frmMenuPrincipal;

public class AdministradorRolFactory implements RolFactory {
    @Override
    public JFrame crearMenu(Usuario usuario) {
        return usuario != null ? new frmMenuPrincipal(usuario) : new frmMenuPrincipal();
    }

    @Override
    public PerfilAcceso crearPerfil(Usuario usuario) {
        return new PerfilAdministrador(usuario != null ? usuario.getPersona() : null);
    }
}
