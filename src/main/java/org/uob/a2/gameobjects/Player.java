package org.uob.a2.gameobjects;

public class Player{
    private Item playerItem;
    
    public Player(){
        playerItem = null;
    }
    
    public String canAddItem(Item item){
        if (playerItem != null){
            return "NA";
        } else {
            return "success";
        }
    }

    public void addItem(Item item){
        playerItem = item;
    }

    public String canRemoveItem(){
        if (playerItem == null){
            return "NA";
        } else {
            return "success";
        }
    }

    public void removeItem(){
        playerItem = null;
    }

    public String displayItem(){
        if (playerItem != null){
            return "Your item is "+ playerItem.getName()+".";
        } else {
            return "You have no item.";
        }
    }

    public Item getItem(){
        return playerItem;
    }
}

