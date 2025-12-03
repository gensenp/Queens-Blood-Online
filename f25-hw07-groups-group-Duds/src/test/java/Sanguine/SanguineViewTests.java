package Sanguine;

import static org.junit.Assert.*;

import Sanguine.Model.SanguineModel;
import Sanguine.Model.SingleCard;
import Sanguine.Model.Player;
import Sanguine.Model.Board;
import Sanguine.View.SanguineTextualView;
import Sanguine.View.TextualView;
import java.io.IOException;
import org.junit.Before;
import org.junit.Test;

public class SanguineViewTests {

  private TextualView view;
  private SanguineModel model;
}

//one test that it gets initialized
// do a test where you play some
//one test that if model is null, return nothing
//one test that if board is null, return nothing