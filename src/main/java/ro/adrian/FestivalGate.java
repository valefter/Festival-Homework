package ro.adrian;

import lombok.Getter;

import java.util.ArrayDeque;
import java.util.Queue;

@Getter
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

  public synchronized boolean isEmpty() {
    return tickets.isEmpty();
  }
}
