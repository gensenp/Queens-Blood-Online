package Sanguine.Model;

/**
 * Represents a player in the Sanguine game.
 */
public enum Player {
  RED("RED"), BLUE("BLUE");

  /**
   *
   */
  private final String disp;

  Player(String disp) {
    this.disp = disp;
  }

  @Override
  public String toString() {
    return disp;
  }

}
