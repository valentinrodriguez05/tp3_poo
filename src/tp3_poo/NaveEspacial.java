package tp3_poo;

public class NaveEspacial {
    String nombre;
    double combustible;
    final double capacidad_maxima = 100.0;

    public void despegar() {
        if (combustible >= 20) {
            combustible -= 20;
            System.out.println("La nave " + nombre + " ha despegado con exito. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar. Mínimo requerido: 20 unidades.");
        }
    }

    public void avanzar(double distancia) {
        double consumo = distancia * 0.5;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("La nave avanzo " + distancia + " KM. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " KM. Cargar mas combustible.");
        }
    }

    public void recargarCombustible(double cantidad) {
        if (combustible + cantidad <= capacidad_maxima) {
            combustible += cantidad;
            System.out.println("Se recargaron " + cantidad + " unidades. Total actual: " + combustible);
        } else {
            System.out.println("No se puede cargar tanto combustible. Limite maximo: " + capacidad_maxima);
        }
    }

    // <- este faltaba en tu versión
    public void mostrarEstado() {
        System.out.println("Nave: " + nombre + " | Combustible: " + combustible + " / " + capacidad_maxima);
    }
}

