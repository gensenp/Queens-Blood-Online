package Sanguine.Model;

/**
 * Represents the game board for the Sanguine program.
 */
public final class Board implements BoardInterface {
  //INVARIANT: rows > 0 and columns is odd and > 1
  private Cell[][] board;
  private int rows;
  private int columns;

  /**
   * Constructor for a board with specified dimensions.
   * First column contains red pawns, and the last column contains blue pawns.
   *
   * @param rows    the number of rows
   * @param columns the number of columns
   */
  public Board(int rows, int columns) {
    this.rows = rows;
    this.columns = columns;
    this.board = new Cell[this.rows][this.columns];

    // Initialize all cells in the board
    for (int row = 0; row < this.rows; row++) {
      for (int col = 0; col < this.columns; col++) {
        if (col == 0) {
          // First column will have a red pawn in each cell
          board[row][col] = new Cell(null, 1, Player.RED);
          // Last column will have blue pawns
        } else if (col == this.columns - 1) {
          board[row][col] = new Cell(null, 1, Player.BLUE);
        } else {
          board[row][col] = new Cell();
        }
      }
    }
  }

  public Cell getCellAt(int row, int col) {
    return board[row][col];
  }

  public int getRows() {
    return this.rows;
  }

  public int getCols() {
    return this.columns;
  }

  public int getRowScore(int rowIndex, Player player) {
    int score = 0;
    for (int col = 0; col < columns; col++) {
      Cell cell = board[rowIndex][col];

      // If cell has a card owned by the player, add the value to the score
      if (cell.hasCard() && cell.getOwner() == player) {
        Card card = cell.getCardAt();
        score += card.getValue();
      }
    }
    return score;
  }

  public boolean isValidPosition(int row, int col) {
    return row >= 0 && row < this.rows && col >= 0 && col < this.columns;
  }

  // for each true in the influence grid, affect the corresponding board cell
  // helper method to apply the card's influence grid to the rest of the board
  public void addInfluence(int cardRow, int cardCol, Card card, Player player) {
    boolean[][] influenceGrid = card.getInfluenceGrid();

    // Mirror influence for Blue player
    if (player == Player.BLUE) {
      influenceGrid = mirrorHorizontally(influenceGrid);
    }

    for (int influenceRow = 0; influenceRow < 5; influenceRow++) {
      for (int influenceCol = 0; influenceCol < 5; influenceCol++) {
        // Skip if this position has no influence
        if (!influenceGrid[influenceRow][influenceCol]) {
          continue;
        }

        // Calculate board position relative to card
        // Card is at center of influence grid (2, 2)
        int boardRow = cardRow + (influenceRow - 2);
        int boardCol = cardCol + (influenceCol - 2);

        if (boardRow < 0 || boardRow >= rows || boardCol < 0 || boardCol >= columns) {
          continue;
        }
        Cell targetCell = board[boardRow][boardCol];
        targetCell.addPawn(player);
      }
    }
  }

  /**
   * Mirrors an influence grid horizontally (across the y-axis).
   * Used for blue player's cards to mirror their influence pattern.
   *
   * @param grid the original influence grid
   * @return a horizontally mirrored copy of the grid
   */
  private boolean[][] mirrorHorizontally(boolean[][] grid) {
    boolean[][] mirrored = new boolean[5][5];
    for (int row = 0; row < 5; row++) {
      for (int col = 0; col < 5; col++) {
        mirrored[row][col] = grid[row][4 - col];
      }
    }
    return mirrored;
  }
}