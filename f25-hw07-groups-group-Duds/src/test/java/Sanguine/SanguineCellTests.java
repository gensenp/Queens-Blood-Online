package Sanguine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import Sanguine.Model.Board;
import Sanguine.Model.Cell;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;
import Sanguine.Model.SingleCard;
import java.io.IOException;
import org.junit.Test;

public class SanguineCellTests {
  @Test
  public void testEmptyCell() {
    Cell cell = new Cell();
    assertTrue(cell.isEmpty());
  }

  @Test
  public void testCellWithPawn() {
    Cell cell = new Cell(null, 1, Player.RED);
    assertFalse(cell.hasCard());
    assertEquals(1, cell.getPawnCount());
    assertEquals(Player.RED, cell.getOwner());
  }

  @Test
  public void testHasCard() {
    SingleCard Sweeper = new SingleCard("Sweeper", 2, 5, new boolean[5][5]);
    Cell cell = new Cell(Sweeper, 0, Player.RED);
    cell.placeCard(Sweeper, Player.RED);
    assertTrue(cell.hasCard());
    assertFalse(cell.isEmpty());
  }

  @Test
  public void testMaxThreePawnsOnCell() throws IllegalStateException, IOException {
    SanguineModel model = new SanguineModel();
    model.startGame(3, 5, "docs/RedPlayer.txt", "docs.BluePlayer.txt", 5);
    Board board = model.getBoard();
    Cell cell = new Cell(null, 3, Player.RED);

    cell.addPawn(Player.RED);
    // Should throw illegal state when you attempt to add more than 3 pawns to a cell
  }


}
