package modelos;

public class Aereo extends Envio {

    private static final double TARIFA_BASE_KM = 5000;
    private static final double RECARGO_KG = 4000;

    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    public double calcularTarifa() {
        return (getDistancia() * TARIFA_BASE_KM) + (getPeso() * RECARGO_KG);
    }

    public String getTipo() {
        return "Aéreo";
    }
}
