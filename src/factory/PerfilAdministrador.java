package factory;

import models.entities.Persona;

public class PerfilAdministrador implements PerfilAcceso {
    private final Persona persona;
    
    public PerfilAdministrador(Persona persona) {
        this.persona = persona;
    }

    @Override
    public boolean soloDatosPropios() {
        return false;
    }

    @Override
    public Persona getPersona() {
        return persona;
    }
}
