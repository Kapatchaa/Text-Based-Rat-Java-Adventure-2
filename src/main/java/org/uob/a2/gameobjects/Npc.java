package org.uob.a2.gameobjects;

public class Npc extends GameObject {
    private String name;
    private String dialogue;
    
    public Npc(String name, String dialogue) {
        super(name, dialogue); // works like a description
    }
}
