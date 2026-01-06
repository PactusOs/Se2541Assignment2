package org.example;
import org.example.entities.Player;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

    Player player1= new Player();
    player1.getPlayer(1);
        String playerInfo=player1.toString();
        System.out.println(playerInfo);
    }


}