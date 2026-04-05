import java.util.ArrayList;
import java.time.Duration;
import java.time.Instant;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EncontrarInversionesImplementacion invertir = new EncontrarInversionesImplementacion();
		
		ArrayList<Inversion> inversiones = new ArrayList<Inversion>();
		Inversion inversion = new Inversion();
		
		inversion = new Inversion();
		inversion.nombreInversion = "A";
		inversion.montoMinimoParaInvertir= 180;
		inversion.porcentajeRentabilidad = 21;
		inversion.riesgo = 11;
		inversiones.add(inversion);
		
		inversion = new Inversion();
		inversion.nombreInversion = "B";
		inversion.montoMinimoParaInvertir= 94;
		inversion.porcentajeRentabilidad = 20;
		inversion.riesgo = 12;
		inversiones.add(inversion);
		
		inversion = new Inversion();
		inversion.nombreInversion = "C";
		inversion.montoMinimoParaInvertir= 5;
	    inversion.porcentajeRentabilidad = 12;
		inversion.riesgo = 8;
		inversiones.add(inversion);
		
		double montoAInvertir = 3000;
		int valorIncremental = 50;
		
		Herramientas.ordenarPorMontoMinimo(inversiones);
		
		Instant tiempoInicio = Instant.now();
		ArrayList<ArrayList<InversionSeleccionada>> res= invertir.obtenerInversiones(inversiones, montoAInvertir, valorIncremental);
        Instant tiempo = Instant.now();
        System.out.println("Tiempo de ejecución: " + Duration.between(tiempoInicio, tiempo).getSeconds() + " segundos, (" + Duration.between(tiempoInicio, tiempo).toMillis() + " milisegundos)");
		
		imprimirResultado(res,montoAInvertir);
	}
	
	private static void imprimirResultado(ArrayList<ArrayList<InversionSeleccionada>> res, double montoAInvertir) {
	     
		for (int i=0; i < res.size();i++) {
			ArrayList<InversionSeleccionada> resIndividual = res.get(i);
			System.out.println("Inversion "+i);
			for (int j=0; j < resIndividual.size();j++) {
			     InversionSeleccionada invRes = resIndividual.get(j);
			     System.out.println("Option "+ j + " "+invRes.nombreInversionSeleccionada+ " "+ invRes.montoAInvertir+ " "+invRes.rentabilidadObtenida+" " + invRes.riesgoPromedio + " " +invRes.montoAInvertir/montoAInvertir*100 + "%");
		
			}
		}
	}
}
