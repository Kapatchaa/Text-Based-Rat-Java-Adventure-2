package org.uob.a2.gameobjects;
import org.uob.a2.simulation.*;
import java.util.ArrayList;

public class ProducerMachine extends Machine implements Producer{
    private String resource;
    private int amount;
    private boolean foundName = false;

    public ProducerMachine(String name, String description, boolean on, String type, String resource, int amount){
        super(name, description, on, type);
        this.resource = resource;
        this.amount = amount;

    }

    public String produce(GameMap map){
        ArrayList<String> recourseNames = map.getResourceNames();
        for (int i=0;i<recourseNames.size();i++){
            if (recourseNames.get(i).equals(resource)){
                foundName = true;
            }
        }
        if (!foundName){
            map.addResource(resource, 0);
            foundName = false; // in case another
        }
        int currentAmount = map.getCurrentResourceAmount(resource);
        if (isOn()){
            currentAmount += amount;
            map.changeResourceAmount(resource, currentAmount);
            return "Producer Produced\n";
        } else {
            return "Producer could not produce due to being toggled off\n";
        }
    }
    
    public String tick(GameMap map){
        return produce(map);
    }

    public void increaseAmount(){
        amount++;
    }

}