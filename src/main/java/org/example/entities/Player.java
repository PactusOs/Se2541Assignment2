package org.example.entities;

import java.util.ArrayList;

public class Player extends Student {
    private int height;
    private int weight;
    private String skill;

    public int getHeight(){
        return this.height;
    }
    public void setHeight(int height){
        this.height=height;
    }

    public int getWeight(){
        return this.weight;
    }
    public void setWeight(int weight){
        this.weight=weight;
    }

    public String getSkill(){
        return this.skill;
    }
    public void setSkill(String skill){
        this.skill=skill;
    }

    ArrayList<String> players = new ArrayList<>();
    public Player() {
        players.add("PPT");
        players.add("ALK");
        players.add("AVT");
        players.add("SPS");
    }
    public String getPlayer(int index) {
        return players.get(index);
    }


}
