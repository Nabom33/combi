public class Transporte {
    private int unidad;
    private int pasajeros;
    private float cilindros;

    public Transporte() {
    }

    public Transporte(int unidad, int pasajeros, float cilindros) {
        this.unidad = unidad;
        this.pasajeros = pasajeros;
        this.cilindros = cilindros;
    }

    public int getUnidad() {
        return unidad;
    }

    public void setUnidad(int unidad) {
        this.unidad = unidad;
    }

    public int getPasajeros() {
        return pasajeros;
    }

    public void setPasajeros(int pasajeros) {
        this.pasajeros = pasajeros;
    }

    public float getCilindros() {
        return cilindros;
    }

    public void setCilindros(float cilindros) {
        this.cilindros = cilindros;
    }

    @Override
    public String toString() {
        return
                "\nUnidad " + unidad +
                "\nCapacidad de Pasajeros " + pasajeros +
                "\nCilindros de la Unidad " + cilindros;
    }
}
