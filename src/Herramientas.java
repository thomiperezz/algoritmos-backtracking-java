import java.util.ArrayList;

public class Herramientas {
	public static void ordenarPorMontoMinimo(ArrayList<Inversion> inversiones) {
        if (inversiones == null || inversiones.size() <= 1) {
            return;
        }
        ArrayList<Inversion> aux = new ArrayList<>(inversiones);
        mergeSort(aux, inversiones, 0, inversiones.size());
    }
	
	private static void mergeSort(ArrayList<Inversion> inversiones, ArrayList<Inversion> aux, int inicio, int fin) {
		if (fin - inicio < 2) {
            return;
        }
        int medio = inicio + (fin - inicio) / 2;
        mergeSort(aux, inversiones, inicio, medio);
        mergeSort(aux, inversiones, medio, fin);
        merge(inversiones, aux, inicio, medio, fin);
    }
	
	private static void merge(ArrayList<Inversion> src, ArrayList<Inversion> dest, int inicio, int medio, int fin) {
        int i = inicio;
        int j = medio;

        for (int k = inicio; k < fin; k++) {
            if (i < medio && (j >= fin || src.get(i).montoMinimoParaInvertir <= src.get(j).montoMinimoParaInvertir)) {
                dest.set(k, src.get(i++));
            } else {
                dest.set(k, src.get(j++));
            }
        }
    }
}
