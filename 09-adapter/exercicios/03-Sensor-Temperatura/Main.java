public class Main {
    public static void main(String[] args) {
        SensorTemperatura sensor =
                new SensorTemperaturaAdapter(new SensorFahrenheitLegado());
        System.out.printf("Temperatura: %.1f C%n", sensor.lerTemperaturaCelsius());
    }
}
