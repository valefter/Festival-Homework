package ro.adrian;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Main {

  public static void main(String[] args) {
    log.info("Festival application started");
    FestivalApplication.run();
    log.info("Festival application finished");
  }
}
