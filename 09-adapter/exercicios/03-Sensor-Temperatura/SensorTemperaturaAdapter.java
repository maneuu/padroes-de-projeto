public class SensorTemperaturaAdapter implements SensorTemperatura {
    private final SensorFahrenheitLegado sensorLegado;

    public SensorTemperaturaAdapter(SensorFahrenheitLegado sensorLegado) {
        this.sensorLegado = sensorLegado;
    }

    @Override
    public double lerTemperaturaCelsius() {
        double fahrenheit = sensorLegado.lerTemperaturaFahrenheit();
        return (fahrenheit - 32) * 5 / 9;
    }
}
