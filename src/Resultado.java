import java.util.ArrayList;

public class Resultado {
	public ArrayList<ArrayList<InversionSeleccionada>> soluciones = new ArrayList<ArrayList<InversionSeleccionada>>();
    public double rentabilidadMaxima = 0;
    

    public ArrayList<ArrayList<InversionSeleccionada>> getSoluciones() {
        return soluciones;
    }

    public double getRentabilidadMaxima() {
        return rentabilidadMaxima;
    }
}
