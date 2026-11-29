package ro.adrian;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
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

    when(festivalGate.getTicket()).thenReturn(ticket1, ticket2, null);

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

    when(festivalGate.isEmpty()).thenReturn(true);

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
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FULL_VIP;
    TicketType ticket3 = TicketType.FREE_PASS;
    TicketType ticket4 = TicketType.ONE_DAY;
    TicketType ticket5 = TicketType.ONE_DAY_VIP;
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalStatisticsThread statisticsThread = new FestivalStatisticsThread(festivalGate);

    when(festivalGate.getTicket()).thenReturn(ticket1, ticket2, ticket3, ticket4, ticket5, null);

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
}
