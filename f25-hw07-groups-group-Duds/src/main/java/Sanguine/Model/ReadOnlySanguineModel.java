package Sanguine.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Contains the non-mutable methods (observation methods).
 */
public interface ReadOnlySanguineModel {

  /**
   * Checks if the game is over.
   *
   * @return true if the game is over, false if not
   */
  boolean isGameOver();

  /**
   * Gets the current player whose turn it is.
   *
   * @return the current player (RED or BLUE)
   */
  Player getCurrentTurn();

  /**
   * Gets the game board.
   *
   * @return the board
   */
  Board getBoard();

  /**
   * Determines the winner of the game based on total scores.
   *
   * @return RED if red wins, BLUE if blue wins
   */
  Player getWinner();

  /**
   * Gets the current player's hand of cards.
   *
   * @return the list of cards in the current player's hand
   */
  List<Card> getCurrentPlayerHand();

  /**
   * Gets number of rows on a board.
   *
   * @return rows
   */
  int getNumRows();

  /**
   * Gets number of columns on a board.
   *
   * @return columns
   */
  int getNumCols();

  /**
   * Gets the score of a row.
   *
   * @param player Player
   * @param row row
   * @return score
   */
  int getRowScore(Player player, int row);

  /**
   * Checks if a move is legal based on card, row, index playing at.
   * @param card card
   * @param row row
   * @param col column
   *
   * @return true or false
   */
  boolean isLegalMove(Card card, int row, int col);

}
