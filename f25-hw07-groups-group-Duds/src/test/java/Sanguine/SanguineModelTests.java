package Sanguine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import Sanguine.Model.Board;
import Sanguine.Model.Card;
import Sanguine.Model.Cell;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;
import Sanguine.Model.SingleCard;
import java.io.IOException;
import java.util.List;
import org.junit.Test;

public class SanguineModelTests {

  // test card
  SingleCard testCard = new SingleCard("Test", 1, 1, new boolean[5][5]);

  // Basic tests for functionality
  @Test
  public void testGameFailStart() {
    SanguineModel model = new SanguineModel();
    assertNull(model.getCurrentTurn());
    assertFalse(model.isGameOver());
  }

  @Test
  public void testStartGame() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    assertEquals(Player.RED, model.getCurrentTurn());
    assertNotNull(model.getBoard());
    assertFalse(model.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void testPassBeforeGameStarts() {
    SanguineModel model = new SanguineModel();
    model.passTurn();
  }

  @Test
  public void testIsEmpty() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();
    assertTrue(board.getCellAt(0, 2).isEmpty());
    assertFalse(board.getCellAt(0, 0).isEmpty());
  }

  @Test
  public void testPassTurn() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    assertEquals(Player.RED, model.getCurrentTurn());
    model.passTurn();
    assertEquals(Player.BLUE, model.getCurrentTurn());
  }

  @Test
  public void testGameOver() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    assertEquals(Player.RED, model.getCurrentTurn());
    model.passTurn();
    assertEquals(Player.BLUE, model.getCurrentTurn());
    model.passTurn();
    assertEquals(Player.RED, model.getCurrentTurn());
    assertTrue(model.isGameOver());
  }

  @Test
  public void testReadDeck() throws IOException {
    SanguineModel model = new SanguineModel();
    List<Card> deck = model.readDeck("docs/RedPlayer.txt");

    assertFalse(deck.isEmpty());
    assertNotNull(deck.get(0).getName());
    assertTrue(deck.get(0).getCost() >= 1 && deck.get(0).getCost() <= 3);
    assertTrue(deck.get(0).getValue() > 0);
  }

  @Test
  public void testPlayCardPlaysCard() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();
    Cell cell = board.getCellAt(0, 0);

    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    Card card = new SingleCard("Test", 1, 1, influence);

    model.playCard(card, 0, 0);

    assertTrue(cell.hasCard());
    assertEquals(card, cell.getCardAt());
    assertEquals(Player.RED, cell.getOwner());
    assertEquals(0, cell.getPawnCount());
  }

  @Test
  public void testPlayCardAppliesInfluence() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();
    // Create influence grid
    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    influence[3][2] = true;
    influence[2][3] = true;
    influence[2][1] = true;
    SingleCard security = new SingleCard("Security", 1, 1, influence);
    model.playCard(security, 0, 0);
    assertEquals(1, board.getCellAt(1, 0).getPawnCount());
    assertEquals(1, board.getCellAt(0, 1).getPawnCount());
  }

  @Test(expected = IllegalStateException.class)
  public void testPlayCardBeforeStartingGame() {
    SanguineModel model = new SanguineModel();
    SingleCard DN = new SingleCard("67", 3, 5, new boolean[5][5]);
    model.playCard( DN, 5, 3);
  }
  
  @Test(expected = IllegalArgumentException.class)
  public void testPlayCardInUnreachableSpot() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Card card = new SingleCard("Test", 1, 1, new boolean[5][5]);
    model.playCard(card, 10, 10);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testPlayCardOnOpponentPawns() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs.BluePlayer.txt", 5);

    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    Card card = new SingleCard("Test", 1, 1, influence);

    model.playCard(card, 0, 4); // can't play a red card on the blue pawns
  }

  @Test
  public void testPlayCardConvertsOpponentsPawns() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();
    board.getCellAt(1, 1).addPawn(Player.BLUE);

    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    influence[2][3] = true;
    influence[3][2] = true;
    SingleCard testCard = new SingleCard("Test", 1, 1, influence);
    model.playCard(testCard, 1, 0);

    Cell cell = board.getCellAt(1, 1);
    assertEquals(1, cell.getPawnCount());
    assertEquals(Player.RED, cell.getOwner());
  }

  @Test
  public void testPlayCardRemovesFromHand() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    List<Card> redHand = model.getRedHand();
    int initialSize = redHand.size();

    SingleCard card = new SingleCard("test", 1, 1, new boolean[5][5]);
    model.playCard(card, 1, 1);

    assertEquals(initialSize, redHand.size());
    assertFalse(redHand.contains(card));
  }

  @Test
  public void testPlayCardSwitchesTurn() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    assertEquals(Player.RED, model.getCurrentTurn());

    Card card = new SingleCard("Test", 1, 1, new boolean[5][5]);
    model.playCard(card, 0, 0);
    assertEquals(Player.BLUE, model.getCurrentTurn());
  }

  @Test
  public void testPlayCardWorksPassCounter() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    model.passTurn();
    assertEquals(1, model.getPassedLastTurn());

    model.playCard(testCard, 1, 1);
    assertEquals(0, model.getPassedLastTurn());
  }

  @Test
  public void testGetWinnerRedWins() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    model.playCard(testCard, 0, 0);
    model.playCard(testCard, 0, 4);

  }

}
