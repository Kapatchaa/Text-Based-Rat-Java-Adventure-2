package org.uob.a2.gameobjects;

public class Score {
    private int score;
    
    public Score(){
        score = 100;
    }

    public void update(String reason){
        if (reason.equals("move")){
            score -= 1;
        }
        else if (reason.equals("unlock")){
            score += 10;
        }
        else if (reason.equals("tech")){
            score += 5;
        }
    }

    public int getScore(){
        return this.score;
    }
}
