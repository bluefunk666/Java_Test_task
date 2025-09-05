import java.time.Duration;
import java.util.Map;

public class ResultFormatter {

    public String formatMinFlightTimes(Map<String, Duration> minTimes) {
        StringBuilder sb = new StringBuilder();
        sb.append("Минимальное время полета для каждого авиаперевозчика:\n");

        for (Map.Entry<String, Duration> entry : minTimes.entrySet()) {
            String carrier = entry.getKey();
            Duration duration = entry.getValue();
            long hours = duration.toHours();
            long minutes = duration.minusHours(hours).toMinutes();
            sb.append(String.format("  %s: %dч %dмин\n", carrier, hours, minutes));
        }

        return sb.toString();
    }

    public String formatPriceDifference(double average, double median, double difference) {
        return String.format(
                "Разница между средней ценой и медианой:\n" +
                        "  Средняя цена: %.2f руб.\n" +
                        "  Медиана: %.2f руб.\n" +
                        "  Разница: %.2f руб.\n",
                average, median, difference
        );
    }
}