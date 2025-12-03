package Sanguine.View;

import Sanguine.Model.Card;
import Sanguine.Model.Cell;
import Sanguine.Model.Player;
import Sanguine.Model.ReadOnlySanguineModel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.swing.JPanel;
import javax.swing.event.MouseInputAdapter;

/**
 * SanguinePanel implements the Panel interface.
 */
public class SanguinePanel extends JPanel {
  private ViewFeatures features;
  private final ReadOnlySanguineModel model;
  private boolean mouseIsDown;
  private int selectedRow = -1;
  private int selectedCol = -1;
  private int selectedCardIndex = -1;
  private boolean enabled = true;

  /**
   * Creates the panel for viewing the model and listening for mouse clicks and motions.
   *
   * @param model the model that we display
   */
  public SanguinePanel(ReadOnlySanguineModel model) {
    this.model = Objects.requireNonNull(model);

    MouseEventsListener listener = new MouseEventsListener();
    addMouseListener(listener);
    addMouseMotionListener(listener);

    KeyboardAdapter keyListener = new KeyboardAdapter();
    addKeyListener(keyListener);

    setFocusable(true);
    requestFocusInWindow();

    setPreferredSize(new Dimension(800, 600));
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;

    drawBoard(g2d);
    drawHand(g2d);
    drawScores(g2d);
  }

  private void drawBoard(Graphics2D g) {
    int numRows = model.getNumRows();
    int numCols = model.getNumCols();

    int boardHeight = getHeight() - 200;
    int scoreMargin = 40;

    int boardWidth = getWidth() - (2 * scoreMargin);
    int cellWidth = boardWidth / numCols;
    int cellHeight = boardHeight / numRows;

    for (int row = 0; row < numRows; row++) {
      for (int col = 0; col < numCols; col++) {
        int x = scoreMargin + (col * cellWidth);
        int y = row * cellHeight;
        drawCell(g, row, col, x, y, cellWidth, cellHeight);
      }
    }
  }

  private void drawCell(Graphics2D g, int row, int col, int x, int y, int w, int h) {
    if (row == selectedRow && col == selectedCol) {
      g.setColor(Color.CYAN);
    } else {
      g.setColor(Color.GRAY);
    }
    // Fill the cell
    g.fillRect(x, y, w, h);

    // Draw the border
    g.setColor(Color.BLACK);
    g.drawRect(x, y, w, h);

    Cell cell = model.getBoard().getCellAt(row, col);

    if (cell.hasPawns()) {
      drawPawns(g, cell, x, y, w, h);
    }
    if (cell.hasCard()) {
      drawCardOnBoard(g, cell.getCardAt(), cell.getOwner(), x, y, w, h);
    }
  }

  private void drawPawns(Graphics2D g, Cell cell, int x, int y, int w, int h) {
    // Number of pawns to put on the board
    int numPawns = cell.getPawnCount();
    // owner of the pawns
    Player owner = cell.getOwner();

    g.setColor(owner == Player.RED ? Color.RED : Color.BLUE);

    // Draw circles for pawns
    int pawnSize = Math.max(4, Math.min(w, h) / 8);
    int spacing = pawnSize + 2;
    int startX = x + (w - (numPawns * spacing - 2)) / 2; // Center horizontally
    int centerY = y + h / 2;

    for (int i = 0; i < numPawns; i++) {
      int dotX = startX + i * spacing;
      g.fillOval(dotX, centerY - pawnSize / 2, pawnSize, pawnSize);
    }
  }

  private void drawHand(Graphics2D g) {
    List<Card> hand = model.getCurrentPlayerHand();

    if (hand.isEmpty()) {
      return;
    }

    int cardHeight = 200;
    int handY = getHeight() - cardHeight;

    // set background
    if (model.getCurrentTurn() == Player.RED) {
      g.setColor(new Color(238, 100, 100)); // light red
    } else {
      g.setColor(new Color(144, 213, 255)); // light blue
    }
    g.fillRect(0, handY, getWidth(), cardHeight);

    int cardWidth = getWidth() / hand.size();

    for (int iterator = 0; iterator < hand.size(); iterator++) {
      int x = iterator * cardWidth;
      int y = getHeight() - cardHeight;

      if (iterator == selectedCardIndex) {
        g.setColor(Color.CYAN);
        g.fillRect(x, y, cardWidth, cardHeight);
      }
      drawCard(g, hand.get(iterator), x, y, cardWidth, cardHeight);
    }
  }

  private void drawCard(Graphics2D g, Card card, int x, int y, int w, int h) {
    // display the card name
    g.setColor(Color.BLACK);
    g.drawString(card.getName(), x + 5, y + 15);

    // display the card cost at x and y coordinates
    g.drawString("Cost: " + card.getCost(), x + 5, y + 30);

    // display the card value at x and y coordinates
    g.drawString("Value: " + card.getValue(), x + 5, y + 45);

    drawInfluenceGrid(g, card, x + 5, y + 60);
  }

  private void drawCardOnBoard(Graphics2D g, Card card, Player owner, int x, int y, int w, int h) {
    if (owner == Player.RED) {
      g.setColor(Color.RED);
    } else {
      g.setColor(Color.BLUE);
    }
    g.fillRect(x, y, w, h);

    // Draw the card value as a large black number in the center
    g.setColor(Color.BLACK);
    g.setFont(new Font("Arial", Font.BOLD, Math.min(w, h) / 2));

    String valueText = String.valueOf(card.getValue());
    FontMetrics fm = g.getFontMetrics();

    int textX = x + (w - fm.stringWidth(valueText)) / 2;
    int textY = y + ((h - fm.getHeight()) / 2) + fm.getAscent();

    g.drawString(valueText, textX, textY);
    g.setFont(new Font("Arial", Font.PLAIN, 12));
  }


  // make this a full fledged thing
  private void drawInfluenceGrid(Graphics2D g, Card card, int x, int y) {
    boolean[][] grid = card.getInfluenceGrid();
    int cellSize = 10;

    for (int row = 0; row < grid.length; row++) {
      for (int col = 0; col < grid[0].length; col++) {


        boolean isCardPosition = (row == 2 && col == 2);
        if (grid[row][col] && isCardPosition) {
          g.setColor(Color.YELLOW);
          g.fillRect(x + col * cellSize, y + row * cellSize, cellSize, cellSize);
        } else if (grid[row][col]) {
          g.setColor(Color.CYAN);
          g.fillRect(x + col * cellSize, y + row * cellSize, cellSize, cellSize);
        }  else {
          g.setColor(Color.GRAY);
          g.fillRect(x + col * cellSize, y + row * cellSize, cellSize, cellSize);

          g.setColor(Color.BLACK);
          g.drawRect(x + col * cellSize, y + row * cellSize, cellSize, cellSize);
        }
      }
      g.setColor(Color.BLACK);
      g.drawRect(x, y, grid[0].length * cellSize, grid.length * cellSize);
    }
  }

  private void drawScores(Graphics2D g) {
    int numRows = model.getNumRows();
    int numCols = model.getNumCols();

    if (numRows == 0 || numCols == 0 || getWidth() == 0 || getHeight() == 0) {
      return; // Don't draw if dimensions are invalid
    }

    int scoreMargin = 40;
    int boardHeight = getHeight() - 200;
    int cellHeight = boardHeight / numRows;

    g.setFont(new Font("Arial", Font.BOLD, 14));
    // Leftmost row
    for (int row = 0; row < model.getNumRows(); row++) {
      int redScore = model.getRowScore(Player.RED, row);
      int blueScore = model.getRowScore(Player.BLUE, row);

      int scoreY = row * cellHeight + cellHeight / 2;

      if (blueScore > 0) {
        int scoreX = getWidth() - 30;

        g.setColor(Color.BLUE);
        String blueText = String.valueOf(blueScore);
        g.drawString(blueText, scoreX + 5, scoreY + 5);
      }

      if (redScore > 0) {
        g.setColor(Color.RED);
        g.drawString(String.valueOf(redScore), 15, row * cellHeight + cellHeight / 2 + 5);
      }
    }
  }

  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
    super.setEnabled(enabled);
  }

  public void addFeaturesListener(ViewFeatures features) {
    this.features = features;
  }

  /**
   * Inner class to detect mouse input.
   */
  private class MouseEventsListener extends MouseInputAdapter {

    @Override
    public void mousePressed(MouseEvent e) {
      SanguinePanel.this.mouseIsDown = true;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
      SanguinePanel.this.mouseIsDown = false;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
      handleClick(e.getX(), e.getY());
    }

    // TO-DO: Figure out what was clicked
    private void handleClick(int mouseX, int mouseY) {
      int boardHeight = (getHeight() * 2) / 3;

      if (mouseY < boardHeight) {
        handleBoardClick(mouseX, mouseY);
      } else {
        handleHandClick(mouseX, mouseY);
      }
      repaint();
    }

    private void handleBoardClick(int mouseX, int mouseY) {
      int numRows = model.getNumRows();
      int numCols = model.getNumCols();

      int scoreMargin = 40;
      int boardHeight = getHeight() - 200;
      int boardWidth = getWidth() - (2 * scoreMargin);

      int cellWidth = boardWidth / numCols;
      int cellHeight = boardHeight / numRows;

      int adjustedX = mouseX - scoreMargin;

      if (adjustedX < 0 || adjustedX >= boardWidth) {
        return;
      }

      int col = adjustedX / cellWidth;
      int row = mouseY / cellHeight;

      if (row >= 0 && row < numRows && col >= 0 && col < numCols) {
        if (selectedRow == row && selectedCol == col) {
          selectedRow = -1;
          selectedCol = -1;
        } else {
          selectedRow = row;
          selectedCol = col;
        }
        System.out.println("Cell clicked: (" + row + ", " + col + ")");
      }
    }

    private void handleHandClick(int mouseX, int mouseY) {
      List<Card> hand = model.getCurrentPlayerHand();
      if (hand.isEmpty()) {
        return;
      }

      int cardWidth = getWidth() / hand.size();
      int cardIndex = mouseX / cardWidth;

      if (cardIndex >= 0 && cardIndex < hand.size()) {
        if (selectedCardIndex == cardIndex) {
          selectedCardIndex = -1;
        } else {
          selectedCardIndex = cardIndex;
        }
        System.out.println("Card + " + cardIndex + " clicked from "
            + model.getCurrentTurn() + "'s hand");
      }
    }
  }

  /**
   * Handles keyboard input to pass or confirm a move.
   */
  private class KeyboardAdapter extends KeyAdapter {

    /**
     * Pass the current move.
     */
    public void pass() {
      System.out.println("You passed your move.");
    }

    /**
     * Confirm the current move (stub controller).
     */
    public void confirmMove() {
      System.out.println("You confirmed your move.");
    }

    /**
     * If keyboard press = enter, confirm move, if its "P", pass move.
     *
     * @param e the event to be processed keyboard input
     */
    @Override
    public void keyPressed(KeyEvent e) {
      int keyCode = e.getKeyCode();

      if (keyCode == KeyEvent.VK_ENTER) {
        if (features != null && selectedCardIndex >= 0 && selectedRow >= 0 && selectedCol >= 0) {
          features.confirmMove(selectedCardIndex, selectedRow, selectedCol);
        }
      } else if (keyCode == KeyEvent.VK_P) {
        features.passMove();
      }
    }
  }
}
