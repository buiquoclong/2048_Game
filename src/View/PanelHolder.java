package View;

import java.awt.CardLayout;
import java.awt.GridLayout;

import javax.swing.JPanel;

import Controller.Pageable;
import Model.GameModel;
import Model.Tile;

//Panel dùng để chứa 2 panel GameView và MenuView và đặt phương thức để hiển thị 2 panel đó
public class PanelHolder extends JPanel implements Pageable {
	private CardLayout cardLayout = new CardLayout();
	private JPanel holderPanel = new JPanel(cardLayout);

	public PanelHolder() {
		GameView gameView = new GameView(this);
		MenuView menuView = new MenuView(this);
		setLayout(new GridLayout(0, 1));

		holderPanel.add(menuView, "menuView");
		holderPanel.add(gameView, "gameView");
		
		//Phương thức show dùng để hiện thị panel trong holder panel có tên là MenuView
		cardLayout.show(holderPanel, "menuView");
		add(holderPanel);
	}

	//Phương thức hiển thị panel --> hiển thị thành phần của holderPanel có tên theo chuỗi được truyền vào
	public void showPanel(String panelIdentifierString) {
		cardLayout.show(holderPanel, panelIdentifierString);
	}

	//Viết lại phương thức được kế thừa từ Pageable --> tác dụng như 2 cái trên :v 
	@Override
	public void showView(String name) {
		cardLayout.show(holderPanel, name);
	}

}
