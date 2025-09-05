import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class TicketService {
    private static final String ORIGIN_CODE = "VVO";
    private static final String DESTINATION_CODE = "TLV";

    public List<Ticket> filterTicketsByRoute(List<Ticket> tickets) {
        return tickets.stream()
                .filter(ticket -> ORIGIN_CODE.equals(ticket.getOrigin()) &&
                        DESTINATION_CODE.equals(ticket.getDestination()))
                .collect(Collectors.toList());
    }

    public Map<String, Duration> getMinFlightTimeByCarrier(List<Ticket> tickets) {
        Map<String, Duration> minTimes = new HashMap<>();

        for (Ticket ticket : tickets) {
            Duration flightTime = calculateFlightDuration(ticket);
            String carrier = ticket.getCarrier();

            if (!minTimes.containsKey(carrier) || flightTime.compareTo(minTimes.get(carrier)) < 0) {
                minTimes.put(carrier, flightTime);
            }
        }

        return minTimes;
    }

    public Duration calculateFlightDuration(Ticket ticket) {
        try {
            LocalDateTime departure = LocalDateTime.parse(
                    ticket.getDepartureDate() + " " + ticket.getDepartureTime(),
                    DateTimeFormatter.ofPattern("dd.MM.yy H:mm")
            );

            LocalDateTime arrival = LocalDateTime.parse(
                    ticket.getArrivalDate() + " " + ticket.getArrivalTime(),
                    DateTimeFormatter.ofPattern("dd.MM.yy H:mm")
            );

            if (arrival.isBefore(departure)) {
                arrival = arrival.plusDays(1);
            }

            return Duration.between(departure, arrival);
        } catch (Exception e) {
            System.err.println("Ошибка при расчете времени полета: " + e.getMessage());
            return Duration.ZERO;
        }
    }

    public double calculateAveragePrice(List<Ticket> tickets) {
        return tickets.stream()
                .mapToInt(Ticket::getPrice)
                .average()
                .orElse(0.0);
    }

    public double calculateMedianPrice(List<Ticket> tickets) {
        if (tickets.isEmpty()) return 0.0;

        List<Integer> prices = tickets.stream()
                .map(Ticket::getPrice)
                .sorted()
                .collect(Collectors.toList());

        int size = prices.size();
        if (size % 2 == 0) {
            return (prices.get(size / 2 - 1) + prices.get(size / 2)) / 2.0;
        } else {
            return prices.get(size / 2);
        }
    }

    public double calculatePriceDifference(List<Ticket> tickets) {
        double average = calculateAveragePrice(tickets);
        double median = calculateMedianPrice(tickets);
        return Math.abs(average - median);
    }
}