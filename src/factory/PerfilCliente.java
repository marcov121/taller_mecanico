package factory;

import models.entities.Persona;

public class PerfilCliente implements PerfilAcceso {
    private final Persona persona;
    
    public PerfilCliente(Persona persona) {
        this.persona = persona;
    }

    @Override
    public boolean soloDatosPropios() {
        return true;
    }

    @Override
    public Persona getPersona() {
        return persona;
    }
}
