package org.uob.a2.loader;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import org.uob.a2.gameobjects.GameMap;

public class MapLoader {
    private String layoutFile;
    private String contentFile;
    private boolean contentReaderRunning = true;
    private boolean layoutReaderRunning = true;
    private String foundSlot;
    private String foundId;
    private String layoutLine;
    private String contentLine;
    private String[] contentSection;
    private String[] layoutSection;
    private BufferedReader contentReader;
    private BufferedReader layoutReader;
    private boolean foundRoom = false;
    private boolean foundItemSlot = false;
    private boolean foundLocked = false;
    private boolean foundStart = false;
    private String CorrectStartValues = "ROOM,ITEM,NPC,MACHINE,RESOURCE,EXIT,LOCKED,ITEM_SLOT,NPC_SLOT";

    public MapLoader(String layoutFile, String contentFile) {
        this.layoutFile = layoutFile;
        this.contentFile = contentFile;
    }

    public void nextLayoutLine() throws IOException, MapFileException{
        layoutLine = layoutReader.readLine(); 
        if (layoutLine == null){
            layoutSection = null;
        }
        else if (!layoutLine.startsWith("#")&&!layoutLine.startsWith(" ")){
            layoutSection = layoutLine.split(" ");
        } else {
            layoutSection = layoutLine.trim().split(" ");;
        }
    }

    public void nextContentLine() throws IOException, MapFileException{
        contentLine = contentReader.readLine();
        if (contentLine == null){
            contentSection = null;
        }
        else if (!contentLine.startsWith("#")&&!contentLine.startsWith(" ")) {
            contentSection = contentLine.split(";");
        } else {
            contentSection = contentLine.trim().split(";");
        }
    }

    public GameMap load() throws IOException, MapFileException {
        // first make rooms
        // second find item_slot
        // third rest of content
        // fourth rest of layout

        GameMap map = new GameMap();

        contentReader = new BufferedReader(new FileReader(contentFile));
        nextContentLine();

        while (contentSection != null){
            if (contentSection[0].equals("ROOM")){
                String id = contentSection[1];
                String name = contentSection[2];
                String description = contentSection[3];
                map.addRoom(name, description, id);
                foundRoom = true;
                nextContentLine(); 
            } else {
                nextContentLine();
            }
        }
        if (!foundRoom){
            throw new MapFileException("Cannot find Rooms in content.txt");
        }
        contentReader.close();
        
        layoutReader = new BufferedReader(new FileReader(layoutFile));
        nextLayoutLine();
        
        while (layoutSection != null){
            if (layoutSection[0].equals("ITEM_SLOT")&&(layoutSection.length > 2)){
                String roomId = layoutSection[1];
                String slot = layoutSection[2];
                map.slotRoom(roomId, slot); // alternative to roomId needs to be done first as appears before items would
                foundSlot = slot;
                foundId = roomId;
                foundItemSlot = true;
                break;
            } else {
                nextLayoutLine();
            }
        }
        layoutReader.close();

        contentReader = new BufferedReader(new FileReader(contentFile));
        nextContentLine();

        while (contentSection != null){
            if (contentSection[0].equals("ITEM")){
                String roomId = contentSection[1];
                String name = contentSection[2];
                String description = contentSection[3];
                String use = contentSection[4];
                if (roomId.equals(foundId)||roomId.equals(foundSlot)){
                    map.addKey(roomId, name, description, use);
                } else {
                    map.addItem(roomId, name, description, use);
                }
                nextContentLine();
            }
            else if (contentSection[0].equals("NPC")){
                String roomId = contentSection[1];
                String name = contentSection[2];
                String talk = contentSection[3];
                map.addNpc(name, talk, roomId);
                nextContentLine();
            }
            else if (contentSection[0].equals("MACHINE")){
                String roomId = contentSection[1];
                String type = contentSection[2];
                String name = contentSection[3].toLowerCase();
                String description = contentSection[4];
                String onOff = contentSection[5];
                if (type.equals("PRODUCER")||type.equals("CONSUMER")){
                    String resource = contentSection[6];
                    int amount = Integer.parseInt(contentSection[7]);
                    map.addMachine(roomId, name, type, description, onOff, resource, amount);
                } 
                else if (type.equals("CONVERTER")){
                    String resourceUse = contentSection[6];
                    int useAmount = Integer.parseInt(contentSection[7]);
                    String resourceMade = contentSection[8];
                    int madeAmount = Integer.parseInt(contentSection[9]);
                    map.addConverter(roomId, name, type, description, onOff, resourceUse, useAmount, resourceMade, madeAmount);
                }
                nextContentLine();
            } 
            
            else if (contentSection[0].equals("RESOURCE")){
                String name = contentSection[1];
                
                int startAmount = Integer.parseInt(contentSection[2]);
                map.addResource(name, startAmount);
                nextContentLine();
            } else {
                if (!CorrectStartValues.contains(contentSection[0])&&!contentLine.startsWith("#")&&!contentLine.startsWith(" ")){
                    throw new MapFileException("Incorrect Content.txt.");
                }
                nextContentLine();
            } 
        }
        contentReader.close();

        layoutReader = new BufferedReader(new FileReader(layoutFile));
        nextLayoutLine();
        
        while (layoutSection != null){
            if (layoutSection[0].equals("START")){
                String roomId = layoutSection[1];
                map.addStart(roomId);
                foundStart = true;
                nextLayoutLine();
            }
            else if (layoutSection[0].equals("EXIT")){
                String roomId = layoutSection[1];
                String direction = layoutSection[2].toLowerCase();
                String destination = layoutSection[3];
                if (map.checkExit(destination)){
                    map.addExit(direction, destination, roomId);
                } else {
                    throw new MapFileException("Exit leads to Room that does not exist.");
                }
                nextLayoutLine();
            }
            else if (layoutSection[0].equals("LOCKED")){
                String room = layoutSection[1];
                String slot = layoutSection[2];
                map.lockExits(room);
                foundLocked = true;
                nextLayoutLine();
            } else {
                if (!CorrectStartValues.contains(layoutSection[0])&&!layoutLine.startsWith("#")&&!layoutLine.startsWith(" ")){
                    throw new MapFileException("Incorrect Layout.txt.");
                }
                nextLayoutLine();
            }
        }
        if (foundLocked){
            if (!foundItemSlot){
                throw new MapFileException("Cannot find key in layout.txt when locked room exists.");
            }
        }
        if (!foundStart){
            throw new MapFileException("Cannot find Start in layout.txt.");
        }
        layoutReader.close();

        return map;
    }


}