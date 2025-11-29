package tp1.logic;

import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameItem;

//para Controller

public interface GameModel {
	public boolean isFinished();
	public int numLives();
	public void reduceTime(boolean reseteado);
	public void reset(Integer level);
	public void exit();
	public boolean move(Action a);
	public void update(boolean movido);
	public boolean justReset();
	public void setReset(boolean reset);
	public void addObject(GameObject add);
	public boolean dentroDeTablero(Position pos);
}
