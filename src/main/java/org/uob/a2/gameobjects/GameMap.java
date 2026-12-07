package org.uob.a2.gameobjects;
import java.util.HashMap;
import org.uob.a2.gameobjects.*;
import java.util.ArrayList;

public class GameMap {
    private Player player = new Player();
    private Score score = new Score();
    private Draw draw = new Draw();
    private Room currentRoom;
    private boolean isRunning;
    private HashMap<String, Room> rooms;
    private HashMap<String, Room> slots;
    private HashMap<String, Integer> resources;
    private ArrayList<Integer> resourceAmounts = new ArrayList<Integer>();
    private ArrayList<String> resourceNames = new ArrayList<String>();
    private ArrayList<Machine> machines = new ArrayList<Machine>();
    private ArrayList<EndCondition> endConditions = new ArrayList<EndCondition>();
    private int tickCount;
    private Room lockedRoom;
    private boolean donated;

    public GameMap(){
        rooms = new HashMap<>();
        slots = new HashMap<>();
        resources = new HashMap<>();
        this.isRunning = true;
        currentRoom = null;
        tickCount = 0;
        donated = false;
    }
    

    public void addRoom(String name, String description, String id){
        Room room = new Room(name, description);
        rooms.put(id, room);
    }

    public void addItem(String id, String name, String description, String use){
        Room theRoom = rooms.get(id);
        Room theSlot = slots.get(id);

        if (theRoom!=null){
            Item item = new Item(name, description, use);
            theRoom.addItem(item);
        } 
        else if (theSlot!=null) {
            Item item = new Item(name, description, use);
            theSlot.addItem(item);
        }
    }

    public void addKey(String id, String name, String description, String use){
        Room theRoom = rooms.get(id);
        Room theSlot = slots.get(id);

        if (theRoom!=null){
            Key key = new Key(name,description,use); 
            theRoom.addItem(key);
        } 
        else if (theSlot!=null){
            Key key = new Key(name,description,use); 
            theSlot.addItem(key);
        } 
        
    }
    
    public void addNpc(String name, String talk, String id){
        Npc npc = new Npc(name, talk);
        Room theRoom = rooms.get(id);
        theRoom.addNpc(npc);
    }

    public void addStart(String id){
        Room theRoom = rooms.get(id);
        setCurrentRoom(theRoom);
    }

    public void addExit(String direction, String destination, String id){
        Room theRoom = rooms.get(id);
        Room destinationRoom = rooms.get(destination);
        Exit exit = new Exit(direction, destinationRoom, false);
        theRoom.addExit(exit);
    }

    public boolean checkExit(String id){
        if (rooms.get(id) == null){
            return false;
        } else {
            return true;
        }
    }

    public void addMachine(String id, String name, String type, String description, String onOff, String resource, int amount){
        Room theRoom = rooms.get(id);
        boolean on;
        if (onOff.equals("ON")){
            on = true;
        } else {
            on = false;
        }
        if (type.equals("PRODUCER")){
            ProducerMachine producer = new ProducerMachine(name, description, on, type, resource, amount);
            theRoom.addMachine(producer, name);
            machines.add(producer);
        }
        else if (type.equals("CONSUMER")){
            ConsumerMachine consumer = new ConsumerMachine(name, description, on, type, resource, amount);
            theRoom.addMachine(consumer, name);
            machines.add(consumer);
        }
    }

    public void addConverter(String id, String name, String type, String description, String onOff, String resourceUse, int useAmount, String resourceMade, int madeAmount){
        Room theRoom = rooms.get(id);
        boolean on;
        if (onOff.equals("ON")){
            on = true;
        } else {
            on = false;
        }
        ConverterMachine converter = new ConverterMachine(name, description, on, type, resourceUse, useAmount, resourceMade, madeAmount);
        theRoom.addMachine(converter, name);
        machines.add(converter);

    }

    public void lockExits(String id){
        lockedRoom = rooms.get(id);
        for (String j : rooms.keySet()){
            Room room = rooms.get(j);
            Exit[] exits = room.findExits();
            for (int i=0;i<exits.length;i++){
                if (exits[i]==null){
                    continue;
                }
                Room destinationRoom = exits[i].getDestination();
                if (destinationRoom == lockedRoom){
                    exits[i].lock();
                }
            }
        } 
    }

    public void unlockExits(){
        for (String j : rooms.keySet()){
            Room room = rooms.get(j);
            Exit[] exits = room.findExits();
            for (int i=0;i<exits.length;i++){
                if (exits[i]==null){
                    continue;
                }
                if (exits[i].getLocked()){
                    exits[i].unlock();
                }
            }
        } 
    }

    public boolean canUnlock(Room theRoom){
        Exit[] exits = theRoom.findExits();
        for (int i=0;i<exits.length;i++){
            if (exits[i] == null){
                continue;
            }
            Room destinationRoom = exits[i].getDestination();
            if (destinationRoom == lockedRoom){
                return true;
            }
        }
        return false;
    }

    public void slotRoom(String id, String slot){
        Room theRoom = rooms.get(id);
        slots.put(slot, theRoom);
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running){
        isRunning = running;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public Player getPlayer(){
        return player;
    }

    public Score getScore(){
        return score;
    }

    public Draw getDraw(){
        return draw;
    }

    public ArrayList<Machine> getMachines(){
        return machines;
    }
    
    public void setCurrentRoom(Room room){
        currentRoom = room;
    }

    public int getCurrentResourceAmount(String resource){
        for (int i=0;i<resourceNames.size();i++){
            if (resourceNames.get(i).equals(resource)){
                return resourceAmounts.get(i);
            }
        }
        return -1;
    }

    public void addResource(String name, int amount){
        resourceNames.add(name);
        resourceAmounts.add(amount);
    }

    public void changeResourceAmount(String name, int newAmount){
        for (int i=0;i<resourceNames.size();i++){
            if (resourceNames.get(i).equals(name)){
                resourceAmounts.set(i, newAmount);
            }
        }
    }

    public ArrayList<String> getResourceNames(){
        return resourceNames;
    }

    public void increaseTickCount(){
        tickCount++;
    }

    public int getTickCount(){
        return tickCount;
    }

    public HashMap<String, Room> getRooms(){
        return rooms;
    }

    public void addEndConditions(){
        EndConditions endCondition1 = new EndConditions("Congratulations on defeating the Rat King and saving your wife. It's all over now.",1);
        EndConditions endCondition2 = new EndConditions("Unfortunetly, the Rat King got too unhappy with you and you were sentenced to death. It's all over now.",2);

        addEndCondition(endCondition1);
        addEndCondition(endCondition2);
    }
    
    public void addEndCondition(EndCondition endCondition) {
        endConditions.add(endCondition);
    }

    public ArrayList<EndCondition> getEndCondtions(){
        return endConditions;
    }

    public void donate(){
        changeResourceAmount("cheese-sap",getCurrentResourceAmount("cheese-sap")-1);
        donated=true;
    }

    public boolean haveDonated(){
        return donated;
    }
}
