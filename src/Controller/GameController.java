package Controller;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.*;
import Model.GameModel;
import View.GameView;

public class GameController implements KeyListener {
	private GameView view;
	private GameModel model;

	public GameController(GameView view, GameModel model) {
		super();
		this.view = view;
		this.model = model;
		
		//Thêm sự kiện yêu cầu Focus vào khi được chuyển sang từ MenuView.
		view.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent event) {
				Component srComponent= (Component) event.getSource();
				srComponent.requestFocus();
			}
		});
	}

	@Override
	public void keyTyped(KeyEvent e) {

	}

	//Sự kiện điều khiển các hướng
	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
			model.resetGame();
		}
		if (!model.canMove()) {
			model.setCheckLose(true);
		}

		if (!model.isCheckWin() && !model.isCheckLose()) {
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT:
				model.left();
				break;
			case KeyEvent.VK_RIGHT:
				model.right();
				break;
			case KeyEvent.VK_DOWN:
				model.down();
				break;
			case KeyEvent.VK_UP:
				model.up();
				break;
			}
		}

		if (!model.isCheckWin() && !model.canMove()) {
			model.setCheckLose(true);
		}

		view.repaint();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub

	}

}
