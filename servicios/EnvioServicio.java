package servicios;

import java.util.ArrayList;
import java.util.List;

import modelos.Aereo;
import modelos.Envio;
import modelos.Maritimo;
import modelos.Terrestre;

public class EnvioServicio {

    public static Envio crearEnvio(String tipo, String codigo, String cliente,
            double peso, double distancia) {
        if (tipo.equals("Terrestre")) {
            return new Terrestre(codigo, cliente, peso, distancia);
        } else if (tipo.equals("Aéreo")) {
            return new Aereo(codigo, cliente, peso, distancia);
        } else {
            return new Maritimo(codigo, cliente, peso, distancia);
        }
    }

    public static boolean existeCodigo(List<Envio> envios, String codigo) {
        for (Envio envio : envios) {
            if (envio.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    public static List<Envio> getEjemplos() {
        List<Envio> ejemplos = new ArrayList<Envio>();
        ejemplos.add(new Terrestre("10001", "Polímeros Col.", 1200, 400));
        ejemplos.add(new Terrestre("10002", "Textiles Pepafía", 500, 600));
        ejemplos.add(new Aereo("10003", "Flores Colombia", 1500, 2000));
        return ejemplos;
    }
}
