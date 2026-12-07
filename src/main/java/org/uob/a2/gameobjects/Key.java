package org.uob.a2.gameobjects;

public class Key extends Item{

    public Key(String name, String description, String use){
        super(name, description, use);
    }

    @Override
    public String getUse(){
        return "UNLOCK: " + super.getUse();
    }
}
