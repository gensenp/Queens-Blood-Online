package Sanguine.Model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The main model for the Sanguine game.
 */
public class SanguineModel implements Model {
  private Board board;
  private Player currentTurn;
  private List<Card> redDeck;
  private List<Card> blueDeck;
  private List<Card> redHand;
  private List<Card> blueHand;
  private boolean gameStarted;
  private boolean gameOver;
  private int passedLastTurn;
  private Player currentPlayer;
  private List<ModelFeatures> listeners = new ArrayList<>();

  /**
   * Constructor, creates an unstarted game.
   */
  public SanguineModel() {
    this.currentTurn = null;
  }

  // startGame method, takes in a blue and red txt file, also allowed to choose hand size at start of game
  @Override
  public void startGame(int rows, int cols, String redDeckPath, String blueDeckPath, int handSize)
      throws IOException {
    // Creates a board, decks, and hands
    this.board = new Board(rows, cols);
    this.redDeck = readDeck(redDeckPath);
    this.blueDeck = readDeck(blueDeckPath);
    this.redHand = new ArrayList<>();
    this.blueHand = new ArrayList<>();

    // Add handSize amount of cards to the player's starting hand
    for (int i = 0; i < handSize; i++) {
      if (!redDeck.isEmpty()) {
        redHand.add(redDeck.remove(0));
      }
      if (!blueDeck.isEmpty()) {
        blueHand.add(blueDeck.remove(0));
      }
    }
    this.currentTurn = Player.RED;
    this.gameStarted = true;
    this.passedLastTurn = 0;
  }

  // The game is over when both players pass their turn
  public boolean isGameOver() {
    return passedLastTurn >= 2;
  }

  public Player getCurrentTurn() {
    return currentTurn;
  }

  public Board getBoard() {
    return board;
  }

  public void passTurn() {
    if (!gameStarted) {
      throw new IllegalStateException("Game is not started");
    }
    passedLastTurn++;
    switchTurn();
  }

  public void drawCard() {
    if (currentTurn == Player.BLUE && !blueDeck.isEmpty()) {
      Card card = blueDeck.remove(0);
      blueHand.add(card);
    } else if (currentTurn == Player.RED && !redDeck.isEmpty()) {
      Card card = redDeck.remove(0);
      redHand.add(card);
    }
  }

  public void switchTurn() {
    if (currentTurn == Player.RED) {
      currentTurn = Player.BLUE;
    } else {
      currentTurn = Player.RED;
    }
    for (ModelFeatures listener : listeners) {
      listener.notifyTurn(currentTurn);
    }
  }

  @Override
  public boolean isLegalMove(Card card, int row, int col) {
    if (!gameStarted) {
      return false;
    } else if (!board.isValidPosition(row, col)) {
      return false;
    }
    List<Card> hand = getCurrentPlayerHand();
    if (!hand.contains(card)) {
      return false;
    }
    Cell targetCell = board.getCellAt(row, col);
    return targetCell.canAcceptCard(currentTurn, card.getCost());
  }

  // Play a card, and then add another card to the player's hand
  public void playCard(Card card, int row, int col) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started");
    } else if (!board.isValidPosition(row, col)) {
      throw new IllegalArgumentException("Invalid position");
    }

    //make a new cell and card object
    Cell targetCell = board.getCellAt(row, col);
    Card gameCard = card;

    if (!targetCell.canAcceptCard(currentTurn, gameCard.getCost())) {
      throw new IllegalArgumentException("Cannot place card: cell must have enough pawns owned" +
          "by current player");
    }

    // place the card in the target cell
    targetCell.placeCard(card, currentTurn);
    board.addInfluence(row, col, card, currentTurn);
    if (currentTurn == Player.RED) {
      redHand.remove(card);
    } else {
      blueHand.remove(card);
    }
    passedLastTurn = 0;
    switchTurn();
    drawCard();
  }

  // Read deck , basically the idea is you read from the RedPlayer and BluePlayer .txt files
  // creates a deck from the RedPlayer and BluePlayer filePaths
  public List<Card> readDeck(String filePath) throws IOException {
    List<Card> cards = new ArrayList<>();
    File file = new File(filePath);
    Scanner scanner = new Scanner(file);

    while (scanner.hasNextLine()) {
      // Read one card:
      // name cost value
      String firstLine = scanner.nextLine();
      String[] parts = firstLine.split(" ");
      String name = parts[0];
      int cost = Integer.parseInt(parts[1]);
      int value = Integer.parseInt(parts[2]);

      boolean[][] influenceGrid = new boolean[5][5];
      for (int row = 0; row < 5; row++) {
        String gridRow = scanner.nextLine();
        for (int col = 0; col < 5; col++) {
          char c = gridRow.charAt(col);
          influenceGrid[row][col] = (c == 'I' || c == 'C');
        }
      }


      Card card = new SingleCard(name, cost, value, influenceGrid);
      cards.add(card);
    }
    scanner.close();
    return cards;
  }

  public List<Card> getCurrentPlayerHand() {
    if (currentTurn == Player.RED) {
      return new ArrayList<>(redHand);
    } else {
      return new ArrayList<>(blueHand);
    }
  }

  // Gets the winner of the game by adding up all the rows, more complex
  public Player getWinner() {
    if (!isGameOver()) {
      throw new IllegalStateException("Game must be over to determine a winner");
    }
    int redTotalScore = 0;
    int blueTotalScore = 0;
    // For each row, determine who won that row
    for (int row = 0; row < board.getRows(); row++) {
      int redRowScore = board.getRowScore(row, Player.RED);
      int blueRowScore = board.getRowScore(row, Player.BLUE);
      if (redRowScore > blueRowScore) {
        redTotalScore += redRowScore;
      } else {
        blueTotalScore += blueRowScore;
      }
    }
    if (redTotalScore > blueTotalScore) {
      return Player.RED; // Red wins
    } else if (redTotalScore == blueTotalScore) {
      return null; // Tie
    } else {
      return Player.BLUE; // Blue wins
    }
  }

  /**
   * Adds the model listener to the model.
   *
   * @param listener listener
   */
  public void addModelListener(ModelFeatures listener) {
    listeners.add(listener);
  }

  // Helper methods
  public List<Card> getRedHand() {
    return redHand;
  }

  public List<Card> getBlueHand() {
    return blueHand;
  }

  public int getPassedLastTurn() {
    return passedLastTurn;
  }

  public int getNumRows() {
    return board.getRows();
  }

  public int getNumCols() {
    return board.getCols();
  }

  @Override
  public int getRowScore(Player player, int row) {
    return board.getRowScore(row, player);
  }

}
