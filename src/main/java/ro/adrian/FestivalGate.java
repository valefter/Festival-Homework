package ro.adrian;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class FestivalGate {

  private final Queue<TicketType> tickets;

  public FestivalGate() {
    tickets = new ArrayDeque<>();
  }

  public synchronized void addTicket(TicketType ticketType) {
    tickets.offer(ticketType);
  }

  public synchronized TicketType getTicket() {
    return tickets.poll();
  }

  public synchronized List<TicketType> drainTickets() {
    List<TicketType> result = new ArrayList<>();

    TicketType ticket;
    while ((ticket = tickets.poll()) != null) {
      result.add(ticket);
    }

    return result;
  }
}
