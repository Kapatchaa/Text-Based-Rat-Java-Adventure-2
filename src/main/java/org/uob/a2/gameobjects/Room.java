package org.uob.a2.gameobjects;
import java.util.HashMap;
import java.util.ArrayList;

public class Room extends GameObject{
    private String name;
    private String description;
    private Exit North;
    private Exit South;
    private Exit West;
    private Exit East;
    private Item item;
    private Npc npc;
    private HashMap<String, Machine> machines;
    private ArrayList<Item> items = new ArrayList<Item>();

    public Room(String name, String description) {
        super(name, description);
        this.North = null; 
        this.South = null;
        this.West = null; 
        this.East = null;
        this.item = null;
        this.npc = null;
        machines = new HashMap<>();
    }

    
    public void addExit(Exit exit) {
        String direction = exit.getName();
        if (direction.equals("north")){
            North = exit;
        }
        else if (direction.equals("south")){
            South = exit;
        }
        else if (direction.equals("west")){
            West = exit;
        }
        else if (direction.equals("east")){
            East = exit;
        }
        
    }
    public Exit getExit(String direction){
        if (direction.equals("north")){
            return North;
        }
        else if (direction.equals("south")){
            return South;
        }
        else if (direction.equals("west")){
            return West;
        }
        else if (direction.equals("east")){
            return East;
        } else {
            return null;
        }
    }

    public Exit[] findExits(){
        return new Exit[]{North, South, West, East}; 
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item){
        //this.item = null;
        for (int i=0;i<items.size();i++){
            if (items.get(i)==item){
                items.remove(i);
            }
        }
    }

    public boolean canRemoveItem(){
        if (items.size() == 0){
            return false;
        } else {
            return true;
        }
    }

    public ArrayList<Item> getItems(){
        return items;
    }

    public void addNpc(Npc npc) {
        this.npc = npc;
    }

    public void removeNpc() {
        this.npc = null;
    }

    public Npc getNpc() {
        return this.npc;
    }

    public void addMachine(Machine machine, String name){
        machines.put(name, machine);
    }
    
    public Machine getMachine(String name) {
        return machines.get(name);
    }

    public HashMap<String, Machine> getMachines(){
        return machines;
    }

    public String toString(){
        String possibleExits = "";
        String possibleItems = "";
        String possibleNpc = "";
        String possibleMachines = "";
        if (this.North != null) {
            possibleExits += "north" + " ";
        }
        if (this.West != null) {
            possibleExits += "west"+ " ";
        }
        if (this.South != null) {
            possibleExits += "south"+ " ";
        }
        if (this.East != null) {
            possibleExits += "east"+ " ";
        }
        if (items.size()!=0){
            for (int i=0;i<items.size();i++){
                possibleItems += "\n There is an item in this room called "+items.get(i).getName()+ ".";
            }
        }
        if (this.npc != null) {
            possibleNpc = "\n There is an Npc in this room called "+this.npc.getName()+ ".";
        }
        if (!this.machines.isEmpty()){
            for (String i : this.machines.keySet()){ //for each
                Machine machine = this.machines.get(i);
                possibleMachines += "\n There is a "+machine.getType().toLowerCase()+" in this room called "+machine.getName()+".";
            }
        }
        return "You are currently in "+getName()+ ": "+getDescription()+"\n The possible exits are: "+possibleExits + possibleNpc + possibleItems + possibleMachines;
    }
}
