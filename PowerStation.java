package PowerStation;

import java.util.ArrayList;

public class PowerStation<T extends Cargable> {

    private ArrayList<T> dispositivos;

    public PowerStation() {
        dispositivos = new ArrayList<>();
    }

    // 1. Conectar dispositivo
    public void conectar(T dispositivo) {
        dispositivos.add(dispositivo);
    }

    // 2. Calcular consumo total
    public double calcularConsumoTotal() {
        double total = 0;
        for (T d : dispositivos) {
            total += d.getConsumoVatios();
        }
        return total;
    }

    // 3. Buscar dispositivo
    public int buscarDispositivo(T prototipo) {
        for (int i = 0; i < dispositivos.size(); i++) {
            if (dispositivos.get(i).equals(prototipo)) {
                return i;
            }
        }
        return -1;
    }

    // 4. Mostrar reporte
    public void mostrarReporte() {
        for (int i = 0; i < dispositivos.size(); i++) {
            T d = dispositivos.get(i);
            System.out.println("Posición: " + i +
                    " | Consumo: " + d.getConsumoVatios() + " W");
        }
    }
}
