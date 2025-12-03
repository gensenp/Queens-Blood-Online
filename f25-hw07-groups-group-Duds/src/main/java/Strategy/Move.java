package Strategy;

import Sanguine.Model.Card;

/**
 * Represents a move in Sanguine.
 */
class Move {
  public final Card card;
  public final int row;
  public final int col;

  public Move(Card card, int row, int col) {
    this.card = card;
    this.row = row;
    this.col = col;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof Move)) {
      return false;
    }
    Move move = (Move) obj;
    return row == move.row && col == move.col && card.equals(move.card);
  }

  @Override
  public String toString() {
    return String.format("Move(card=%s, row=%d, col=%d)", card.getName(), row, col);
  }

  @Override
  public int hashCode() {
    return card.hashCode() + 31 * row + 31 * 31 * col;
  }
}
