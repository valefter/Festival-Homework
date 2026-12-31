package ro.adrian;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class FestivalAttendeeThreadTest {

  @Test
  public void testAttendeeThreadAddsTicketToFestivalGate() throws InterruptedException {
    // given
    TicketType ticket = TicketType.FULL;
    FestivalGate festivalGate = mock(FestivalGate.class);
    FestivalAttendeeThread attendeeThread = new FestivalAttendeeThread(ticket, festivalGate);

    // when
    attendeeThread.start();
    attendeeThread.join();

    // then
    verify(festivalGate).addTicket(ticket);
  }
}
