package org.uob.a2;
import java.util.Scanner;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.loader.*;
import java.io.IOException;

public class Main {

    // find . -type d -name ".ipynb_checkpoints" -exec rm -rf {} +
    // mvn test
    // mvn exec:java

    // Milestone two Finished Project - If this line is not here then it is an outdated version
        
    public static void main(String[] args) {

        String layoutFile = "/jupyter/work/kxd673 oop2/map/layout.txt";
        String contentFile = "/jupyter/work/kxd673 oop2/map/content.txt";
        Draw draw = new Draw();
        Parser parser = new Parser();
        
        try {
            MapLoader loader = new MapLoader(layoutFile, contentFile);
            GameMap map = loader.load();
            map.addEndConditions(); // works in maploader but assignment says must be here
            String result = "look";
            String parseValue = parser.parse(map, result);
            while (map.isRunning()){
            
           
            Scanner input = new Scanner(System.in);
            System.out.print("Input Command:    ");
            result = input.nextLine();
            
            
            parseValue = parser.parse(map, result);
            System.out.println(parseValue);
            
            }


            
        } catch (IOException e){ // missing file
                System.out.println("It appears the rat king has stolen a file as it is missing... "+e);
    
        } catch (MapFileException e) { // errors in the layout or content.
                System.out.println("Huge layout and/or content file error "+e);
        }
    }
}
