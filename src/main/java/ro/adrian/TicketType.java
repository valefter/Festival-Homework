package ro.adrian;

import lombok.Getter;

import java.util.Random;

public enum TicketType {
  FULL("full"),
  FULL_VIP("full VIP"),
  FREE_PASS("free"),
  ONE_DAY("one-day"),
  ONE_DAY_VIP("one-day VIP");

  @Getter private final String nameRepresentation;
  private static final Random RANDOM = new Random();

  TicketType(String nameRepresentation) {
    this.nameRepresentation = nameRepresentation;
  }

  public static TicketType getRandomTicket() {
    return values()[RANDOM.nextInt(values().length)];
  }
}
