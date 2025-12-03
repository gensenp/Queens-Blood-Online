package Sanguine.Model;

/**
 * Card interface.
 */
public interface Card {

  /**
   * Gets the cost of a card in pawns.
   *
   * @return the cost of a card in pawns
   */
  int getCost();

  /**
   * Gets the value of a card (score).
   *
   * @return score
   */
  int getValue();

  /**
   * Gets the name of a card.
   *
   * @return the name
   */
  String getName();

  /**
   * Gets the influenceGrid of a card.
   *
   * @return 2D array of boolean, Influence or no influence
   */
  boolean[][] getInfluenceGrid();

  /**
   * Renders a card with its Name, PawnCost, and value.
   *
   * @return the formatted card
   */
  String toString();

  /**
   * equals checks if two cards are equal.
   *
   * @return true if they are, false if not
   */
  boolean equals(Object o);

  /**
   * generates hash values of objects.
   *
   * @return integer
   */
  int hashCode();
}
