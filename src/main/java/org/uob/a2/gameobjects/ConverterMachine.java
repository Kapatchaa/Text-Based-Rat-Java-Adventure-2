package org.uob.a2.gameobjects;
import org.uob.a2.simulation.*;
import java.util.ArrayList;

public class ConverterMachine extends Machine implements Consumer, Producer{
    private String resourceUse;
    private int madeAmount;
    private String resourceMade;
    private int useAmount;
    private boolean foundName = false;

    public ConverterMachine(String name, String description, boolean on, String type, String resourceUse, int useAmount, String resourceMade, int madeAmount){
        super(name, description, on, type);
        this.resourceUse = resourceUse;
        this.useAmount = useAmount;
        this.resourceMade = resourceMade;
        this.madeAmount = madeAmount;

    }

    public String convert(GameMap map){
        String consumeValue = consume(map);
        if (consumeValue.equals("consumed")){
            return produce(map);
        }
        else if (consumeValue.equals("ineffcient")){
            return "Converter could not convert due to ineffcient resources.\n";
        } else {
            return "Converter could not convert due to being toggled off.\n";
        }
    }

    public String consume(GameMap map){
        int currentAmount = map.getCurrentResourceAmount(resourceUse);
        int tempAmount = currentAmount;
        if (isOn()){
            currentAmount -= useAmount;
            if (currentAmount<0){
                map.changeResourceAmount(resourceUse, tempAmount);
                return "ineffcient";
            }
            map.changeResourceAmount(resourceUse, currentAmount);
            return "consumed";
        } else {
            return "off";
        }
    }

    public String produce(GameMap map){
        ArrayList<String> recourseNames = map.getResourceNames();
        for (int i=0;i<recourseNames.size();i++){
            if (recourseNames.get(i).equals(resourceMade)){
                foundName = true;
            }
        }
        if (!foundName){
            map.addResource(resourceMade, 0);
            foundName = false; // in case another
        }
        int currentAmount = map.getCurrentResourceAmount(resourceMade);
        currentAmount += madeAmount;
        map.changeResourceAmount(resourceMade, currentAmount);
        return "Converter Converted.\n";
    }

    public String tick(GameMap map){
        return convert(map);
    }


}