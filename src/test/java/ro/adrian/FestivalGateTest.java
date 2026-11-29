package ro.adrian;

import org.junit.jupiter.api.Test;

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
    assertThat(festivalGate.getTickets()).hasSize(1).contains(ticket);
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
    festivalGate.getTicket();

    // then
    assertThat(festivalGate.getTickets()).hasSize(1).contains(ticket2);
  }

  @Test
  public void testIsEmptyHappyPath() {
    // given
    FestivalGate festivalGate = new FestivalGate();

    // when + then
    assertThat(festivalGate.isEmpty()).isTrue();
  }

  @Test
  public void testIsEmptyReturnFalseWhenStillTicketsAvailable() {
    // given
    TicketType ticket1 = TicketType.FULL;
    TicketType ticket2 = TicketType.FREE_PASS;
    FestivalGate festivalGate = new FestivalGate();
    festivalGate.addTicket(ticket1);
    festivalGate.addTicket(ticket2);

    // when
    festivalGate.getTicket();

    // then
    assertThat(festivalGate.isEmpty()).isFalse();
  }

  @Test
  public void testGettingATicketFromAnEmptyQueue() {
    // given
    FestivalGate festivalGate = new FestivalGate();

    // when + then
    assertThat(festivalGate.getTicket()).isNull();
  }
}
