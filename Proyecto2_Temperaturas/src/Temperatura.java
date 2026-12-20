
public class Temperatura {

    // Atributo privado
    private double celsius;

    // Constructor
    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    // Método SET con validación
    public void setCelsius(double celsius) {

        if (celsius < -273.15) {
            throw new IllegalArgumentException(
                "La temperatura no puede ser inferior a -273.15 °C."
            );
        }

        this.celsius = celsius;
    }

    // Método GET
    public double getCelsius() {
        return celsius;
    }

    // Convertir a Fahrenheit
    public double convertirFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    // Convertir a Kelvin
    public double convertirKelvin() {
        return celsius + 273.15;
    }
}
