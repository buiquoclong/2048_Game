 package View;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyListener;

import javax.swing.JPanel;

import Controller.GameController;
import Model.GameModel;
import Model.Tile;

public class GameView extends JPanel {
	private static final Color BG_COLOR = new Color(0xbbada0);
	private static final String FONT_NAME = "Arial";
	private static final int TILE_SIZE = 64;
	private static final int TILES_MARGIN = 16;
	private static GameModel model;
	private static Tile tile;
	private PanelHolder panelHolder;
	public GameView(PanelHolder panelHolder) {
		this.panelHolder=panelHolder;
		this.model = new GameModel();
		this.tile = new Tile();
		this.init();
	}

	private void init() {
		this.setFocusable(true);
		KeyListener listener = new GameController(this, model);
		this.addKeyListener(listener);

	}
//Vẽ Background và vẽ các ô Tile
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		g.setColor(BG_COLOR);
		g.fillRect(0, 0, this.getSize().width, this.getSize().height);
		for (int y = 0; y < 4; y++) {
			for (int x = 0; x < 4; x++) {
				drawTile(g, model.getTiles()[x + y * 4], x, y);
			}
		}
	}

	private void drawTile(Graphics g2, Tile tile, int x, int y) {
		Graphics2D g = ((Graphics2D) g2);
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_NORMALIZE);
		int value = tile.value;
		int xOffset = offsetCoors(x);
		int yOffset = offsetCoors(y);
		g.setColor(tile.getBackground());
		g.fillRoundRect(xOffset, yOffset, TILE_SIZE, TILE_SIZE, 14, 14);
		g.setColor(tile.getForeground());
		final int size = value < 100 ? 36 : value < 1000 ? 32 : 24;
		final Font font = new Font(FONT_NAME, Font.BOLD, size);
		g.setFont(font);
		
		//đặt s là giá trị của Value hay số trong Tile
		String s = String.valueOf(value);
		final FontMetrics fm = getFontMetrics(font);

		final int w = fm.stringWidth(s);
		final int h = -(int) fm.getLineMetrics(s, g).getBaselineOffsets()[2];
		
		//Tuỳ chỉnh kích thức của phần số trong Tile sao cho cân đối
		if (value != 0)
			g.drawString(s, xOffset + (TILE_SIZE - w) / 2, yOffset + TILE_SIZE - (TILE_SIZE - h) / 2 - 2);
		
		//Tuỳ chỉnh giao diện khi chiến thắng hoặc thua
		if (model.isCheckWin() || model.isCheckLose()) {
			g.setColor(new Color(255, 255, 255, 30));
			g.fillRect(0, 0, getWidth(), getHeight());
			g.setColor(new Color(78, 139, 202));
			g.setFont(new Font(FONT_NAME, Font.BOLD, 48));
			if (model.isCheckWin()) {
				g.drawString("You Win!", 68, 150);
			}
			if (model.isCheckLose()) {
				g.drawString("Game Over!", 50, 130);
				g.setFont(new Font(FONT_NAME, Font.ITALIC,36));
				g.drawString("You Lose!", 100, 200);
			}
			if (model.isCheckWin() || model.isCheckLose()) {
				g.setFont(new Font(FONT_NAME, Font.PLAIN, 16));
				g.setColor(new Color(128, 128, 128, 128));
				g.drawString("Nhấn ESC để chơi lại", 100, getHeight() - 70);
			}
		}
		
		//Tuỳ chỉnh phần hiển thị ,kích cỡ của Score 
		g.setFont(new Font(FONT_NAME, Font.PLAIN, 18));
		g.drawString("Score: " + model.getScore(), 200, 365);
	}

	//Truyền vào giá trị trả về một kết quả dựa trên số x,y -> dùng để vẽ các ô vuông(Tile) dựa trên vị trí của x, y(x dòng, y cột)
	private static int offsetCoors(int arg) {
		return arg * (TILES_MARGIN + TILE_SIZE) + TILES_MARGIN;
	}

}
