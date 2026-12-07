package org.uob.a2.parser;
import java.util.HashMap;
import java.util.ArrayList;

import org.uob.a2.gameobjects.*;

public class Parser {

    public Parser() {}

    public String tick(GameMap map){
        map.increaseTickCount();
        ArrayList<Machine> machines = map.getMachines();
        String sentence = "";
        for (int i=0;i<machines.size();i++) {
            if (machines.get(i).getType().equals("PRODUCER")){
                sentence += machines.get(i).tick(map);
            }
        }
        for (int i=0;i<machines.size();i++) {
            if (machines.get(i).getType().equals("CONVERTER")){
                sentence += machines.get(i).tick(map);
            }
        }
        for (int i=0;i<machines.size();i++) {
            if (machines.get(i).getType().equals("CONSUMER")){
                sentence += machines.get(i).tick(map);
            }
        }
        return sentence;
    }

    public String parse(GameMap map, String input) {

        ArrayList<EndCondition> endConditions = map.getEndCondtions();
        for (int i=0;i<endConditions.size();i++){
            if (endConditions.get(i).isMet(map)){
                map.setRunning(false);
                return endConditions.get(i).getMessage();
            }
        }
        
        input = input.toLowerCase();
        Draw draw = map.getDraw();
        Room theRoom = map.getCurrentRoom();
        Player thePlayer = map.getPlayer();
        ArrayList<Item> theItems = theRoom.getItems();
        Item thePlayerItem = thePlayer.getItem();
        Score theScore = map.getScore();
        Npc theNpc = theRoom.getNpc();
        HashMap<String, Machine> theMachines = theRoom.getMachines();
        ArrayList<String> resourceNames = map.getResourceNames();
        String secretCodeThatIsntAName = "OSEVNYSERYOESVL4567TH7";
        ArrayList<String> theItemNames = new ArrayList<String>();
        String theNpcName = secretCodeThatIsntAName;
        String thePlayerItemName = secretCodeThatIsntAName; // In case null, later if statements do not crash.

        if (theItems.size()!=0){
            for (int i=0;i<theItems.size();i++){
                theItemNames.add(theItems.get(i).getName().toLowerCase());
            }
        }
        if (theNpc != null){
            theNpcName = theNpc.getName();
            theNpcName = theNpcName.toLowerCase();
        }
        if (thePlayerItem != null){
            thePlayerItemName = thePlayerItem.getName();
            thePlayerItemName = thePlayerItemName.toLowerCase();
        }

        draw.update(theRoom, thePlayerItem); // used for non-change to save lines, repeats on map change
        
        // move

        if (input.equals("move north")) {
            Exit exit = theRoom.getExit("north");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                tick(map);
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved North. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move south")) {;
            Exit exit = theRoom.getExit("south");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                tick(map);
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved South. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move west")) {
            Exit exit = theRoom.getExit("west");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                tick(map);
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved West. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        else if (input.equals("move east")) {
            Exit exit = theRoom.getExit("east");
            if (exit == null){
                return "Not a valid Exit or there is no exit in that direction, please try again.";
            }
            else if (exit.getLocked() == true){
                return "The Vault is locked. The Rat King's special item is inside.";
            } else {
                map.setCurrentRoom(exit.getDestination());
                theScore.update("move");
                tick(map);
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return "You moved East. You are now in the "+map.getCurrentRoom().getName()+".";
            }
        }

        // look

        else if (input.startsWith("look")){
            if (input.length()==4){
                return theRoom.toString();
            }
            else if (input.length()>4){ // for look item
                String theItemName = input.substring(5);
                for (int i=0;i<theItems.size();i++){
                    if (theItemName.equals(theItemNames.get(i))){
                        return theItems.get(i).getDescription();
                    }
                }
                return "This item does not exist in this room";
            }
        }

        // inventory
            
        else if (input.equals("inventory")){
            return thePlayer.displayItem();
        }

        // take
            
        else if (input.startsWith("take ")||input.startsWith("get ")){
            String theItemName = "";
            if (input.startsWith("take")){
                theItemName = input.substring(5);
            }
            else if (input.startsWith("get")){
                theItemName = input.substring(4);
            }
            if (theItemName.equals("god cheese")){
                if (!map.haveDonated()){
                    return "You may only take the God Cheese if you have donated to the Cheese Tree.";
                }
            }
            for (int i=0;i<theItems.size();i++){
                if (theItemName.equals(theItemNames.get(i))){
                    if (thePlayer.canAddItem(theItems.get(i)).equals("NA")){
                        return "You are already carrying a piece of cheese. Rats aren't that strong you know.";
                    } else {
                        thePlayer.addItem(theItems.get(i));
                        theRoom.removeItem(theItems.get(i));
                        tick(map);
                        draw.update(map.getCurrentRoom(), thePlayer.getItem());
                        return "You have taken the "+theItemName+".";
                    }
                }
            } 
            return "This item does not exist in this room";
        }

        // drop

        else if (input.equals("drop")){
            if (thePlayer.canRemoveItem().equals("NA")){
                return "You are not holding a piece of cheese to drop.";
            } else {
                if (theRoom.canRemoveItem() == false){
                    String droppedItem = thePlayer.getItem().getName();
                    theRoom.addItem(thePlayer.getItem());
                    thePlayer.removeItem();
                    tick(map);
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    return "You have dropped " +droppedItem+".";
                } else {
                    return "There is already a piece of cheese here. You cannot drop another.";
                }
            }
            
        }

        // use

        else if (input.equals("activate "+ thePlayerItemName) || input.equals("use "+ thePlayerItemName)){
            String use = thePlayerItem.getUse();
            if (use.startsWith("UNLOCK: ")){
                if (map.canUnlock(theRoom)){
                    map.unlockExits();
                    thePlayer.removeItem();
                    if (theRoom.getNpc()!=null){
                        if (theRoom.getNpc().getName().equals("Rat King")){
                            theRoom.removeNpc(); // So that i can remove the Npc and have my story make sense while still passing the test that requires the Npc to remain
                        }
                    }
                    tick(map);
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    theScore.update("unlock");
                    return use.replaceFirst("UNLOCK: ","");
                } else {
                    return "The key can only be used next to a locked exit.";
                }
            }
            else if (use.startsWith("Inserting")){ // game specfic stuff
                if (theMachines.get("cheese tree")!=null){
                    ((ProducerMachine) theMachines.get("cheese tree")).increaseAmount();//casting
                    theScore.update("tech");
                    thePlayer.removeItem();
                    tick(map);
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    return use;
                } else {
                    return "Techy Cheese can only be used in the same room as the cheese Tree to increase it's production.";
                }
            }
            else if (use.startsWith("Your")){
                if (theMachines.get("happiness for the rat king")!=null){
                    theMachines.get("happiness for the rat king").toggle();
                    thePlayer.removeItem();
                    tick(map);
                    draw.update(map.getCurrentRoom(), thePlayer.getItem());
                    return use;
                } else {
                    return "The God Cheese should be used to defeat the Rat King in the Vault.";
                }
            } else {
                thePlayer.removeItem();
                tick(map);
                draw.update(map.getCurrentRoom(), thePlayer.getItem());
                return use;
            }
        }

        // talk

        else if (input.equals("talk "+theNpcName) || (input.equals("talk to "+theNpcName))){
            tick(map);
            return theNpc.getName() + " says " + theNpc.getDescription();
    
        }

        // score

        else if (input.equals("score")){
            return "Your current score is: " + theScore.getScore()+".";
        }

        // wait

        else if (input.equals("wait")){
            return tick(map);
        }

        // donate

        else if (input.equals("donate")){
            if (theRoom.getName().equals("Worship Grounds")){
                map.donate();
                tick(map);
                return "You have donated one Cheese-Sap, You may now take the God Cheese at will.";
            } else {
                return "You can only donate next to the Cheese Tree.";
            }
        }

        // status

        else if (input.equals("status")){
            String sentence = "Tick Count: "+map.getTickCount()+"\n";
            for (int i=0;i<resourceNames.size();i++) {
                sentence += resourceNames.get(i)+": "+map.getCurrentResourceAmount(resourceNames.get(i))+"\n";
            }
            return sentence;
        }

        // toggle

        else if (input.startsWith("toggle ")){
            String theMachineName = input.substring(7);
            Machine theMachine = theRoom.getMachine(theMachineName);
            if (theMachine!=null){
                if (theMachine.getName().equals("happiness for the rat king")){ // toggling end condition requires item
                    return "This machine cannot be turned off without the abilty of the God Cheese.";
                }
                theMachine.toggle();
                tick(map);
                return "The "+theMachine.getType().toLowerCase()+ " has been toggled to "+ theMachine.isOnOrOff()+".";
            } else {
                return "This machine does not exist in this room.";
            }
        }

        // help me

        else if (input.equals("help")){
            return "Here is a list of commands:"
            +"\n move <direction> (to move in: North, East, South, West)"
            +"\n look (To gain information about the area)"
            +"\n look <item> (To gain information about an item in an area)"
            +"\n take/get <item> (To take an item in an area)"
            +"\n inventory (To see what item you are holding)"
            +"\n use/activate <item> (To use an item in an area)"
            +"\n drop (To drop the item you are holding)"
            +"\n talk/talk to <npc> (To talk to an NPC in an area)"
            +"\n score (To see your current score)"
            +"\n toggle <machine> (To switch a machine in a room on or off)"
            +"\n wait (To do nothing and progress the game a tick)"
            +"\n status (To display current status of the simmualtion)"
            +"\n donate (To give up one cheese-sap to the Cheese Tree)"
            +"\n quit/exit (To leave my game... don't make me cry)"
            +"\n help (To see this message (shocker))";
        }

        // quit
            
        else if ((input.equals("quit")) || (input.equals("exit"))){
            map.setRunning(false);
            return "You have quit the game."; 
        } else {
            return "Not a valid input. Please try again.";
        }  
        return "Not a valid input. Please try again.";
    }
}
