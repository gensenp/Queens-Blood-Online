package Sanguine.Model;

public interface CellInterface {

  /**
   * Checks if the cell is empty (no card and no pawns).
   *
   * @return true if the cell is empty, false if not
   */
  boolean isEmpty();

  /**
   * Checks if the cell contains a card.
   *
   * @return true if the cell has a card, false if not
   */
  boolean hasCard();

  /**
   * Gets the card.
   *
   * @return the card
   */
  Card getCardAt();

  /**
   * Gets the number of pawns
   *
   * @return the number of pawns
   */
  int getPawnCount();

  /**
   * Gets the owner.
   *
   * @return the player
   */
  Player getOwner();

  /**
   * this returns whether a cell can take a certain card - basically
   * if the cell has a pawn of the opposing team, or there's something there already
   * @param player is the current player
   * @param cardCost cost of the card attempting to be played
   * @return true or false
   */
  boolean canAcceptCard(Player player, int cardCost);

  /**
   * Places a card in this cell and removes all pawns.
   *
   * @param card the card to place
   * @param player the player placing the card
   */
  void placeCard(Card card, Player player);

  /**
   * Applies influence from a card played.
   *
   * @param player the player whose card is influencing
   */
  void addPawn(Player player);

}
