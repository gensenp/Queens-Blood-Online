package Strategy;

import Sanguine.Model.Board;
import Sanguine.Model.Card;
import Sanguine.Model.Cell;
import Sanguine.Model.Player;
import Sanguine.Model.ReadOnlySanguineModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Mock implementation of ReadonlySanguineModel for testing strategies.
 * Records method calls for transcript generation.
 */
public class MockSanguineModel implements ReadOnlySanguineModel {
  private List<String> transcript;
  private final int rows;
  private final int cols;
  private final List<Card> redHand;
  private final List<Card> blueHand;
  private Player currentTurn;
  private Board board;

  /**
   * Creates a mock model with specified dimensions and hands.
   *
   * @param rows number of rows
   * @param cols number of columns
   * @param redHand red player's hand
   * @param blueHand blue player's hand
   */
  public MockSanguineModel(int rows, int cols, List<Card> redHand, List<Card> blueHand, Board board, Player currentTurn) {
    this.transcript = new ArrayList<>();
    this.rows = rows;
    this.cols = cols;
    this.redHand = redHand;
    this.blueHand = blueHand;
    this.currentTurn = currentTurn;
    this.board = board;
  }

  /**
   * Gets the transcript of method calls.
   *
   * @return List of String
   */
  public List<String> getTranscript() {
    return new ArrayList<>(transcript);
  }

  /**
   * Clears the transcript.
   */
  public void clearTranscript() {
    transcript.clear();
  }

  @Override
  public boolean isGameOver() {
    transcript.add("isGameOver()");
    return false;
  }

  @Override
  public Player getCurrentTurn() {
    transcript.add("getCurrentTurn()");
    return currentTurn;
  }

  @Override
  public Board getBoard() {
    transcript.add("getBoard()");
    return board;
  }

  @Override
  public Player getWinner() {
    transcript.add("getWinner()");
    return null;
  }

  @Override
  public List<Card> getCurrentPlayerHand() {
    transcript.add("getCurrentPlayerHand()");
    if (currentTurn == Player.RED) {
      return new ArrayList<>(redHand);
    } else {
      return new ArrayList<>(blueHand);
    }
  }

  @Override
  public int getNumRows() {
    transcript.add("getNumRows()");
    return rows;
  }

  @Override
  public int getNumCols() {
    transcript.add("getNumCols()");
    return cols;
  }

  @Override
  public int getRowScore(Player player, int row) {
    transcript.add(String.format("getRowScore(%s, %d)", player, row));
    return board.getRowScore(row, player);
  }

  @Override
  public boolean isLegalMove(Card card, int row, int col) {
    transcript.add(String.format("isLegalMove(%s, %d, %d)",
        card.getName(), row, col));

    // check if card is in current player's hand
    List<Card> hand = getCurrentPlayerHand();
    if (!hand.contains(card)) {
      return false;
    }

    // Check if the position is valid
    if (row < 0 || row >= rows || col < 0 || col >= cols) {
      return false;
    }

    Cell cell = board.getCellAt(row, col);
    return cell.canAcceptCard(currentTurn, card.getCost());
  }
  
}
