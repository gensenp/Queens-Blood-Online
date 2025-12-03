package Sanguine.View;

/**
 * Listener interface - player actions the view publishes.
 * Basically all the stuff that the controller will handle.
 * The controller handles quitting, choosing a card, choosing a cell, and confirming or passing a move.
 */
public interface ViewFeatures {

  /**
   * Confirm the move. in essence works like a playcard.
   */
  void confirmMove(int cardIndex, int row, int col);

  /**
   * Pass your move.
   */
  void passMove();

}
