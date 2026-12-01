
package factory;

import models.entities.Persona;

public interface PerfilAcceso {
    boolean soloDatosPropios();
    Persona getPersona();
}
