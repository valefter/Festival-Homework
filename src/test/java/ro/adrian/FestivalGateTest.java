package ro.adrian;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FestivalGateTest {

  @Test
  public void testAddingTicket() {
    // given
    TicketType ticket = TicketType.FULL;
    FestivalGate festivalGate = new FestivalGate();

    // when
    festivalGate.addTicket(ticket);

    // then
    assertThat(festivalGate.getTicket()).isEqualTo(TicketType.FULL);
  }

  @Test
  public void testGettingFirstTicket() {
    // given
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    FestivalGate festivalGate = new FestivalGate();
    festivalGate.addTicket(ticket1);
    festivalGate.addTicket(ticket2);

    // when
    TicketType ticketResult = festivalGate.getTicket();

    // then
    assertThat(ticketResult).isEqualTo(ticket1);
  }

  @Test
  public void testRemovingTicketFromQueueWhenGettingATicket() {
    // given
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    FestivalGate festivalGate = new FestivalGate();
    festivalGate.addTicket(ticket1);
    festivalGate.addTicket(ticket2);

    // when
    TicketType ticketResult = festivalGate.getTicket();

    // then
    assertThat(ticketResult).isEqualTo(ticket1);
    assertThat(festivalGate.getTicket()).isEqualTo(ticket2);
    assertThat(festivalGate.getTicket()).isNull();
  }

  @Test
  public void testGettingATicketFromAnEmptyQueue() {
    // given
    FestivalGate festivalGate = new FestivalGate();

    // when + then
    assertThat(festivalGate.getTicket()).isNull();
  }

  @Test
  public void testDrainingAllTicketsFromQueue() {
    // given
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    TicketType ticket3 = TicketType.ONE_DAY;
    FestivalGate festivalGate = new FestivalGate();

    festivalGate.addTicket(ticket1);
    festivalGate.addTicket(ticket2);
    festivalGate.addTicket(ticket3);

    // when
    List<TicketType> tickets = festivalGate.drainTickets();

    // then
    assertThat(tickets).containsExactly(ticket1, ticket2, ticket3);

    assertThat(festivalGate.getTicket()).isNull();
  }

  @Test
  public void testDrainingTicketsFromEmptyQueue() {
    // given
    FestivalGate festivalGate = new FestivalGate();

    // when
    List<TicketType> tickets = festivalGate.drainTickets();

    // then
    assertThat(tickets).isEmpty();
  }
}
