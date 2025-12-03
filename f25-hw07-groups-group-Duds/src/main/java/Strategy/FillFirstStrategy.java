package Strategy;

import Sanguine.Model.Card;
import Sanguine.Model.Player;
import Sanguine.Model.ReadOnlySanguineModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Fill first strategy.
 */
public class FillFirstStrategy implements Strategy {

  @Override
  public List<Move> chooseMoves(ReadOnlySanguineModel model, Player player) {
    List<Move> moves = new ArrayList<>();
    List<Card> hand = model.getCurrentPlayerHand();

    // Try each card on the board
    for (Card card : hand) {
      for (int row = 0; row < model.getNumRows(); row++) {
        for (int col = 0; col < model.getNumCols(); col++) {
          if (model.isLegalMove(card, row, col)) {
            moves.add(new Move(card, row, col));
            return moves;
          }
        }
      }
    }
    return moves; // empty list if no valid moves
  }
}
