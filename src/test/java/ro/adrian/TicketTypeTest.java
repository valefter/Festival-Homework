package ro.adrian;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TicketTypeTest {

  @Test
  public void testGetRandomTicketReturnsAValidTicket() {
    // when
    TicketType ticket = TicketType.getRandomTicket();

    // then
    assertThat(TicketType.values()).contains(ticket);
  }
}
