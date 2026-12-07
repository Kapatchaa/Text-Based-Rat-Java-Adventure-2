package org.uob.a2.gameobjects;
import org.uob.a2.simulation.*;

public abstract class Machine extends GameObject implements Tickable {
    private String name;
    private String description;
    private boolean on;
    private String type;
    private int tickCount;

    public Machine(String name, String description, boolean on, String type){
        super(name, description);
        this.on = on;
        this.type = type;
    }

    public String getType(){
        return type;
    }

    public boolean isOn(){
        return on;
    }

    public void toggle(){
        on = !on;
    }

    public String isOnOrOff(){
        if (on){
            return "on";
        } else {
            return "off";
        }
    }
}
