package tp1.logic.gameobjects;

import tp1.logic.Game;
import tp1.view.Messages;
import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class MovingObject extends GameObject {
	
	protected int actiondir;
	
	
	protected boolean falling = false;
	protected boolean stopped = false;
	protected boolean semistopped = false; //hit a wall and changed directions
	
	public MovingObject(GameWorld game, Position pos) {
		super(game, pos);
	    this.actiondir = defDir();        
	    onDirectionChanged(this.actiondir);
	} 
	
	public abstract void changeBig(boolean value);
	
    public MovingObject() {	};

	protected void onDirectionChanged(int newDir) {}
	
	public abstract int getDir();
	
	public String getDirShortCutL() {
		return "L";
	}
	
	public String getDirNameL() {
		return "LEFT";
	}
	
	
	public String getDirShortCutR() {
		return "R";
	}
	
	public String getDirNameR() {
		return "RIGHT";
	}
	
	
	public abstract int defDir();
	
	protected Integer matchDirection(String name) {
		if( getDirShortCutL().equalsIgnoreCase(name) || 
			   getDirNameL().equalsIgnoreCase(name)) 
			return -1;
		else if(getDirShortCutR().equalsIgnoreCase(name) || 
				   getDirNameR().equalsIgnoreCase(name))
			return 1;
		return null;
	}
	
	protected abstract Boolean matchSize(String name);

	public abstract MovingObject parse(String[] objWords);



	/**
	 * Crea un objeto del tipo correcto según el nombre en el fichero.
	 * Adáptalo a los nombres reales que estés usando (mayúsculas/minúsculas).
	 */
	/*private static MovingObject createObjectFromName(String name) {
	    if (name == null) return null;

	    String n = name.trim().toLowerCase();

	    if ("mario".startsWith(n)) {
	        return new Mario();
	    }
	    else if ("goomba".startsWith(n)) {
	        return new Goomba();
	    }
	    else if ("mushroom".startsWith(n)) {
	        return new Mushroom();
	    }

	    return null;
	}*/
	
	public void update() {
	    if (!stopped) {
	        this.falling = false;
	        Position below = this.add(1, 0);

	        if (this.pos.getRow() == game.DIM_Y - 1) {
	            this.die();
	            return;
	        }

	        if (!Land.getIcon2().equals(game.positionToString(below.getCol(), below.getRow()))
	        		&& !Messages.BOX.equals(game.positionToString(below.getCol(), below.getRow()))
	        		&& !Messages.EMPTY_BOX.equals(game.positionToString(below.getCol(), below.getRow()))) {
	            this.falling = true;
	            this.pos = below;
	            game.doInteraction(this);
	            return;
	        }


	        if (this.semistopped) {
	            this.actiondir *= -1;               // cambio de sentido
	            onDirectionChanged(this.actiondir);  // para iconos (Mario, Goomba, etc.)
	            this.semistopped = false;           // ya hemos aplicado el giro
	        }

	        Position movido = this.add(0, this.actiondir);

	        boolean canMove =
	                game.dentroDeTablero(movido) &&
	                movido.getCol() >= 0 && movido.getCol() < game.DIM_X &&
	                !Land.getIcon2().equals(game.positionToString(movido.getCol(), movido.getRow()));

	        if (!canMove) {
	            this.semistopped = true;
	        } else {
	            this.pos = movido;
	        }
	    game.doInteraction(this);
	    }
	}
}
