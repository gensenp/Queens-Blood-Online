package Strategy;

import Sanguine.Model.Card;
import Sanguine.Model.Player;
import Sanguine.Model.ReadOnlySanguineModel;
import java.util.List;

/**
 * Interface for strategy.
 */
public interface Strategy {

  /**
   * Chooses a list of moves for the given player.
   * Returns a list of equally good moves (may contain just one move).
   *
   * @param model  read only game model
   * @param player player
   * @return List of moves
   */
  List<Move> chooseMoves(ReadOnlySanguineModel model, Player player);

  /**
   * choose a single move for the given player.
   * returns the first move from choosemoves, null if no moves available.
   *
   * @param model  read only game model
   * @param player player to choose a move for
   * @return a move, or null if no valid moves
   */
  default Move chooseMove(ReadOnlySanguineModel model, Player player) {
    List<Move> moves = chooseMoves(model, player);
    return moves.isEmpty() ? null : moves.get(0);
  }
}


