package Sanguine.Model;

/**
 * Cell class - what responsibilities does a cell have?
 */
public class Cell implements CellInterface {
  private Card card;
  protected int pawnCount;
  private Player owner;

  /**
   * Constructs a cell with an initial pawn owned by the player.
   *
   * @param owner the player who owns the initial pawn
   */
  public Cell(Card card, int pawnCount, Player owner) {
    this.card = card;
    this.pawnCount = pawnCount;
    this.owner = owner;
  }

  /**
   * Constructs an empty cell with no card, no pawns, and no owner.
   * Used for cells in the middle columns of the board.
   */
  public Cell() {  // For empty cells
    this.card = null;
    this.pawnCount = 0;
    this.owner = null;
  }

  public boolean isEmpty() {
    return card == null && pawnCount == 0;
  }

  public boolean hasCard() {
    return card != null;
  }

  public Card getCardAt() {
    return card;
  }

  public int getPawnCount() {
    return pawnCount;
  }

  public boolean hasPawns() {
    return pawnCount > 0;
  }

  public Player getOwner() {
    return owner;
  }

  public boolean canAcceptCard(Player player, int cardCost) {
    return card == null && pawnCount >= cardCost && owner == player;
  }

  public void placeCard(Card card, Player player) {
    this.card = card;
    this.pawnCount = 0;
    this.owner = player;
  }

  public void addPawn(Player player) throws IllegalArgumentException {
    if (this.pawnCount == 3) {
      throw new IllegalStateException("Cannot add a pawn to a cell with 3 pawns already");
    }
    if (card != null) {
      return;
    }
    if (isEmpty()) {
      this.pawnCount = 1;
      this.owner = player;
      return;
    }
    if (owner == player) {
      if (pawnCount < 3) {
        pawnCount++;
      }
    } else {
      // Opponent owns the pawns - transfer ownership without incrementing
      this.owner = player;
      return;
    }
  }

}
