/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bridge;

import java.util.ArrayList;
import java.util.List;
import models.entities.OrdenTrabajoDetalle;

/**
 *
 * @author marco
 */
public class ReporteOrdenes extends Reporte {
    private final List<OrdenTrabajoDetalle> datos;
    private final String desde, hasta, estado;
    
    public ReporteOrdenes(List<OrdenTrabajoDetalle> datos, String desde, String hasta, String estado, FormatoReporte formato) {
        super(formato);
        this.datos = datos;
        this.desde = desde;
        this.hasta = hasta;
        this.estado = estado;
    }
    
    @Override
    public String getTitulo() {
        return "Reporte de Ordenes de Trabajo";
    }
    
    @Override
    public String getPeriodo() {
        return "Periodo: " + desde + " al " + hasta + " | Estado: " + estado;
    }
    
    @Override
    public String[] getColumnas() {
        return new String[] {"#OT", "Placa", "Cliente", "Mecánico", "Estado", "Fecha ingreso", "Total S/."};
    }
    
    @Override
    public List<Object[]> getFilas() {
        List<Object[]> filas = new ArrayList<>();
        for (OrdenTrabajoDetalle o : datos) {
            filas.add(new Object[] {
                o.getIdOrdenTrabajo(), o.getPlacaVehiculo(), o.getClienteNombreCompleto(), o.getMecanicoNombreCompleto(),
                o.getEstado(), o.getFechaIngreso(), String.format("%.2f", o.getTotal())
            });
        }
        return filas;
    }
    
    private double total() {
        return datos.stream().mapToDouble(OrdenTrabajoDetalle::getTotal).sum();
    }
    
    @Override
    public String getResumen() {
        return "TOTAL GENERAL: " + String.format("%.2f", total());
    }
    
    @Override
    public String getResumenPantalla() {
        return String.format(" %d registros | Total general: S/. %.2f", datos.size(), total());
    }
}
