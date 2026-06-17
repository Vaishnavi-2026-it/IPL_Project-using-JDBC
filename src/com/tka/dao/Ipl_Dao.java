package com.tka.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;

public class Ipl_Dao {

    
    private String path = "com.mysql.cj.jdbc.Driver";
    private String url = "jdbc:mysql://localhost:3306/adv_java_433";
    private String username = "root";
    private String password = "root123";

    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    // GET ALL PLAYERS

    public List<Player> getAllPlayer() {

        List<Player> ipl_db = new ArrayList<>();

        String query = "select * from player";

        try {

            Class.forName(path);

            conn = DriverManager.getConnection(
                    url, username, password);

            pst = conn.prepareStatement(query);

            rs = pst.executeQuery();

            while(rs.next()) {

                Player p = new Player(
                        rs.getInt("pid"),
                        rs.getInt("jn"),
                        rs.getString("pname"),
                        rs.getInt("runs"),
                        rs.getInt("wickets"),
                        rs.getString("tname"));

                ipl_db.add(p);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return ipl_db;
    }
    
    //Insertion
    
    public int insertPlayer(Player p) {

        int status = 0;

        String query = "insert into player values(?,?,?,?,?,?)";

        try {

            Class.forName(path);

            conn = DriverManager.getConnection(
                    url, username, password);

            pst = conn.prepareStatement(query);

            pst.setInt(1, p.getPid());
            pst.setInt(2, p.getJn());
            pst.setString(3, p.getPname());
            pst.setInt(4, p.getRuns());
            pst.setInt(5, p.getWickets());
            pst.setString(6, p.getTname());

            status = pst.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }
    
    //Searching
    
    public Player searchPlayerByPid(int pid) {

        Player p = null;

        String query = "select * from player where pid=?";

        try {

            Class.forName(path);

            conn = DriverManager.getConnection(
                    url, username, password);

            pst = conn.prepareStatement(query);

            pst.setInt(1, pid);

            rs = pst.executeQuery();

            if(rs.next()) {

                p = new Player(
                        rs.getInt("pid"),
                        rs.getInt("jn"),
                        rs.getString("pname"),
                        rs.getInt("runs"),
                        rs.getInt("wickets"),
                        rs.getString("tname"));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return p;
    }
    //update
    
    public int update(int pid, int runs) {

        int status = 0;

        String query =
                "update player set runs=? where pid=?";

        try {

            Class.forName(path);

            conn = DriverManager.getConnection(
                    url, username, password);

            pst = conn.prepareStatement(query);

            pst.setInt(1, runs);
            pst.setInt(2, pid);

            status = pst.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return status;
    }

	
	}