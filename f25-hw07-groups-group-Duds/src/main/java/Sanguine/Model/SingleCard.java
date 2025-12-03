package Sanguine.Model;

/**
 * SingleCard method.
 */
public class SingleCard implements Card {
  private String name;
  private int cost;
  private int value;
  private boolean[][] influenceGrid;

  /**
   * Constructor for a single card and its parameters - name, points it gets when placed, pawns
   */
  public SingleCard(String name, int cost, int value, boolean[][] influenceGrid) {
    this.cost = cost;
    this.name = name;
    this.value = value;
    this.influenceGrid = influenceGrid;
  }

  /**
   * Returns the name of this card.
   *
   * @return name of a card.
   */
  public String toString() {
    return name;
  }

  public int hashCode() {
    return name.hashCode();
  }

  /**
   * Checks if this card is equal to another object.
   *
   * @param o the reference object with which to compare.
   * @return true if the cards are equal and false if not
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof SingleCard)) {
      return false;
    }
    SingleCard other = (SingleCard) o;
    return cost == other.cost &&
        value == other.value &&
        name.equals(other.name) &&
        influenceGrid.equals(other.influenceGrid);
  }

  /**
   * Gets the name of this card.
   * 
   * @return the card's name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the cost of this card in pawns.
   *
   * @return the cost
   */
  public int getCost() {
    return cost;
  }

  /**
   * Gets the value score of this card.
   *
   * @return the value score
   */
  public int getValue() {
    return value;
  }

  /**
   * Gets the influence grid of this card.
   *
   * @return the influence grid
   */
  public boolean[][] getInfluenceGrid() {
    return influenceGrid;
  }

  // Later, implement more things like special powers, amount of pawns, etc

}
