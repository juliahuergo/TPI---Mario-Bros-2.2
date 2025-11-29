package tp1.logic.gameobjects;

import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;
import tp1.logic.Action;
import tp1.logic.ActionList;

public class Mario extends MovingObject  {
	
	private boolean big = true;
	private int dirCol = 1;
	private ActionList actions;
	private boolean movedByActions = false;
	private Position lastDamagePos = null;


	public Mario(GameWorld game, Position pos) {
		super(game, pos);
		this.actions  = new ActionList();
	}
	
	@Override
	public MovingObject parse(String[] objWords) {
		String type = objWords[1].toLowerCase();
	    if (objWords.length >= 2 && matchObjectName(objWords[1])) {

	        // 1) Parsear coordenadas "(col,fila)"
	        String coords = objWords[0];              // "(1,2)"
	        coords = coords.substring(1, coords.length() - 1); // "1,2" (quitamos paréntesis)
	        String[] nums = coords.split(",");
	        int x = Integer.parseInt(nums[0]);        // columna
	        int y = Integer.parseInt(nums[1]);        // fila

	        Position aux = new Position(x, y);

	        // 2) Crear el objeto adecuado según el nombre
	        if(aux == null) return null;
	        
	        if(type.equals("m") || type.equals("mario")) {
	        	Mario result = new Mario(game, aux);
	        	if (objWords.length == 2) {
		            // Solo coordenadas + nombre objeto
	        		
		            result.actiondir = result.defDir();
		            result.onDirectionChanged(result.actiondir);  // <-- actualiza icono / estado dirección
		            
		            return result;
		        }
	        	else if (objWords.length == 3) {
	        		// ¿Es una dirección?
	                Integer dir = result.matchDirection(objWords[2]);
	                if (dir != null) { // no se indica el tamaño
	                    result.actiondir = dir;
	                    result.onDirectionChanged(result.actiondir);  // <-- icono según dir
	                    result.changeBig(true); // por defecto BIG
	                    return result;
	                }

	                // ¿Es un tamaño (BIG/SMALL)?
	                Boolean size = result.matchSize(objWords[2]);
	                if (size != null) { // no se indica la dirección
	                    result.changeBig(size);
	                    result.actiondir = result.defDir();  // por defecto RIGHT
	                    result.onDirectionChanged(result.actiondir);   // <-- icono por defecto
	                    return result;
	                }
		        }
	        	else {
		            // objWords.length >= 4
	                Integer dir = result.matchDirection(objWords[2]);
	                if (dir != null) {
	                    result.actiondir = dir;
	                    result.onDirectionChanged(result.actiondir);   // <-- icono según dir

	                    Boolean size = result.matchSize(objWords[3]);
	                    if (size != null) {
	                        result.changeBig(size);
	                        return result;
	                    }
	                }
	                // Si la combinación no cuadra -> null
	                return null;
		        }
	        }
	    }
	    return null;
	} 
	
	@Override
	public void die() {
		game.marioDies();
	}
	
	@Override
	public void update() {}
	
	/*@Override
	public void addFirst() {
		this.game.setMario(this);
	}*/

	
	public void updateFirst() {
	    if (!stopped) {
	        this.falling = false;
	        Position below = this.add(1, 0);

	        if (this.pos.getRow() == game.DIM_Y - 1) {
	            this.die();
	            return;
	        }

	        if (!Land.getIcon2().equals(game.positionToString(below.getCol(), below.getRow()))) {
	            this.falling = true;
	            this.pos = below;
	            game.doInteraction(this);
	            return;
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
	        
	        if (this.semistopped) {
	            this.actiondir *= -1;               // cambio de sentido
	            onDirectionChanged(this.actiondir);  // para iconos (Mario, Goomba, etc.)
	            this.semistopped = false;           // ya hemos aplicado el giro
	        }
	        game.doInteraction(this);
	    }

	}
	
	public Mario() {
		super();
		this.actions = new ActionList();
	}
	
	public boolean wasDamagedAt(Position p) {
	    return lastDamagePos != null && lastDamagePos.equals(p);
	}

	public void markDamageAt(Position p) {
	    this.lastDamagePos = p;
	}
	
	public boolean receiveInteraction(Mushroom obj) {
		if(!this.getBig()) {
			this.changeBig(true);
		}
		obj.die();
		return true;
	}
	
	public int defDir() { 
		return 1;
	}
	
	protected String defSize() {
		return "BIG";
	}
	
	public boolean getBig() {
		return this.big;
	}
	
	public int getDir() {
		return this.actiondir;
	}
	
	public void changeBig(boolean value) {
		this.big = value;
	}
	
	public String getShortcut() {
		return "M".toLowerCase();
	}
	
	public String getName() {
		return "MARIO";
	}
	
	public String getSizeShortCutB() {
		return "B";
	}
	
	public String getSizeNameB(){
		return "BIG";
	}
	
	public String getSizeShortCutS() {
		return "S";
	}
	
	public String getSizeNameS(){
		return "SMALL";
	}
	
	public void setPos(Position pos) {
		this.pos = pos; 
	}
	
	protected Boolean matchSize(String name) {
		if(getSizeShortCutB().equalsIgnoreCase(name) || 
			   getSizeNameB().equalsIgnoreCase(name))
			return true;
		else if( getSizeShortCutS().equalsIgnoreCase(name) || 
			   getSizeNameS().equalsIgnoreCase(name))
			return false;
		return null;
	}
	
	public boolean getStopped() {
		return this.stopped;
	}
	
	public boolean getSemiStopped() {
		return this.semistopped;
	}
	
	
	public boolean getFalling() {
		return this.falling;
	}
	
	
	@Override
	public String getIcon() {
		if(this.dirCol == 1) return Messages.MARIO_RIGHT;
		else if (this.dirCol == -1) return Messages.MARIO_LEFT;
		else return Messages.MARIO_STOP;
	}
	
	// Comprueba si Mario puede poner los PIES en newFeet.
	// Si big==true, tambi n verifica la celda de arriba (cabeza).
	private boolean canOccupy(Position newFeet) {
	    // pies dentro y no hay Land
	    if (!game.dentroDeTablero(newFeet)) return false;
	    if (Land.getIcon2().equals(game.positionToString(newFeet.getCol(), newFeet.getRow())))
	        return false;

	    if (this.big) {
	        Position head = new Position(newFeet.getRow() - 1, newFeet.getCol());
	        if (!game.dentroDeTablero(head)) return false;
	        if (Land.getIcon2().equals(game.positionToString(head.getCol(), head.getRow())))
	            return false;
	    }
	    return true;
	}
	
	@Override
	public void addAction(Action act) {
		actions.add(act);
	}
	
    protected void onDirectionChanged(int newDir) {
        this.dirCol = newDir; 
    }
	
	@Override
	public boolean move(Action a) {
		
		final int startRow = this.pos.getRow();
		final int startCol = this.pos.getCol();
		
		int oldDirCol = this.dirCol;
		
	    switch (a) {
	        case LEFT: {
	        	this.stopped = false;
	        	this.falling = false;
        		this.dirCol = -1; // icono mirando a la izda (si aplicas)
	            Position next = this.pos.add(0, a.getX()); // X = -1
	            if (canOccupy(next)) {
	                this.pos = next;
	            }
	            else
	            	dirCol = 1;
		            
	        	
	        	game.doInteraction(this);
	            break;
	        }

	        case RIGHT: {
	        	this.stopped = false;
	        	this.falling = false;
        		this.dirCol = 1;
	            Position next = this.pos.add(0, a.getX()); // X = +1
	            if (canOccupy(next)) {
	                this.pos = next;
	            }
	            else {
	            	dirCol = -1;
	            	//this.stopped = false; 
	            }
	            game.doInteraction(this);
	            break;
	        }

	        case UP: {
	        	this.stopped = false;
	        	this.falling = false;
        		Position up = this.pos.add(a.getY(), 0); // Y = -1
	            if (canOccupy(up)) {
	                this.pos = up;
	            }
	            game.doInteraction(this);
	            break;
	        }

	        case DOWN: {
	        	this.stopped = false;
                this.falling = true;
        		Position down = this.pos.add(a.getY(), 0); // Y = +1
	            if (canOccupy(down)) {
	                while (true) {
	                    Position fall = this.pos.add(1, 0);
	                    if(!canOccupy(fall)) {
	                    	break;
	                    }
	                    this.pos = fall;
	                    game.doInteraction(this);
	                    if(this.pos.getRow()==game.DIM_Y-1) {
	                    	game.marioDies();
	                    	break;
                    	}
	                    
	                }
		        } 
	            else {
	                this.dirCol = 0;
	                this.stopped = true; 
	                this.falling = false; 	                
	                
	                break;
	            }
	            game.doInteraction(this);
	            break;
	        }

	        case STOP: {
	            this.dirCol = 0;
	            this.stopped = true;
	            this.falling = false;   
	            game.doInteraction(this);
	            break;
	        }

	        default:
	            break;
	            
		   }

		if(oldDirCol == -1 && this.dirCol != -1)
			this.actiondir = 1;
		
		this.movedByActions = (this.pos.getRow() != startRow) || (this.pos.getCol() != startCol) || this.stopped;

	    return this.movedByActions;
	    
	}

	@Override
	public boolean interactWith(GameItem other) {
		if(!other.isAlive() || !this.isAlive()) return false;
		boolean canInteract = other.isInPosition(this.pos);
	     if (canInteract) {
	    	 other.receiveInteraction(this);
	     }
	     return canInteract;
	}

	

	@Override
	public boolean receiveInteraction(ExitDoor obj) {
		if(!obj.isAlive()) return false;
		this.game.marioExited();
		return true;
	}

	@Override
	public boolean receiveInteraction(Goomba obj) {		
		if(obj.isDead()) return false;		

		if(this.falling) {
			obj.receiveInteraction(this);
        	obj.die();
        	game.addPoints(100);
		}
		else {
			if(this.big || this.stopped) {
				changeBig(false);
				obj.receiveInteraction(this);
				game.addPoints(100);

			}
			else {
				this.dead = true;
				obj.receiveInteraction(this);
				game.minusLives();
				game.reset(null);
				game.setReset(true); 
				game.addPoints(100);
			}
		}
		obj.die();
		
		return true;
	}


	@Override
	public Boolean matchAbierto(String name) {
		return null;
	}

	@Override
	protected void vaciar(boolean b) {		
	}	 
	
}