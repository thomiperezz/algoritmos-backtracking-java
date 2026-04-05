import java.util.ArrayList;

 
/**
* Implementación de la interfaz EncontrarInversiones para resolver el problema de inversión
* utilizando una estrategia de Backtracking.
*/
public class EncontrarInversionesImplementacion implements EncontrarInversiones {
	
	
	/**
     * Método recursivo que calcula todas las combinaciones posibles de inversiones utilizando Backtracking.
	 * @return 
     */
	public Resultado calcularInversiones(ArrayList<Inversion> inversiones, double incremento, double presupuesto, double presupuestoActual,
                                     double rentabilidadObtenida, int etapa,
                                     ArrayList<InversionSeleccionada> combinacionActual, Resultado resultado) {
        // Caso base: si se ha llegado a la última etapa (última inversión)
        if (etapa == inversiones.size() - 1) {
            double montoInvertido = 0;
            boolean agregue = false;
            double inversionRentabilidadObtenida = 0;
            // Verifica si se puede invertir en la última inversión
            if (presupuestoActual >= inversiones.get(etapa).montoMinimoParaInvertir) {
                // Calcula el monto a invertir y la rentabilidad obtenida
            	int incrementosPosibles= (int) ((presupuestoActual - inversiones.get(etapa).montoMinimoParaInvertir) / incremento);
                montoInvertido =(inversiones.get(etapa).montoMinimoParaInvertir + incremento * incrementosPosibles);
                inversionRentabilidadObtenida = (inversiones.get(etapa).porcentajeRentabilidad/100.0) * (montoInvertido);
                InversionSeleccionada inversionActual = new InversionSeleccionada();
                inversionActual.nombreInversionSeleccionada = inversiones.get(etapa).nombreInversion;
                inversionActual.montoAInvertir = montoInvertido;
                inversionActual.rentabilidadObtenida = inversionRentabilidadObtenida;
                // inversionActual.riesgoPromedio = (montoInvertido * 100) / presupuesto;
                agregue = true;
                combinacionActual.add(inversionActual);
                rentabilidadObtenida += inversionRentabilidadObtenida;
            }
            // Verifica y almacena la solución si es válida
            resultado = chequearSolucion(resultado, combinacionActual, rentabilidadObtenida);
            if (agregue){combinacionActual.remove(combinacionActual.size()-1);}
            

        } else {
            // Exploración de las opciones de inversión en las etapas anteriores
            for (int x = 0; x < 2; x++) {
                if (x == 0) {
                    // No invertir en la inversión actual y pasar a la siguiente etapa
                	resultado = calcularInversiones(inversiones, incremento, presupuesto, presupuestoActual, rentabilidadObtenida, etapa + 1, combinacionActual, resultado);
                }
                if (x == 1 && presupuestoActual >= inversiones.get(etapa).montoMinimoParaInvertir) {
                    // Crear una nueva inversión con el monto mínimo y explorar todas las posibilidades incrementales
                    InversionSeleccionada inversionActual = new InversionSeleccionada();
                    inversionActual.nombreInversionSeleccionada = inversiones.get(etapa).nombreInversion;
                    for (double i = inversiones.get(etapa).montoMinimoParaInvertir; i <= presupuestoActual; i += incremento) {
                        rentabilidadObtenida += (inversiones.get(etapa).porcentajeRentabilidad/100.0) * i;
                        presupuestoActual -= i;
                        inversionActual.montoAInvertir = i;
                        inversionActual.rentabilidadObtenida = (inversiones.get(etapa).porcentajeRentabilidad/100.0) * i;
                        combinacionActual.add(inversionActual);
                        // Recursión para la siguiente etapa
                        resultado = calcularInversiones(inversiones, incremento, presupuesto, presupuestoActual, rentabilidadObtenida, etapa + 1, combinacionActual, resultado);
                        // Backtracking: revertir los cambios para explorar nuevas opciones
                        rentabilidadObtenida -= (inversiones.get(etapa).porcentajeRentabilidad/100.0) * i;
                        presupuestoActual += i;
                        combinacionActual.remove(combinacionActual.size()-1);
                    }
                } 
            }
        }
        return resultado;
    }
 
    /**
     * Verifica si la solución actual es válida y la almacena si maximiza la rentabilidad obtenida.
     * @return 
     */
    private Resultado chequearSolucion(Resultado resultado, ArrayList<InversionSeleccionada> combinacionActual, double rentabilidadObtenida) {
 
        if (rentabilidadObtenida == resultado.rentabilidadMaxima) {
        	ArrayList<InversionSeleccionada> copia = new ArrayList<>();
        	for (InversionSeleccionada inversion : combinacionActual) {
        		InversionSeleccionada copiaInversion = new InversionSeleccionada();
        		copiaInversion.nombreInversionSeleccionada = inversion.nombreInversionSeleccionada;
        		copiaInversion.montoAInvertir = inversion.montoAInvertir;
        		copiaInversion.rentabilidadObtenida = inversion.rentabilidadObtenida;
        		copiaInversion.riesgoPromedio = inversion.riesgoPromedio;
                copia.add(copiaInversion);
            }
        	resultado.soluciones.add(new ArrayList<>(copia));
        	
        } else if (rentabilidadObtenida > resultado.rentabilidadMaxima) {
        	ArrayList<InversionSeleccionada> copia = new ArrayList<>();
        	for (InversionSeleccionada inversion : combinacionActual) {
        		InversionSeleccionada copiaInversion = new InversionSeleccionada();
        		copiaInversion.nombreInversionSeleccionada = inversion.nombreInversionSeleccionada;
        		copiaInversion.montoAInvertir = inversion.montoAInvertir;
        		copiaInversion.rentabilidadObtenida = inversion.rentabilidadObtenida;
        		copiaInversion.riesgoPromedio = inversion.riesgoPromedio;
                copia.add(copiaInversion);
            }
        	resultado.soluciones.clear();
        	resultado.soluciones.add(new ArrayList<>(copia));
        	resultado.rentabilidadMaxima = rentabilidadObtenida;
        	
        }
        return resultado;
    }
 
    /**
     * Devuelve las soluciones con el riesgo promedio calculado.
     */
    private ArrayList<ArrayList<InversionSeleccionada>> devolverConRiesgo(ArrayList<ArrayList<InversionSeleccionada>> soluciones, ArrayList<Inversion> inversiones, double presupuesto) {
        for (ArrayList<InversionSeleccionada> solucion : soluciones) {
            int riesgoPromedio = 0;
            for (InversionSeleccionada inversionSeleccionada : solucion) {
                for (Inversion inversion : inversiones) {
                    if (inversionSeleccionada.nombreInversionSeleccionada.equals(inversion.nombreInversion)) {
                        riesgoPromedio += (inversionSeleccionada.montoAInvertir/presupuesto)  * inversion.riesgo;
                    }
                }
                
            }
            for (InversionSeleccionada inversionSeleccionada : solucion) {
            	inversionSeleccionada.riesgoPromedio = riesgoPromedio;
            }
        }
        return soluciones;
    }
	
    
	@Override
	public ArrayList<ArrayList<InversionSeleccionada>> obtenerInversiones(ArrayList<Inversion> arg0, double arg1,
			int arg2) {
        ArrayList<InversionSeleccionada> combinacionActual = new ArrayList<>();
        Resultado resultado = new Resultado();
        // Llama al método recursivo para calcular todas las posibles inversiones
        resultado = calcularInversiones(arg0, arg2, arg1, arg1, 0, 0, combinacionActual, resultado);
        // Devuelve las soluciones considerando el riesgo promedio
        return devolverConRiesgo(resultado.soluciones, arg0, arg1);
	}
}
