package Strategy;

import Sanguine.Model.Board;
import Sanguine.Model.Card;
import Sanguine.Model.Player;
import Sanguine.Model.SingleCard;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates the text transcript that prints to the terminal.
 */
public class TranscriptGenerator {

  /**
   * Main class.
   *
   * @param args String[]
   */
  public static void main(String[] args) {
    List<Card> redHand = createTestHand();
    List<Card> blueHand = new ArrayList<>();

    generateFillFirstTranscript(redHand, blueHand);

    generateMaximizeRowScoreTranscript(redHand, blueHand);
  }

  private static List<Card> createTestHand() {
    List<Card> hand = new ArrayList<>();

    boolean[][] grid1 = new boolean[5][5];
    grid1[2][2] = true;
    grid1[1][2] = true;
    hand.add(new SingleCard("Security", 1, 1, grid1));

    boolean[][] grid2 = new boolean[5][5];
    grid2[2][2] = true;
    grid2[3][2] = true;
    hand.add(new SingleCard("Wolf", 1, 2, grid2));

    boolean[][] grid3 = new boolean[5][5];
    grid3[2][2] = true;
    grid3[1][2] = true;
    grid3[2][1] = true;
    grid3[2][3] = true;
    hand.add(new SingleCard("Queen", 1, 1, grid3));

    return hand;
  }

  private static void generateFillFirstTranscript(List<Card> redHand, List<Card> blueHand) {
    try (PrintWriter writer = new PrintWriter(
        new FileWriter("strategy-transcript-first.txt"))) {

      writer.println("FillFirst Strategy Transcript");
      writer.println("============================");
      writer.println("Player: RED");
      writer.println("Board: 3 rows x 5 columns");
      writer.println();

      Board board = new Board(3, 5);
      board.getCellAt(0, 0).addPawn(Player.RED);

      MockSanguineModel model = new MockSanguineModel(3, 5, redHand, blueHand, board, Player.RED);

      FillFirstStrategy strategy = new FillFirstStrategy();
      List<Move> moves = strategy.chooseMoves(model, Player.RED);

      List<String> transcript = model.getTranscript();
      for (String entry : transcript) {
        writer.println(entry);
      }
      writer.println();
      writer.println("Result: " + (moves.isEmpty() ? "No move found" : moves.get(0)));

    } catch (IOException e) {
      System.out.println("Error writing transcript: " + e.getMessage());
    }
  }

  private static void generateMaximizeRowScoreTranscript(
      List<Card> redHand, List<Card> blueHand) {
    try (PrintWriter writer = new PrintWriter(
        new FileWriter("strategy-transcript-score.txt"))) {

      writer.println("MaximizeRowScore Strategy Transcript");
      writer.println("===================================");
      writer.println("Player: RED");
      writer.println("Board: 3 rows x 5 columns");
      writer.println();

      Board board = new Board(3, 5);
      MockSanguineModel model = new MockSanguineModel(3, 5, redHand, blueHand, board, Player.RED);
      board.getCellAt(0, 0).addPawn(Player.RED);

      MaximizeRowScoreStrategy strategy = new MaximizeRowScoreStrategy();
      List<Move> moves = strategy.chooseMoves(model, Player.RED);

      List<String> transcript = model.getTranscript();
      for (String entry : transcript) {
        writer.println(entry);
      }
      writer.println();
      writer.println("Result: " + (moves.isEmpty() ? "No move found" : moves.get(0)));
    } catch (IOException e) {
      System.out.println("Error writing transcript: " + e.getMessage());
    }
  }
}
