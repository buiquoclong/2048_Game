package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import View.MenuView;

public class MenuCotroller implements ActionListener{
	private MenuView menuView;

	public MenuCotroller(MenuView menuView) {
		super();
		this.menuView = menuView;
	}

	//Thêm các sự kiện cho Button
	@Override
	public void actionPerformed(ActionEvent e) {
		String eString= e.getActionCommand();
		if(eString.equals("Play")) {
			menuView.getPanelHolder().showPanel("gameView");
		}
		if(eString.equals("Exit")) {
			System.exit(0);
		}
	}
	
}
