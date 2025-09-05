import java.io.IOException;
import java.util.List;

public class FlightAnalyzer {
    private JsonParser jsonParser;
    private TicketService ticketService;
    private ResultFormatter resultFormatter;

    public FlightAnalyzer() {
        this.jsonParser = new JsonParser();
        this.ticketService = new TicketService();
        this.resultFormatter = new ResultFormatter();
    }

    public void analyze(String filePath) {
        try {
            TicketsWrapper wrapper = jsonParser.parseTickets(filePath);
            List<Ticket> allTickets = wrapper.getTickets();

            List<Ticket> filteredTickets = ticketService.filterTicketsByRoute(allTickets);

            if (filteredTickets.isEmpty()) {
                System.out.println("Не найдено билетов по маршруту Владивосток-Тель-Авив");
                return;
            }

            var minFlightTimes = ticketService.getMinFlightTimeByCarrier(filteredTickets);
            String minTimesOutput = resultFormatter.formatMinFlightTimes(minFlightTimes);
            System.out.println(minTimesOutput);

            double averagePrice = ticketService.calculateAveragePrice(filteredTickets);
            double medianPrice = ticketService.calculateMedianPrice(filteredTickets);
            double priceDifference = ticketService.calculatePriceDifference(filteredTickets);

            String priceDiffOutput = resultFormatter.formatPriceDifference(
                    averagePrice, medianPrice, priceDifference);
            System.out.println(priceDiffOutput);

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ошибка при обработке данных: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Использование: java FlightAnalyzer <path_to_tickets.json>");
            System.exit(1);
        }

        String filePath = args[0];
        new FlightAnalyzer().analyze(filePath);
    }
}