package ro.adrian;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class FestivalApplication {

  public static void run() {
    FestivalGate festivalGate = new FestivalGate();
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);
    log.info("Starting statistics thread");
    statisticsThread.start();

    List<FestivalAttendeeThread> threads = new ArrayList<>();
    log.info("Starting attendee threads");
    for (int i = 0; i < 100; i++) {
      FestivalAttendeeThread festivalAttendeeThread =
          new FestivalAttendeeThread(TicketType.getRandomTicket(), festivalGate);
      threads.add(festivalAttendeeThread);
      festivalAttendeeThread.start();
    }

    try {
      for (Thread t : threads) {
        t.join();
      }
      log.info("All attendee threads have finished");
    } catch (InterruptedException e) {
      log.error("Thread was interrupted while waiting for an attendee thread", e);
      throw new RuntimeException(e);
    } finally {
      statisticsThread.stopStatistics();
      try {
        statisticsThread.join();
      } catch (InterruptedException e) {
        log.error("Thread was interrupted while waiting for the statistics thread", e);
        throw new RuntimeException(e);
      }
    }
    log.info("Statistics thread has finished");
  }
}
