package org.uob.a2.gameobjects;
import org.uob.a2.simulation.*;

public class ConsumerMachine extends Machine implements Consumer{
    private String resource;
    private int amount;

    public ConsumerMachine(String name, String description, boolean on, String type, String resource, int amount){
        super(name, description, on, type);
        this.resource = resource;
        this.amount = amount;

    }

    public String consume(GameMap map){
        int currentAmount = map.getCurrentResourceAmount(resource);
        if (isOn()){
            currentAmount -= amount;
            if (currentAmount<0){
                currentAmount = 0;
                map.changeResourceAmount(resource, currentAmount);
                return "Consumer could not consume due to ineffcient resources.\n";
            }
            map.changeResourceAmount(resource, currentAmount);
            return "Consumer Consumed.\n";
        } else {
            return "Consumer could not consume due to being toggled off.\n";
        }
    }

    public String tick(GameMap map){
        return consume(map);
    }

}