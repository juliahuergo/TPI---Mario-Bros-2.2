package tp1.logic.gameobjects;

import tp1.control.commands.Command;
import tp1.control.commands.CommandGenerator;
import tp1.logic.Action;
import tp1.logic.Game;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.ConsoleView;
import tp1.view.Messages;

public class Box extends GameObject {
	
	private boolean vacia = false;
	private ConsoleView view;
	private GameWorld gameWorld;
	
	public Box(Game game, Position position) {
		super(game,position);
	}
	
	public Box() {
		super();
	}
	
	public void vaciar(boolean value) {
		this.vacia = value;
	}
	
	public String getShortcut() {
		return "B";
	}
	
	public String getName() {
		return "BOX";
	}
	
	public String getShortcutA() {
		return "F";
	}
	
	public String getNameA() {
		return "FULL";
	}
	
	public String getShortcutC() {
		return "E";
	}
	
	public String getNameC() {
		return "EMPTY";
	}
	
	public Boolean matchAbierto(String name) {
		if(getShortcutA().equalsIgnoreCase(name) ||
				getNameA().equalsIgnoreCase(name))
			return true;
		else if(getShortcutC().equalsIgnoreCase(name) ||
				getNameC().equalsIgnoreCase(name))
			return false;
		return null;
	}
	
	@Override
	public boolean isSolid() {
		return true;
	}
	
	@Override
	public String getIcon() { //antes static
		if(!this.vacia)
		 	return Messages.BOX;
		else
			return Messages.EMPTY_BOX;
	}

	@Override
	public boolean interactWith(GameItem other) { //Solo interactua con mario, con el resto hace como el land 
			if(!other.isAlive()) return false;
			boolean canInteract = other.isInPosition(this.pos);
		     if (canInteract) {
		          other.receiveInteraction(this);
		     }
		     return canInteract;
	}
	
	public boolean receiveInteraction(Mario obj) {
		//Meter seta
		/*String coord =  "(" + obj.getRow() - 1 + ", " + obj.getCol() + ")";
		String[] args = {"aO", "Mushroom", coord};
		CommandGenerator.parse(args).execute(game, view);*/
		
		if(this.vacia) return false;
		
		Position mushroomPos = new Position(this.pos.getRow() - 2, this.pos.getCol());
		game.addMushroom(mushroomPos);
		
		obj.setPos(new Position(this.pos.getRow() + 1, this.pos.getCol()));
		
		//Añadir puntos
		game.addPoints(50);
		
		//La caja se vacía
		this.vacia = true;
		return true;
	}

	@Override
	public boolean getBig() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getDir() {
		// TODO Auto-generated method stub
		return 0;
	}

}
