package Sanguine.View;

import javax.swing.JFrame;

/**
 * SanguineView represents the frame.
 */
public interface SanguineView {

  /**
   * makes the window visible.
   */
  void setEnabled(boolean enabled);

  /**
   * redraws everything.
   */
  void refresh();

  /**
   * Sets the listener for any actions.
   *
   * @param features features.
   */
  void setListener(ViewFeatures features);

  /**
   * Displays the board.
   */
  void display();

}
