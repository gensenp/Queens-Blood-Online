package Sanguine.View;

import Sanguine.Model.Board;
import Sanguine.Model.Cell;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;

/**
 * Creates a textual representation of the Sanguine game board.
 */
public class SanguineTextualView implements TextualView {

  /**
   * Depicts the current state of the game as a textual representation.
   *
   * @param model the game model to render
   * @return the textual representation of the game state
   */
  @Override
  public String toString(SanguineModel model) {
    if (model == null || model.getBoard() == null) {
      return "";
    }

    Board board = model.getBoard();
    StringBuilder result = new StringBuilder();

    //Create each row
    for (int row = 0; row < board.getRows(); row++) {
      //Calculate row scores for both players
      int redScore = board.getRowScore(row, Player.RED);
      int blueScore = board.getRowScore(row, Player.BLUE);

      //Start with red row score
      result.append(redScore);

      //Add board row representation
      result.append(" ");
      result.append(toStringBoardRow(board, row));
      result.append(" ");

      //End with blue row score
      result.append(blueScore);

      //Add newline if not last row
      if (row < board.getRows() - 1) {
        result.append("\n");
      }
    }
    return result.toString();
  }

  /**
   * Depicts a single row of the board.
   *
   * @param board the game board
   * @param row   the row index
   * @return the textual representation of the board row
   */
  private String toStringBoardRow(Board board, int row) {
    StringBuilder rowString = new StringBuilder();

    for (int col = 0; col < board.getCols(); col++) {
      Cell cell = board.getCellAt(row, col);
      rowString.append(toStringCell(cell));
    }

    return rowString.toString();
  }

  /**
   * Depicts a single cell.
   *
   * @param cell the cell to depict
   * @return the character representation of the cell
   */
  private String toStringCell(Cell cell) {
    if (cell.hasCard()) {
      Player owner = cell.getOwner();
      if (owner == Player.RED) {
        return "R";
      } else if (owner == Player.BLUE) {
        return "B";
      }
      return "_";
    } else if (cell.hasPawns()) {
      int pawnCount = cell.getPawnCount();
      return String.valueOf(pawnCount);
    } else {
      return "_";
    }
  }
}
