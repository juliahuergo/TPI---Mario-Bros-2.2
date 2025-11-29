package tp1.logic.gameobjects;

import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Mushroom extends MovingObject {
	
	private int dirCol = 1;
	
	public Mushroom(GameWorld game, Position position) {
		super(game, position);
		this.semistopped = false;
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
	        
	        if(type.equals("mu") || type.equals("mushroom")) {
	        	Mushroom result = new Mushroom(game, aux);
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
	
	public Mushroom() {
		super();
	}
	
	public String getShortcut() {
		return "MU";
	}
	 
	public String getName() {
		return "MUSHROOM";
	}
	
	@Override
	public String getIcon() { //antes static
		return Messages.MUSHROOM;
	}

	@Override
	public boolean interactWith(GameItem other) {
		//SÓLO CON MARIO
		if(!other.isAlive()) return false;
		Position aux = this.pos.add(1,0);
		boolean canInteract = other.isInPosition(this.pos) || other.isInPosition(aux);
	     if (canInteract) {
	          other.receiveInteraction(this);
	     }
	     return canInteract;
	}
	
	public boolean receiveInteraction(Mario other) {
        return true;
	}


	@Override
	public boolean getBig() {
		// no hace nada
		return false;
	}


	@Override
	public void changeBig(boolean value) {
		//no hace nada
	}

	@Override
	public int defDir() { //inicialmente a la derecha
		return 1;
	}
	
	public int getDir() {
		return this.actiondir;
	}

	@Override
	protected Boolean matchSize(String name) {
		//no hace nada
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

	
	

}
