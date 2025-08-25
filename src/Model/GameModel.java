package Model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class GameModel {

	private Tile[] Tiles;
	private boolean checkWin = false;
	private boolean checkLose = false;
	private int score = 0;
	private int winValue = 2048;

	public GameModel() {
		resetGame();
	}

	
	
	public Tile[] getTiles() {
		return Tiles;
	}



	public void setTiles(Tile[] tiles) {
		Tiles = tiles;
	}



	public boolean isCheckWin() {
		return checkWin;
	}



	public void setCheckWin(boolean checkWin) {
		this.checkWin = checkWin;
	}



	public boolean isCheckLose() {
		return checkLose;
	}



	public void setCheckLose(boolean checkLose) {
		this.checkLose = checkLose;
	}



	public int getScore() {
		return score;
	}



	public void setScore(int score) {
		this.score = score;
	}



	public int getWinValue() {
		return winValue;
	}



	public void setWinValue(int winValue) {
		this.winValue = winValue;
	}



	private Tile tileAt(int x, int y) {
		return Tiles[x + y * 4];
	}

	public Tile[] getGrid() {
		return Tiles;
	}

//thiet lap dat lai tro choi
	public void resetGame() {
		score = 0;
		checkWin = false;
		checkLose = false;
		Tiles = new Tile[4 * 4];
		for (int i = 0; i < Tiles.length; i++) {
			Tiles[i] = new Tile();
		}
		addTile();
		addTile();
	}

// di chuyen cac o sang trai va cac phuong thuc o duoi cung su dung left de di chuyen
	public void left() {
		boolean needAddTile = false;
		for (int i = 0; i < 4; i++) {
			Tile[] line = getLine(i);
			Tile[] combine = mergeTile(moveLine(line));
			setLine(i, combine);
			if (!needAddTile && !compare(line, combine)) {
				needAddTile = true;
			}
		}
		if (needAddTile) {
			addTile();
		}
	}

	public void right() {
		Tiles = rotate(180);
		left();
		Tiles = rotate(180);
	}

	public void up() {
		Tiles = rotate(270);
		left();
		Tiles = rotate(90);
	}

	public void down() {
		Tiles = rotate(90);
		left();
		Tiles = rotate(270);
	}

// them mot o moi vao khoang trong co san
	private void addTile() {
		List<Tile> emptyTiles = availableSpace();
		if (!emptyTiles.isEmpty()) {
			int index = (int) (Math.random() * emptyTiles.size()) % emptyTiles.size();
			Tile emptyTile = emptyTiles.get(index);
			emptyTile.value = Math.random() < 0.9 ? 2 : 4;
		}
	}

// tra ve cac khoang trong kha dung con lai
	private List<Tile> availableSpace() {
		List<Tile> list = new ArrayList<Tile>();
		for (Tile t : Tiles) {
			if (t.isEmpty()) {
				list.add(t);
			}
		}
		return list;
	}

//rotate: xoay phan tu co trong ds bo suu tap duoc chi dinh theo mot kc nhat dinh 
	private Tile[] rotate(int angle) {
		Tile[] newTiles = new Tile[4 * 4];
		int xoff = 3;
		int yoff = 3;
		if (angle == 90) {
			yoff = 0;
		} else if (angle == 270) {
			xoff = 0;
		}
		double rad = Math.toRadians(angle);
		int cos = (int) Math.cos(rad);
		int sin = (int) Math.sin(rad);
		for (int x = 0; x < 4; x++) {
			for (int y = 0; y < 4; y++) {
				int newX = (x * cos) - (y * sin) + xoff;
				int newY = (x * sin) + (y * cos) + yoff;
				newTiles[(newX) + (newY) * 4] = tileAt(x, y);
			}
		}
		return newTiles;
	}

// kiem tra xem co day hay chua
	private boolean isFull() {
		if (availableSpace().size() == 0) {
			return true;
		}
		return false;
	}

//kiem tra xem co the di chuyen duoc hay khong
	public boolean canMove() {
		if (!isFull()) {
			return true;
		}
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				Tile t = tileAt(i, j);
				if ((i < 3 && t.value == tileAt(i + 1, j).value) || ((j < 3) && t.value == tileAt(i, j + 1).value)) {
					return true;
				}
			}
		}
		return false;
	}

// so sanh hai duong trong luoi xem chung co bang nhau khong
	private boolean compare(Tile[] line1, Tile[] line2) {
		if (line1 == line2) {
			return true;
		} else if (line1.length != line2.length) {
			return false;
		}
		for (int i = 0; i < line1.length; i++) {
			if (line1[i].value != line2[i].value) {
				return false;
			}
		}
		return true;
	}

// di chuyen mot dong sang dong khac
	private Tile[] moveLine(Tile[] oldLine) {
		LinkedList<Tile> l = new LinkedList<Tile>();
		for (int i = 0; i < 4; i++) {
			if (!oldLine[i].isEmpty())
				l.addLast(oldLine[i]);
		}
		if (l.size() == 0) {
			return oldLine;
		} else {
			Tile[] newLine = new Tile[4];
			ensureSize(l, 4);
			for (int i = 0; i < 4; i++) {
				newLine[i] = l.removeFirst();
			}
			return newLine;
		}
	}

// hop nhat hai dong voi nhau
	private Tile[] mergeTile(Tile[] oldLine) {
		LinkedList<Tile> list = new LinkedList<Tile>();
		for (int i = 0; i < 4 && !oldLine[i].isEmpty(); i++) {
			int num = oldLine[i].value;
			if (i < 3 && oldLine[i].value == oldLine[i + 1].value) {
				num *= 2;
				score += num;
				if (num == winValue) {
					checkWin = true;
				}
				i++;
			}
			list.add(new Tile(num));
		}
		if (list.size() == 0) {
			return oldLine;
		} else {
			ensureSize(list, 4);
			return list.toArray(new Tile[4]);
		}
	}

// them cac o moi cho den khi luoi o vuong bang voi kich thuoc s	
	private static void ensureSize(List<Tile> l, int s) {
		while (l.size() != s) {
			l.add(new Tile());
		}
	}

// vi tri dong cua mang	
	private Tile[] getLine(int index) {
		Tile[] result = new Tile[4];
		for (int i = 0; i < 4; i++) {
			result[i] = tileAt(i, index);
		}
		return result;
	}

// sao chep mang ket qua vao mang chi dinh	
	private void setLine(int index, Tile[] re) {
		System.arraycopy(re, 0, Tiles, index * 4, 4);
	}

}
