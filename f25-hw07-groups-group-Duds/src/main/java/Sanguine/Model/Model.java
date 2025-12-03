package Sanguine.Model;
import java.io.IOException;
import java.util.List;

/**
 * contains all the mutator methods
 */
public interface Model extends ReadOnlySanguineModel {

  /**
   * Starts a new game.
   *
   * @param rows         the number of rows for the board
   * @param cols         the number of columns for the board
   * @param redDeckPath  the file path to the red player's deck
   * @param blueDeckPath the file path to the blue player's deck
   * @param handSize     the initial number of cards to deal to each player
   * @throws IOException if the deck files cannot be read
   */
  void startGame(int rows, int cols, String redDeckPath, String blueDeckPath, int handSize)
      throws IOException;

  /**
   * Passes the current player's turn.
   *
   * @throws IllegalStateException if the game has not started
   */
  void passTurn();

  /**
   * Draws a card from the deck and adds it to the hand.
   * Does nothing if deck is empty.
   */
  void drawCard();

  /**
   * Switches the turn from blue to red and vice versa.
   * this happens whenever either side plays a card or passes their turn
   */
  void switchTurn();

  /**
   * Checks if a move is legal.
   * @param card card to play
   * @param row row to play at
   * @param col column to play at
   *
   * @return true or false
   */
  boolean isLegalMove(Card card, int row, int col);

  /**
   * Plays a card from the current player's hand.
   *
   * @param card the card to play
   * @param row the row index where to place the card
   * @param col the column index where to place the card
   */
  void playCard(Card card, int row, int col);

  /**
   * Reads a deck file and creates a list of cards.
   *
   * @param filePath the path to the deck file
   * @return a list of cards read from the file
   * @throws IOException if the file cannot be read
   */
  List<Card> readDeck(String filePath) throws IOException;

  /**
   * Adds a listener to the model.
   *
   * @param listener listener
   */
  void addModelListener(ModelFeatures listener);

}
