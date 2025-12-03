import Sanguine.Model.Card;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;
import Sanguine.View.SanguineTextualView;
import Sanguine.View.TextualView;

import java.io.File;
import java.util.List;

/**
 * Class with main method to demonstrate Sanguine gameplay
 */
public class Sanguine {
  /**
   * Main method to run the Sanguine game.
   *
   * @param args command line arguments - expects deck file path
   */
  public static void main(String[] args) {
    if (args.length < 1) {
      System.out.println("Usage: java Sanguine <deck_file_path>");
      System.out.println("Please provide the path to the deck configuration file.");
      return;
    }

    String filePath = "docs" + File.separator + args[0];
    File deckFile = new File(filePath);

    if (!deckFile.exists()) {
      System.out.println("Error: Deck file not found at: " + filePath);
      System.out.println("Please make sure the file exists in the docs folder.");
      return;
    }

    try {
      // Create model and view
      SanguineModel model = new SanguineModel();
      TextualView view = new SanguineTextualView();

      // Initialize game: 3 rows, 5 columns, same deck for both players, hand size 5
      model.startGame(3, 5, filePath, filePath, 5);

      model.drawCard();

      // Print initial board state
      System.out.println(view.toString(model));
      System.out.println();

      // Play the game automatically
      while (!model.isGameOver()) {
        Player currentPlayer = model.getCurrentTurn();
        boolean cardPlayed = tryPlayCard(model, currentPlayer);

        if (!cardPlayed) {
          model.passTurn();
          System.out.println("Player " + currentPlayer + " passed.");
          model.drawCard();
        }

        // Print board after each action
        System.out.println(view.toString(model));
        System.out.println();
      }

      // Determine and announce winner
      Player winner = model.getWinner();
      if (winner == null) {
        System.out.println("Game ended in a tie!");
      } else {
        System.out.println("Player " + winner + " wins!");
      }

    } catch (Exception e) {
      System.out.println("Error: " + e.getMessage());
    }
  }

  /**
   * Attempts to play a card for the current player.
   * Tries each card in hand at each valid position.
   *
   * @param model  the game model
   * @param player the current player
   * @return true if a card was successfully played, false otherwise
   */
  private static boolean tryPlayCard(SanguineModel model, Player player) {
    List<Card> hand = model.getCurrentPlayerHand();

    // Try each card in the hand
    for (Card card : hand) {
      // Try each position on the board
      for (int row = 0; row < model.getBoard().getRows(); row++) {
        for (int col = 0; col < model.getBoard().getCols(); col++) {
          try {
            model.playCard(card, row, col);
            System.out.println("Player " + player + " played " + card.getName() +
                " at (" + row + ", " + col + ")");
            return true;  // Successfully played a card
          } catch (IllegalArgumentException | IllegalStateException e) {
            continue;
          }
        }
      }
    }
    return false;
  }
}