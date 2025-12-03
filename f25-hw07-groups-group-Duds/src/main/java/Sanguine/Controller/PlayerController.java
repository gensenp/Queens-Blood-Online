package Sanguine.Controller;

import Sanguine.Model.Card;
import Sanguine.Model.Model;
import Sanguine.Model.ModelFeatures;
import Sanguine.Model.Player;
import Sanguine.View.SanguineView;
import Sanguine.View.ViewFeatures;
import javax.swing.JOptionPane;

/**
 * Controller class for a player.
 */
public class PlayerController implements ViewFeatures, ModelFeatures {
  private Model model;
  private SanguineView view;
  private Player myPlayer;

  /**
   * This constructor needs to take in a player implementation, whoever is currently playing:
   * either machine or human, and the according view. It also needs to get input from the model.
   *
   * @param model Model we take in.
   * @param view View we take in.
   * @param player we get which player we want to control.
   */
  public PlayerController(Model model, SanguineView view, Player player) {
    this.model = model;
    this.view = view;
    this.myPlayer = player;

    // listen to the view events
    view.setListener(this);
    // listen to the model events
    model.addModelListener(this);
  }

  /**
   * We highlight the cell and then we confirm the move by pressing enter.
   *
   * @param cardIndex card index in the players hand
   * @param row to play to
   * @param col to play to
   */
  @Override
  public void confirmMove(int cardIndex, int row, int col) {
    try {
      Card card = model.getCurrentPlayerHand().get(cardIndex);
      model.playCard(card, row, col);
      view.refresh();
      // throw an error if the move is invalid
    } catch (Exception e) {
      JOptionPane.showMessageDialog(null, e.getMessage());
    }
  }

  @Override
  public void passMove() {
    model.passTurn();
    view.refresh();
  }

  /**
   * Called when model notifies turn change.
   *
   * @param player player
   */
  @Override
  public void notifyTurn(Player player) {
    // setenabled if player is myplayer.
    view.setEnabled(myPlayer == player);
    view.refresh();
  }
}
