package tp1.control.commands;

import java.util.Arrays;
import java.util.Iterator;

import tp1.logic.ActionList;
import tp1.logic.GameModel;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameObjectFactory;
import tp1.view.ConsoleView;
import tp1.view.GameView;
import tp1.view.Messages;

public class AddObjectCommand extends AbstractCommand {
	private static final String NAME = Messages.COMMAND_ADD_NAME;
    private static final String SHORTCUT = Messages.COMMAND_ADD_SHORTCUT;
    private static final String DETAILS = Messages.COMMAND_ADD_DETAILS; 
    private static final String HELP = Messages.COMMAND_ADD_HELP + Messages.LINE_SEPARATOR + Messages.TAB + Messages.TAB + Messages.COMMAND_AD_HELP_FORMAT + Messages.COMMAND_AD_HELP_EX;
    
    private ConsoleView view;
    
    public AddObjectCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
	}
    
    private GameWorld game; 
    private GameObject add = null;
    private String errorWords;
	

	@Override
	public Command parse(String[] commandWords) {
		
	    if (!commandWords[0].equalsIgnoreCase(Messages.COMMAND_ADD_NAME) &&
	            !commandWords[0].equalsIgnoreCase(Messages.COMMAND_ADD_SHORTCUT)) {
	            return null;
	        }
	    
	    String[] objectWords = Arrays.copyOfRange(commandWords, 1, commandWords.length);
	    GameObject addObject = GameObjectFactory.parse(objectWords);
	    AddObjectCommand result = new AddObjectCommand();
	    

	    if (addObject != null) {
	        result.add = addObject;
	    }
		else {
			result.errorWords = String.join(" ", Arrays.copyOfRange(commandWords, 1, 3)); //vale para cuando lo q se pide añadir no trae mas argumentos que posicion y nombre
		}
		
		return result;
	}
    
	@Override
	public void execute(GameModel game, GameView view) {
	        
		if(this.add == null) {
			view.showError(Messages.INVALID_GAME_OBJECT.formatted(errorWords));
		}
		else { 
			add.init((GameWorld) game);
			if(game.dentroDeTablero(add.getPos())) {
			game.addObject(add);
			view.showGame();
			} else {
				errorWords = "(" + add.getRow() +","+ add.getCol()+") "+ add.getName().substring(0, 1).toUpperCase() +
	                      add.getName().substring(1).toLowerCase();
				view.showError(Messages.INVALID_GAME_OBJECT.formatted(errorWords));
			}
		}
	}
}
