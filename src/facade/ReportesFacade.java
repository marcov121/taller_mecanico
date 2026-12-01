package facade;

import bridge.FormatoPdf;
import bridge.FormatoReporte;
import bridge.Reporte;
import bridge.ReporteOrdenes;
import bridge.ReporteServicios;
import controllers.ReporteControlador;
import java.io.File;

public class ReportesFacade {
    public static final String ORDENES = "Órdenes de Trabajo";
    public static final String SERVICIOS = "Servicios más solicitados";
    
    private final ReporteControlador controlador = new ReporteControlador();
    private final FormatoReporte formato = new FormatoPdf();
    
    public Reporte obtenerReporte(String tipo, String desde, String hasta, String estado) {
        if (ORDENES.equals(tipo)) {
            return new ReporteOrdenes(controlador.listarOrdenesParaReporte(desde, hasta, estado), desde, hasta, estado, formato);
        }
        return new ReporteServicios(controlador.listarServiciosMasSolicitados(desde, hasta), desde, hasta, formato);
    }
    
    public File exportar(String tipo, String desde, String hasta, String estado) throws Exception {
        return obtenerReporte(tipo, desde, hasta, estado).generar();
    }
}
