package Sanguine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import Sanguine.Model.Board;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;
import Sanguine.Model.SingleCard;
import java.io.IOException;
import org.junit.Test;

public class SanguineBoardTests {
  //Tests that the board creates correctly
  @Test
  public void testBoardInitialization() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    // First column should have red pawns
    assertEquals(Player.RED, board.getCellAt(0, 0).getOwner());
    assertEquals(1, board.getCellAt(0, 0).getPawnCount());

    // Last column should have blue pawns
    assertEquals(Player.BLUE, board.getCellAt(4, 0).getOwner());
    assertEquals(1, board.getCellAt(0, 0).getPawnCount());

    // middle columns should be empty
    assertTrue(board.getCellAt(0, 2).isEmpty());
  }

  @Test
  public void testCanAcceptCard() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();
    assertTrue(board.getCellAt(0,0).canAcceptCard(Player.RED, 1));
    assertFalse(board.getCellAt(2, 2).canAcceptCard(Player.RED, 3));
    assertFalse(board.getCellAt(0, 0).canAcceptCard(Player.BLUE, 2));
  }

  @Test
  public void  testCanAcceptPawns() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

  }

  @Test
  public void testRowScoreCalculator() throws IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs/BluePlayer.txt", 5);
    Board board = model.getBoard();

    //Starts off with no cards and a score of 0
    assertEquals(0, board.getRowScore(0, Player.RED));
    assertEquals(0, board.getRowScore(0, Player.BLUE));

    //Place a red card with a value of 3
    boolean[][] influence = new boolean[5][5];
    influence [2][2] = true;
    SingleCard redCard = new SingleCard("TestRed", 1, 3, influence);
    board.getCellAt(0, 0).placeCard(redCard, Player.RED);

    //Red should be left with a score of 3 in row 0
    assertEquals(3, board.getRowScore(0, Player.RED));
    assertEquals(0, board.getRowScore(0, Player.BLUE));

    //Place a blue card with a value of 2
    SingleCard blueCard = new SingleCard("TestBlue", 1, 2, influence);
    board.getCellAt(0, 4).placeCard(blueCard, Player.BLUE);

    //Blue should now have a score of 2
    assertEquals(3, board.getRowScore(0, Player.RED));
    assertEquals(2, board.getRowScore(0, Player.BLUE));

  }

  @Test
  public void testBasicInfluence(){
    Board board = new Board(3, 5);

    // Create influence grid with influence on all sides
    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    influence[1][2] = true;
    influence[3][2] = true;
    influence[2][1] = true;
    influence[2][3] = true;

    SingleCard card = new SingleCard("Across", 1, 1, influence);

    //Place card at center of board and apply influence
    board.addInfluence(1, 2, card, Player.RED);

    //Check that pawns were added to cells that were influenced
    assertEquals(1, board.getCellAt(0,2).getPawnCount());
    assertEquals(Player.RED, board.getCellAt(0, 2).getOwner());

    assertEquals(1, board.getCellAt(2, 2).getPawnCount());
    assertEquals(Player.RED, board.getCellAt(2, 2).getOwner());

    assertEquals(1, board.getCellAt(1, 1).getPawnCount());
    assertEquals(Player.RED, board.getCellAt(1, 1).getOwner());

    assertEquals(1, board.getCellAt(1, 3).getPawnCount());
    assertEquals(Player.RED, board.getCellAt(1, 3).getOwner());
  }

  @Test
  public void testBlueInfluenceMirroring() {
    Board board = new Board(3, 5);

    boolean[][] influence = new boolean[5][5];
    influence[2][2] = true;
    influence[2][3] = true;
    influence[2][4] = true;

    SingleCard card = new SingleCard("RightInfluence", 1, 1, influence);

    board.addInfluence(1, 1, card, Player.RED);
    assertEquals(1, board.getCellAt(1, 2).getPawnCount());
    assertEquals(1, board.getCellAt(1, 3).getPawnCount());

    board = new Board(3,5);

    board.addInfluence(1, 3, card, Player.BLUE);
    assertEquals(1, board.getCellAt(1, 2).getPawnCount());
    assertEquals(1, board.getCellAt(1,1).getPawnCount());

  }
}
