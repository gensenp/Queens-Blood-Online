package Sanguine.Model;

/**
 * Interface for any features that the model has. Most notably, notifying which turn/player it is.
 */
public interface ModelFeatures {

  /**
   * Notifies the user if it's their turn.
   */
  void notifyTurn(Player player);
}
