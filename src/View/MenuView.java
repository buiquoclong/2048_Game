package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Controller.MenuCotroller;

public class MenuView extends JPanel {
	private PanelHolder panelHolder;

	public MenuView(PanelHolder panelHolder) {
		this.panelHolder = panelHolder;
		this.init();
		this.setBackground(new Color(0xbbada0));
	}

	public PanelHolder getPanelHolder() {
		return panelHolder;
	}

	private void init() {
		JLabel bannerlLabel = new JLabel();
		JButton playButton = new JButton();
		JButton exitButton = new JButton();
		JPanel buttonPanel = new JPanel();
		
		//set Icon cho JLabel và JButton
		bannerlLabel.setIcon(
				new ImageIcon(Toolkit.getDefaultToolkit().createImage(MenuView.class.getResource("2048Banner2.png"))));

		playButton.setIcon(
				new ImageIcon(Toolkit.getDefaultToolkit().createImage(MenuView.class.getResource("playButton.png"))));
		exitButton.setIcon(
				new ImageIcon(Toolkit.getDefaultToolkit().createImage(MenuView.class.getResource("exitButton.png"))));

		//Cài đặt chỉ hiển thị hỉnh ảnh thay vì có viền bao quanh và focus vào đó
		playButton.setBorder(BorderFactory.createEmptyBorder());
		playButton.setContentAreaFilled(false);
		playButton.setFocusPainted(false);
		exitButton.setBorder(BorderFactory.createEmptyBorder());
		exitButton.setContentAreaFilled(false);
		exitButton.setFocusPainted(false);

		//Controller gắn sự kiện cho button truyền vào chính cái JPanel này
		MenuCotroller cotroller = new MenuCotroller(this);
		
		//Cài đặt Layout cho phần panel và chỉnh margin giữa các phần
		JPanel bannerPanel = new JPanel();
		bannerPanel.setLayout(new GridLayout(1, 1, 10, 10));
		bannerPanel.add(bannerlLabel);

		//Đặt Layout để hiển thị theo chiều dọc cho Button Panel và thêm các nút
		BoxLayout boxLayout = new BoxLayout(buttonPanel, BoxLayout.Y_AXIS);
		playButton.setActionCommand("Play");
		exitButton.setActionCommand("Exit");
		playButton.addActionListener(cotroller);
		exitButton.addActionListener(cotroller);
		buttonPanel.setLayout(boxLayout);
		buttonPanel.add(playButton);
		buttonPanel.add(exitButton);
		
		//Chỉnh vị trí hiển thị các nút
		buttonPanel.setBorder(new EmptyBorder(0, 100, 75, 75));

		//Cài đặt Layout chính cho Panel và thêm các thành phần vào
		this.setLayout(new BorderLayout(0, 25));
		this.add(bannerPanel, BorderLayout.CENTER);
		this.add(buttonPanel, BorderLayout.SOUTH);

		//Tô màu Background cho các thành phần để đồng bộ về màu sắc
		this.setBackground(new Color(0xbbada0));
		buttonPanel.setBackground(new Color(0xbbada0));
		bannerPanel.setBackground(new Color(0xbbada0));

	}

}
