public class EnvioAereo extends Envio {

    private static final double TARIFA_KM = 5000;
    private static final double RECARGO_KG = 4000;

    public EnvioAereo(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_KM + getPesoKg() * RECARGO_KG;
    }
}
