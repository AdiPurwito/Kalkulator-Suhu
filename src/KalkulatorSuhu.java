public class KalkulatorSuhu {
    private double celsius;

    private static final double FAKTOR_PENGALI = 1.8;
    private static final int TITIK_BEKU_FARENHEIT = 32;
    private static final double TITIK_NOL_MUTLAK_KELVIN = 273.15;

    public KalkulatorSuhu(double celsius) {
        this.celsius = celsius;
    }

    public double konversiKeFahrenheit() {
        return (this.celsius * FAKTOR_PENGALI) + TITIK_BEKU_FARENHEIT;
    }

    public double konversiKeKelvin() {
        return this.celsius + TITIK_NOL_MUTLAK_KELVIN;
    }
}