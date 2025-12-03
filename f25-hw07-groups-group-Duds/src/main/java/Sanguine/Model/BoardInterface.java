package Sanguine.Model;

public interface BoardInterface {

  /**
   * Gets the cell at the given position.
   *
   * @param row row index
   * @param col column index
   * @return the cell at that position
   */
  Cell getCellAt(int row, int col);

  /**
   * Gets the number of rows
   *
   * @return rows the number of rows
   */
  int getRows();

  /**
   * gets the number of columns
   *
   * @return the number of columns
   */
  int getCols();

  /**
   * Calculate the row score for a player in a specific row.
   *
   * @param rowIndex the row index to calculate score for
   * @param player   the player (RED or BLUE)
   * @return the total score for that player in that row
   */
  int getRowScore(int rowIndex, Player player);

  /**
   * Checks if the given position is valid on the board.
   *
   * @param row the row index
   * @param col the column index
   * @return true if the position is within board bounds, false if not
   */
  boolean isValidPosition(int row, int col);

  /**
   * Adds the influence of a card to the affected cell on the board.
   *
   * @param cardRow the row where the card is placed
   * @param cardCol the column where the card is placed
   * @param card    the card whose influence to apply
   * @param player  the player who played the card
   */
  void addInfluence(int cardRow, int cardCol, Card card, Player player);


}
