public class EnvioMaritimo extends Envio {

    private static final double TARIFA_KM = 800;
    private static final double RECARGO_KG = 1000;

    public EnvioMaritimo(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_KM + getPesoKg() * RECARGO_KG;
    }
}
