package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class GameObject implements GameItem { 

	protected Position pos;
	protected boolean dead;
	protected GameWorld game; 

	
	public GameObject(GameWorld game, Position pos) {
		this.dead = false;
		this.pos = pos;
		this.game = game;
	}
	
	public GameObject(){};
	
	public void addFirst() {};
	
	public void addAction(Action act) {};
	
	public boolean move(Action act) { return false;}
	
	public Position add(int toRow, int toCol) {
		return new Position(this.pos.getRow() + toRow, this.pos.getCol() + toCol);
	}
	
	public abstract boolean getBig();
	
	public boolean isInPosition(Position p) {
		if(this.isAlive() && this.getBig()) {
			return p != null && 
					this.pos!= null && 
					((p.getRow() == this.pos.getRow() && p.getCol() == this.pos.getCol()) || 
							(p.getRow() == this.pos.getRow() - 1 && p.getCol() == this.pos.getCol()));
		}
		return p != null && this.pos!= null && p.getRow() == this.pos.getRow() && p.getCol() == this.pos.getCol();
	}
 	
	public boolean isAlive() {
		return !dead;
	}
	
    public void init(GameWorld game) {
        this.game = game;
    }
	
	public void die() {
		dead = true;
	}
	
	public void setDead() {dead = true;}
	
	public boolean isDead() {
		return this.dead;
	}
	
	public void updateFirst() {}
	
	public abstract String getIcon();
	
	
	public abstract void update();
	
	public abstract int getDir();
	
	
	public int getRow() {
		return pos.getRow();
	}
	public int getCol() {
		return pos.getCol();
	}
	
	public Position getPos() {
		return pos;
	}
	
	public abstract String getShortcut();
	public abstract String getName();
	
	protected boolean matchObjectName(String name) {
	    if (name == null) return false;

	    String n = name.trim().toLowerCase();
	    String shortcut = getShortcut().toLowerCase();
	    String fullName = getName().toLowerCase();

	    if (n.equals(shortcut)) return true;

	    return fullName.startsWith(n);
	}
	
	
	public GameObject parse(String[] objWords) {   // para Land, ExitDoor y Box
	    if (objWords.length >= 2 && matchObjectName(objWords[1])) {

	        String coords = objWords[0];
	        coords = coords.substring(1, coords.length() - 1); // "1,2"
	        String[] nums = coords.split(",");
	        int x = Integer.parseInt(nums[0]);
	        int y = Integer.parseInt(nums[1]);

	        Position pos = new Position(x, y);

	        GameObject result = createGameObjectFromName(objWords[1]);
	        if (result == null) return null;

	        result.pos = pos;

            if (objWords.length >= 4) {
                Boolean abierto = result.matchAbierto(objWords[3]);
                if (abierto != null) 
                    result.vaciar(!abierto);
                else return null;
                
            } else 
                result.vaciar(false);
	        return result;
	    }
	    return null;
	}

	private static GameObject createGameObjectFromName(String name) {
	    if (name == null) return null;

	    String n = name.trim().toLowerCase();

	    if ("land".startsWith(n)) {
	        return new Land();
	    } else if ("exitdoor".startsWith(n)|| "ed".equals(n)) {
	        return new ExitDoor();
	    } else if ("box".startsWith(n)) {
	        return new Box();
	    }

	    return null;
	}



	protected abstract void vaciar(boolean b);
	
}
