public class KalkulatorSuhu {
    private double celsius;

    private static final double FAKTOR_PENGALI = 1.8;
    private static final int TITIK_BEKU_OFFSET = 32;

    public KalkulatorSuhu(double celsius) {
        this.celsius = celsius;
    }

    public double konversiKeFahrenheit() {
        return (this.celsius * FAKTOR_PENGALI) + TITIK_BEKU_OFFSET;
    }
}