package tp1.logic.gameobjects;
import tp1.logic.Action;
import tp1.logic.Game;
//SOLO PUEDE HABER UNA EXITDOOR EN TODO EL JUEGO
import tp1.logic.Position;
import tp1.view.Messages;
public class ExitDoor extends GameObject {
	// If you can, make it private.
	
	public ExitDoor(Game game, Position pos) {
		super(game, pos);
	}
	
	public ExitDoor() {
		super();
	}
	
	public String getShortcut() {
		return "ED";
	}
	
	public String getName() {
		return "EXITDOOR";
	}
	
	@Override
	public String getIcon() { //antes static
		return Messages.EXIT_DOOR;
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

	
	
	@Override
	public boolean receiveInteraction(Mario obj) {
		game.marioExited(); 
		return true;
	}
	
	
	@Override
	public void update() { 
		// TODO Auto-generated method stub
		
	}
	@Override
	public int getDir() { //NO VA A HACER NADA 
		// TODO Auto-generated method stub
		return 0;
	}
	
	public boolean getBig() {
		return false;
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