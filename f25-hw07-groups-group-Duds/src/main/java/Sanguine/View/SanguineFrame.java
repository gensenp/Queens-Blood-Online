package Sanguine.View;

import Sanguine.Model.ReadOnlySanguineModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JScrollPane;


/**
 * Class that creates window for the Sanguine game.
 */
public class SanguineFrame extends JFrame implements SanguineView {
  private SanguinePanel panel;
  private ReadOnlySanguineModel model;

  /**
   * Creates a view for the model.
   *
   * @param model the read-only model to display
   */
  public SanguineFrame(ReadOnlySanguineModel model) {
    super("Sanguine Game");

    if (model == null) {
      throw new IllegalArgumentException("Model cannot be null");
    }

    this.model = model;
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    this.panel = new SanguinePanel(model);
    this.setLayout(new BorderLayout());

    JScrollPane scrollPane = new JScrollPane(panel);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

    this.add(scrollPane, BorderLayout.CENTER);

    setInitialSize();

    this.setLocationRelativeTo(null);

    this.setResizable(true);

    this.pack();

  }

  /**
   * Sets the initial size of the window based on the board dimensions.
   */
  private void setInitialSize() {
    int cellSize = 80;
    int handHeight = 150;

    int boardWidth = model.getBoard().getCols() * cellSize + 100;
    int boardHeight = model.getBoard().getRows() * cellSize;

    int windowWidth = Math.max(boardWidth, 800);
    int windowHeight = boardHeight + handHeight + 50;

    panel.setPreferredSize(new Dimension(windowWidth, windowHeight));

    this.setMinimumSize(new Dimension(600, 400));
  }

  /**
   * Makes the window visible.
   */
  public void setEnabled(boolean enabled) {
    panel.setEnabled(enabled);
  }

  public void display() {
    this.setVisible(true);
  }

  /**
   * Refreshes the view be repainting the panel.
   */
  public void refresh() {
    if (panel != null) {
      panel.repaint();
    }
    this.revalidate();
  }


  /**
   * Adds a features listener for handling the user interactions.
   *
   * @param features features
   */
  @Override
  public void setListener(ViewFeatures features) {
    //Will be used for controller
    panel.addFeaturesListener(features);
  }

  /**
   * Gets the game panel to test.
   *
   * @return the game panel
   */
  protected SanguinePanel getPanel() {
    return this.panel;
  }
}
