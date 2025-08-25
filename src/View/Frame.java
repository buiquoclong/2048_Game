package View;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.IOException;
import java.net.URL;

import javax.swing.JFrame;
import javax.swing.UIManager;

import Controller.Controller;
import Controller.GameController;
import Model.GameModel;
import Model.Tile;

public class Frame extends JFrame {
	GameModel model;
	Tile tile;

	public Frame() {
		this.model = new GameModel();
		this.tile = new Tile();
		this.init();
	}
//Tạo Frame cơ bản
	private void init() {
		
		//Đặt kích thước và đặt tên cùng một số cái cơ bản khác 
		this.setMaximumSize(new Dimension(350, 420));
		this.setMinimumSize(new Dimension(350, 420));
		this.setTitle("2048 Game");
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		
		//Lấy URL cho hình ảnh 
		URL url = this.getClass().getResource("2048BannerFrame.png");
		//Tạo ra hình ảnh
		Image image= Toolkit.getDefaultToolkit().createImage(url);
		//Đặt icon cho Frame
		this.setIconImage(image);
		
		//Khai báo một số thành phần trong Frame
		PanelHolder panelHolder = new PanelHolder();
		MenuView menuView = new MenuView(panelHolder);
		Controller Controller = new Controller(panelHolder);

		this.setLayout(new BorderLayout());
		this.add(panelHolder, BorderLayout.CENTER);

		this.setVisible(true);
	}

	//phần main và đặt để App dùng giao diện theo Hệ Điều hành của người dùng hiện tại đang dùng
	public static void main(String[] args) throws IOException {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			new Frame();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
