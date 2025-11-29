package tp1.logic.gameobjects;


import java.util.Arrays;
import java.util.List;

import tp1.control.commands.Command;
import tp1.control.commands.UpdateCommand;
import tp1.logic.GameWorld;



public class GameObjectFactory {
	
	private static final List<GameObject> availableObjects = Arrays.asList(
			new Land(),
			new ExitDoor(),
			new Goomba(),
			new Mario(),
			new Mushroom(),
			new Box()
		);
	
	public static GameObject parse(String objWords[]) {

	    for (GameObject obj: availableObjects) {
	        GameObject parsed = obj.parse(objWords);
	        if (parsed != null) {
	        	return parsed;
	        }
	    }
	    return null;
	}

	
}
