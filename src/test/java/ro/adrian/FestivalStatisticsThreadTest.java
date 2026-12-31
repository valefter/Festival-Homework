package ro.adrian;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class FestivalStatisticsThreadTest {

  @Test
  public void testInitializeMapHappyPath() {
    // given
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    Map<TicketType, Integer> map = new HashMap<>();
    map.put(TicketType.FULL, 0);
    map.put(TicketType.FREE_PASS, 0);
    map.put(TicketType.FULL_VIP, 0);
    map.put(TicketType.ONE_DAY, 0);
    map.put(TicketType.ONE_DAY_VIP, 0);

    // then
    assertThat(statisticsThread.getCountOfTickets()).hasSize(5).containsAllEntriesOf(map);
  }

  @Test
  public void testReadTicketsHappyPath() throws InterruptedException {
    // given
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    when(festivalGate.drainTickets()).thenReturn(List.of(ticket1, ticket2));

    // when
    statisticsThread.start();
    statisticsThread.stopStatistics();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.getNumOfPeople()).isEqualTo(2);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FULL)).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FREE_PASS)).isEqualTo(1);
  }

  @Test
  public void testReadTicketsWhenEmptyQueue() throws InterruptedException {

    // given
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    when(festivalGate.drainTickets()).thenReturn(List.of());

    // when
    statisticsThread.start();
    statisticsThread.stopStatistics();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.getNumOfPeople()).isEqualTo(0);
  }

  @Test
  public void testReadAllTypeOfTickets() throws InterruptedException {
    // given
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    when(festivalGate.drainTickets())
        .thenReturn(
            List.of(
                TicketType.FULL,
                TicketType.FULL_VIP,
                TicketType.FREE_PASS,
                TicketType.ONE_DAY,
                TicketType.ONE_DAY_VIP));

    // when
    statisticsThread.start();
    statisticsThread.stopStatistics();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.getNumOfPeople()).isEqualTo(5);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FULL)).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FULL_VIP)).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FREE_PASS)).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.ONE_DAY)).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.ONE_DAY_VIP)).isEqualTo(1);
  }

  @Test
  public void testAllAttendeeThreadsCanAddTickets() throws InterruptedException {
    // given
    FestivalGate festivalGate = new FestivalGate();
    List<FestivalAttendeeThread> threads = new ArrayList<>();

    // when
    for (int i = 0; i < 100; i++) {
      FestivalAttendeeThread thread = new FestivalAttendeeThread(TicketType.FULL, festivalGate);
      threads.add(thread);
      thread.start();
    }

    for (Thread thread : threads) {
      thread.join();
    }

    // then
    assertThat(festivalGate.drainTickets()).hasSize(100);
  }

  @Test
  public void testNoTicketsAreLostWhenProducersAndConsumerRunSimultaneously()
      throws InterruptedException {

    // given
    FestivalGate festivalGate = new FestivalGate();
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    List<FestivalAttendeeThread> attendeeThreads = new ArrayList<>();

    // when
    statisticsThread.start();

    for (int i = 0; i < 100; i++) {
      FestivalAttendeeThread attendeeThread =
          new FestivalAttendeeThread(TicketType.FULL, festivalGate);

      attendeeThreads.add(attendeeThread);
      attendeeThread.start();
    }

    for (FestivalAttendeeThread thread : attendeeThreads) {
      thread.join();
    }

    statisticsThread.stopStatistics();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FULL)).isEqualTo(100);
  }

  @Test
  public void testTicketsAreRetrievedInInsertionOrder() {
    // given
    FestivalGate festivalGate = new FestivalGate();

    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    TicketType ticket3 = TicketType.ONE_DAY_VIP;

    // when
    festivalGate.addTicket(ticket1);
    festivalGate.addTicket(ticket2);
    festivalGate.addTicket(ticket3);

    List<TicketType> tickets = festivalGate.drainTickets();

    // then
    assertThat(tickets).containsExactly(ticket1, ticket2, ticket3);
  }

  @Test
  public void testAllSuccessfullyRegisteredAttendeesAreCounted() throws InterruptedException {

    // given
    FestivalGate festivalGate = new FestivalGate();
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    List<FestivalAttendeeThread> attendeeThreads = new ArrayList<>();

    // when
    statisticsThread.start();

    for (int i = 0; i < 100; i++) {
      FestivalAttendeeThread attendeeThread =
          new FestivalAttendeeThread(TicketType.FULL, festivalGate);

      attendeeThreads.add(attendeeThread);
      attendeeThread.start();
    }

    for (FestivalAttendeeThread thread : attendeeThreads) {
      thread.join();
    }

    statisticsThread.stopStatistics();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.getNumOfPeople()).isEqualTo(100);
  }

  @Test
  public void testThreadInterruptionDoesNotCauseUnexpectedBehavior() throws InterruptedException {

    // given
    FestivalGate festivalGate = new FestivalGate();
    festivalGate.addTicket(TicketType.FULL);

    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    // when
    statisticsThread.start();

    Thread.sleep(100);
    statisticsThread.interrupt();
    statisticsThread.join();

    // then
    assertThat(statisticsThread.isAlive()).isFalse();
    assertThat(statisticsThread.getNumOfPeople()).isEqualTo(1);
    assertThat(statisticsThread.getCountOfTickets().get(TicketType.FULL)).isEqualTo(1);
  }
}
