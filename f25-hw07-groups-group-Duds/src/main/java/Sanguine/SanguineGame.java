package Sanguine;

import Sanguine.Controller.PlayerController;
import Sanguine.Model.Card;
import Sanguine.Model.Model;
import Sanguine.Model.Player;
import Sanguine.Model.SanguineModel;
import Sanguine.View.SanguineFrame;
import Sanguine.View.SanguineView;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Main class.
 */
public class SanguineGame {

  /**
   * Main class to run the game from.
   *
   * @param args String[] args
   */
  public static void main(String[] args) {
    String deckPath = findDeckFile();

    if (deckPath == null) {
      System.out.println("Error: Could not find deck configuration file.");
      System.out.println("Please create a deck file");
      System.out.println("The game will exit.");
      return;
    }
    try {
      Model model = new SanguineModel();
      model.startGame(5, 7, deckPath, deckPath, 6);

      System.out.println("Red player hand size: " + model.getCurrentPlayerHand().size());
      System.out.println("Current player: " + model.getCurrentTurn());

      // Create views, one for each player
      SanguineView redView = new SanguineFrame(model);
      SanguineView blueView = new SanguineFrame(model);

      // Create controllers, one for each player
      PlayerController redController = new PlayerController(model, redView, Player.RED);
      PlayerController blueController = new PlayerController(model, blueView, Player.BLUE);

      redView.display();
      blueView.display();

    } catch (IOException e) {
      System.err.println("Error reading deck file: " + e.getMessage());
      e.printStackTrace();
    } catch (Exception e) {
      System.err.println("Error starting game: " + e.getMessage());
      e.printStackTrace();
    }
  }

  private static String findDeckFile() {
    String [] possiblePaths = {
        "docs/RedPlayer.txt",
        "docs/BluePlayer.txt",
        "RedPlayer.txt",
        "BluePlayer.txt"
    };

    for (String path : possiblePaths) {
      File file = new File(path);
      if (file.exists() && file.isFile()) {
        return path;
      }
    }

    return null;
  }
}
