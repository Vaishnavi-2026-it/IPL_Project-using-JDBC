package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.Ipl_Service;

public class Ipl_Controller {

    public static void main(String[] args) {

        Ipl_Service service = new Ipl_Service();

        List<Player> allPlayers =  service.getAllPlayers();

        for(Player p : allPlayers) {

            System.out.println("Player Id : " + p.getPid());
            System.out.println("Jersey No : " + p.getJn());
            System.out.println("Player Name : " + p.getPname());
            System.out.println("Runs : " + p.getRuns());
            System.out.println("Wickets : " + p.getWickets());
            System.out.println("Team : " + p.getTname());

            System.out.println("----------------------");
        }
        // INSERT
        Player p = new Player(
                167,450,"Rohit Sharma",
                650,0,"KKR");

        service.insertPlayer(p);
        System.out.println("Player id inserted..." +p);

        // SEARCH
        Player player =
                service.searchPlayerByPid(101);

        System.out.println("The player is:" +player.getPname());

        // UPDATE
        service.update(101, 1000);

        System.out.println("Data Updated.....");
    }
   }
