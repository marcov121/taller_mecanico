package bridge;

import java.util.ArrayList;
import java.util.List;
import models.entities.ReporteServicioItem;

public class ReporteServicios extends Reporte {
    private final List<ReporteServicioItem> datos;
    private final String desde, hasta;
    
    public ReporteServicios(List<ReporteServicioItem> datos, String desde, String hasta, FormatoReporte formato) {
        super(formato);
        this.datos = datos;
        this.desde = desde;
        this.hasta = hasta;
    }

    @Override
    public String getTitulo() {
        return "Servicios más solicitados";
    }

    @Override
    public String getPeriodo() {
        return "Periodo: " + desde + " al " + hasta;
    }

    @Override
    public String[] getColumnas() {
        return new String[] {"Servicio", "Veces solicitado", "Unidades", "Ingresos S/."};
    }

    @Override
    public List<Object[]> getFilas() {
        List<Object[]> filas = new ArrayList<>();
        for (ReporteServicioItem s : datos) {
            filas.add(new Object[] {
                s.getServicio(), s.getVecesSolicitado(), s.getTotalUnidades(),
                String.format("%.2f", s.getTotalIngresos())
            });
        }
        return filas;
    }
    
    private double ingresos() {
        return datos.stream().mapToDouble(ReporteServicioItem::getTotalIngresos).sum();
    }

    @Override
    public String getResumen() {
        return "TOTAL INGRESOS: " + String.format("%.2f", ingresos());
    }

    @Override
    public String getResumenPantalla() {
        long populares = datos.stream().filter(s -> s.getVecesSolicitado() > 1).count();
        return String.format(" %d servicios | %d solicitados más de 1 vez | Ingresos: S/. %.2f", datos.size(), populares, ingresos());
    }
}
