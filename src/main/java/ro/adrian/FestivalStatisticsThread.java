package ro.adrian;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Getter
public class FestivalStatisticsThread extends Thread {

  private final FestivalGate gate;
  private final Map<TicketType, Integer> countOfTickets = new HashMap<>();
  private int numOfPeople = 0;
  private volatile boolean isRunning = true;

  public FestivalStatisticsThread(FestivalGate gate) {
    this.gate = gate;
    initializeMap();
  }

  @Override
  public void run() {
    while (isRunning) {
      try {
        Thread.sleep(5000);
      } catch (InterruptedException e) {
        log.error("Thread {} was interrupted", Thread.currentThread().getName(), e);
        break;
      }
      if (!gate.isEmpty()) {
        log.info("Attempting to read tickets");
        readTickets();
        log.info("Tickets successfully read");
      }
    }
    if (!gate.isEmpty()) {
      log.info("Attempting to read remaining tickets");
      readTickets();
      log.info("Tickets successfully read after last check");
    }
  }

  private void readTickets() {
    TicketType ticket = gate.getTicket();
    while (ticket != null) {
      int currentCount = countOfTickets.get(ticket);
      countOfTickets.put(ticket, currentCount + 1);

      numOfPeople++;
      ticket = gate.getTicket();
    }
    log.info("Attempting to print statistics");
    printStatistics();
    log.info("Statistics were printed successfully");
  }

  private void initializeMap() {
    log.info("Attempting to initialize the map");
    for (TicketType ticket : TicketType.values()) {
      countOfTickets.put(ticket, 0);
    }
    log.info("The map was successfully initialized");
  }

  public void stopStatistics() {
    isRunning = false;
    log.info("Statistics thread was requested to stop");
  }

  private void printStatistics() {
    System.out.printf("%d people entered\n", numOfPeople);
    countOfTickets.forEach((ticket, count) -> {
      if (ticket == TicketType.FULL) {
        System.out.printf("%d people have %s tickets\n", count, ticket.getNameRepresentation());
      } else {
        System.out.printf("%d have %s passes\n", count, ticket.getNameRepresentation());
      }
    });
    System.out.println();
  }
}
