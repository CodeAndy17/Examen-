public abstract class Envio {

    private String nombreCliente;
    private String codigo;
    private double pesoKg;
    private double distanciaKm;

    public Envio(String nombreCliente, String codigo, double pesoKg, double distanciaKm) {
        this.nombreCliente = nombreCliente;
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    // Método polimórfico
    public abstract double calcularTarifa();

    @Override
    public String toString() {
        return "Código: " + codigo +
                " | Cliente: " + nombreCliente +
                " | Peso: " + pesoKg + "Kg" +
                " | Distancia: " + distanciaKm + " Km" +
                " | Tarifa: $" + calcularTarifa();
    }
}
