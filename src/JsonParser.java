import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonParser {

    public TicketsWrapper parseTickets(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line.trim());
            }
        }

        String json = content.toString();
        return parseJson(json);
    }

    private TicketsWrapper parseJson(String json) {
        TicketsWrapper wrapper = new TicketsWrapper();
        List<Ticket> tickets = new ArrayList<>();

        String ticketsArray = extractArray(json, "\"tickets\"");

        List<String> ticketObjects = splitTicketObjects(ticketsArray);

        for (String ticketJson : ticketObjects) {
            Ticket ticket = parseTicket(ticketJson);
            if (ticket != null) {
                tickets.add(ticket);
            }
        }

        wrapper.setTickets(tickets);
        return wrapper;
    }

    private List<String> splitTicketObjects(String ticketsArray) {
        List<String> objects = new ArrayList<>();
        int braceCount = 0;
        int start = -1;

        for (int i = 0; i < ticketsArray.length(); i++) {
            char c = ticketsArray.charAt(i);
            if (c == '{') {
                if (braceCount == 0) {
                    start = i;
                }
                braceCount++;
            } else if (c == '}') {
                braceCount--;
                if (braceCount == 0 && start != -1) {
                    objects.add(ticketsArray.substring(start, i + 1));
                }
            }
        }

        return objects;
    }

    private Ticket parseTicket(String ticketJson) {
        Ticket ticket = new Ticket();

        ticket.setOrigin(extractString(ticketJson, "\"origin\""));
        ticket.setOriginName(extractString(ticketJson, "\"origin_name\""));
        ticket.setDestination(extractString(ticketJson, "\"destination\""));
        ticket.setDestinationName(extractString(ticketJson, "\"destination_name\""));
        ticket.setDepartureDate(extractString(ticketJson, "\"departure_date\""));
        ticket.setDepartureTime(extractString(ticketJson, "\"departure_time\""));
        ticket.setArrivalDate(extractString(ticketJson, "\"arrival_date\""));
        ticket.setArrivalTime(extractString(ticketJson, "\"arrival_time\""));
        ticket.setCarrier(extractString(ticketJson, "\"carrier\""));
        ticket.setStops(extractInt(ticketJson, "\"stops\""));
        ticket.setPrice(extractInt(ticketJson, "\"price\""));

        return ticket;
    }

    private String extractArray(String json, String fieldName) {
        int startIndex = json.indexOf(fieldName);
        if (startIndex == -1) return "";

        startIndex = json.indexOf('[', startIndex);
        if (startIndex == -1) return "";

        int braceCount = 1;
        for (int i = startIndex + 1; i < json.length(); i++) {
            if (json.charAt(i) == '[') {
                braceCount++;
            } else if (json.charAt(i) == ']') {
                braceCount--;
                if (braceCount == 0) {
                    return json.substring(startIndex + 1, i);
                }
            }
        }
        return "";
    }

    private String extractString(String json, String fieldName) {
        int startIndex = json.indexOf(fieldName);
        if (startIndex == -1) return "";

        startIndex = json.indexOf(':', startIndex) + 1;
        while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }

        if (json.charAt(startIndex) != '"') return "";

        startIndex++;
        int endIndex = json.indexOf('"', startIndex);
        if (endIndex == -1) return "";

        return json.substring(startIndex, endIndex);
    }

    private int extractInt(String json, String fieldName) {
        int startIndex = json.indexOf(fieldName);
        if (startIndex == -1) return 0;

        startIndex = json.indexOf(':', startIndex) + 1;
        while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }

        int endIndex = startIndex;
        while (endIndex < json.length() && (Character.isDigit(json.charAt(endIndex)) || json.charAt(endIndex) == '-')) {
            endIndex++;
        }

        try {
            return Integer.parseInt(json.substring(startIndex, endIndex));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}