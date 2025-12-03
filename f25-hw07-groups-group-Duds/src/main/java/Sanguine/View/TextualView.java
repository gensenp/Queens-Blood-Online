package Sanguine.View;

import Sanguine.Model.SanguineModel;

/**
 * Renders the current state of the game as a textual representation.
 */
public interface TextualView {

  /**
   * toString renders the entire model.
   *
   * @param model gets a model.
   * @return Textual representation of the model
   */
  String toString(SanguineModel model);

}
