package factory;

import models.entities.ItemOrden;
import models.entities.Mecanico;
import models.entities.OrdenTrabajo;
import models.entities.Producto;
import models.entities.Servicio;
import models.entities.Vehiculo;

public class OrdenFactory {
    private OrdenFactory() {}
    
    public static OrdenTrabajo crearOrden(Vehiculo vehiculo, Mecanico mecanico, String observacion, Integer idReserva) {
        return OrdenTrabajo.builder()
                .vehiculo(vehiculo.getIdVehiculo())
                .mecanico(mecanico.getIdPersona())
                .observacion(observacion)
                .reserva(idReserva)
                .build();
    }
    
    public static ItemOrden itemDeServicio(Servicio servicio) {
        return new ItemOrden(servicio.getIdServicio(), 1, servicio.getPrecioBase());
    }
    
    public static ItemOrden itemDeProducto(Producto producto, int cantidad) {
        return new ItemOrden(producto.getIdProducto(), cantidad, producto.getPrecioVenta());
    }
}
