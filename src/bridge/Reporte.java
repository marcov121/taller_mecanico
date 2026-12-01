package bridge;

import java.io.File;
import java.util.List;

public abstract class Reporte {
    protected final FormatoReporte formato;

    public Reporte(FormatoReporte formato) {
        this.formato = formato;
    }

    public abstract String getTitulo();
    public abstract String getPeriodo();
    public abstract String[] getColumnas();
    public abstract List<Object[]> getFilas();
    public abstract String getResumen();
    public abstract String getResumenPantalla();

    public File generar() throws Exception {
        return formato.exportar(getTitulo(), getPeriodo(), getColumnas(), getFilas(), getResumen());
    }
}