package ro.adrian;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Random;

@Getter
@RequiredArgsConstructor
@Slf4j
public class FestivalAttendeeThread extends Thread {

  private final TicketType ticketType;
  private final FestivalGate gate;
  private static final Random RANDOM = new Random();

  @Override
  public void run() {
    try {
      Thread.sleep(RANDOM.nextInt(10000));
    } catch (InterruptedException e) {
      log.error("Thread {} was interrupted", Thread.currentThread().getName(), e);
      throw new RuntimeException(e);
    }
    gate.addTicket(ticketType);
  }
}
