
	package com.tka.service;

	import java.util.List;

	import com.tka.dao.Ipl_Dao;
	import com.tka.entity.Player;

	public class Ipl_Service {

	    Ipl_Dao dao = new Ipl_Dao();

	    public List<Player> getAllPlayers() {

	        return dao.getAllPlayer();
	    }

	    public int insertPlayer(Player p) {

	        return dao.insertPlayer(p);
	    }

	    public Player searchPlayerByPid(int pid) {

	        return dao.searchPlayerByPid(pid);
	    }

	    public int update(int pid, int runs) {

	        return dao.update(pid, runs);
	    }

		
	}

