public class EnvioTerrestre extends Envio {

    private static final double TARIFA_KM = 1500;
    private static final double RECARGO_KG = 2000;

    public EnvioTerrestre(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return getDistanciaKm() * TARIFA_KM + getPesoKg() * RECARGO_KG;
    }
}
