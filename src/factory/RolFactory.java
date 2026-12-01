package factory;

import javax.swing.JFrame;
import models.entities.Rol;
import models.entities.Usuario;

public interface RolFactory {
    JFrame crearMenu(Usuario usuario);
    PerfilAcceso crearPerfil(Usuario usuario);
    
    static RolFactory para(Usuario usuario) {
        if (usuario != null && usuario.getIdRol() == Rol.CLIENTE) {
            return new ClienteRolFactory();
        }
        return new AdministradorRolFactory();
    }
}
