package Strategy;

import Sanguine.Model.Card;
import Sanguine.Model.Player;
import Sanguine.Model.ReadOnlySanguineModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Strategy for a player to win a certain row by making their score higher than their opponent's.
 * Rows are visited from top-down.
 */
public class MaximizeRowScoreStrategy implements Strategy {

  @Override
  public List<Move> chooseMoves(ReadOnlySanguineModel model, Player player) {
    List<Move> moves = new ArrayList<>();
    List<Card> hand = model.getCurrentPlayerHand();
    Player opponent = (player == Player.RED) ? Player.BLUE : Player.RED;

    for (int row = 0; row < model.getNumRows(); row++) {
      int playerRowScore = model.getRowScore(player, row);
      int opponentRowScore = model.getRowScore(opponent, row);

      if (playerRowScore > opponentRowScore) {
        continue;
      }

      for (Card card : hand) {
        for (int col = 0; col < model.getNumCols(); col++) {
          if (model.isLegalMove(card, row, col)) {
            int newPlayerScore = playerRowScore + card.getValue();
            if (newPlayerScore > opponentRowScore) {
              moves.add(new Move(card, row, col));
              return moves;
            }
          }
        }
      }
    }
    return moves;
  }
}
