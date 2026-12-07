package org.uob.a2.gameobjects;
import java.util.ArrayList;

public class EndConditions implements EndCondition{

    private String message;
    private boolean met;
    private int condition;
    
    public EndConditions(String message, int condition){
        this.message = message;
        this.condition = condition;
        met = false;
    }

    public boolean isMet(GameMap map){
        if (condition == 1){ // condition: Win: Use item (formerally joke key) to toggle locked room machine
            ArrayList<Machine> machines = map.getMachines();
            for (int i=0;i<machines.size();i++){
                if (machines.get(i).getName().equals("Happiness for the Rat King".toLowerCase())){
                    if (!machines.get(i).isOn()){
                        met = true;
                    }
                }
            }
        }
        else if (condition == 2){ //condition: Lose: Cheese sap <= 0;
            ArrayList<String> resourceNames = map.getResourceNames();
            for (int i=0;i<resourceNames.size();i++){
                if (resourceNames.get(i).equals("happiness")){ // checks if exists as if it doesnt exits all tests fail
                    met = map.getCurrentResourceAmount("happiness")<=0;
                }
            }
        }
        return met;
    }

    public String getMessage(){
        return message;
    }
}