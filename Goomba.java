package tp1.logic.gameobjects;


import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Goomba extends MovingObject {
	
	
	public Goomba(GameWorld game, Position pos) {
		super(game, pos);
	}
	
	
	public Goomba() {
		super();
	}
	
	public int defDir() { 
		return -1;
	}

	@Override
	public String getIcon() { 
		if(isDead()) {
			return "";
		}
		return Messages.GOOMBA;
	}
	
	public String getShortcut() {
		return "G";
	}
	
	public String getName() {
		return "GOOMBA";
	}
	
	@Override
	public boolean interactWith(GameItem other) {
		if(!other.isAlive()) return false;
		boolean canInteract = other.isInPosition(this.pos);
	     if (canInteract) {
	          other.receiveInteraction(this);
	     }
	     return canInteract;
	}
	
	public boolean receiveInteraction(Mario other) {
		if(other == null || this.isDead()) return false;		
		
		/*if(other.getBig() && other.getStopped() && !other.getFalling()) {
			other.changeBig(false);
		}
		
        if(other.getBig() && other.getSemiStopped() && !other.getFalling()) {
        	other.changeBig(false);
        }
        
        if (other.getBig() && !other.getFalling()) {
            other.changeBig(false);
        }*/
        
        return true;
	}


	public boolean getBig() {
		return false;
	}

	@Override
	public void changeBig(boolean value) { //no hace nada pq no va a ser llamado
		
	}
	
	public int getDir() {
		return this.actiondir;
	}

	@Override
	protected Boolean matchSize(String name) { //no hace nada
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean matchAbierto(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected void vaciar(boolean b) {
		// TODO Auto-generated method stub
		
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
	        
	        if(type.equals("g") || type.equals("goomba")) {
	        	Goomba result = new Goomba(game, aux);
	        	if (objWords.length == 2) {
		            // Solo coordenadas + nombre objeto
	        		
		            result.actiondir = result.defDir();
		            result.onDirectionChanged(result.actiondir);  // <-- actualiza icono / estado dirección
		            
		            return result;
		        }
	        	else if (objWords.length == 3) {
		            // Coordenadas + nombre + (dirección o tamaño)

	                Integer dir = result.matchDirection(objWords[2]);
	                if (dir != null) {
	                    result.actiondir = dir;
	                    result.onDirectionChanged(result.actiondir);  // <-- icono según dir
	                    return result;
	                }
	                // Si no coincide dirección -> entrada inválida
	                return null;            
		            
		        }
	        }
	    }
	    return null;
	}
	
	
	
	
}
