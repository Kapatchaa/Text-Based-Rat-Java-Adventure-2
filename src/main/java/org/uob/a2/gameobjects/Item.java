package org.uob.a2.gameobjects;

public class Item extends GameObject {
    private String name;
    private String description;
    private String use;
    private Room usedIn;

    public Item(String name, String description, String use){
        super(name, description);
        this.use = use;
    }

    public String getUse(){
        return use;
    }
}
