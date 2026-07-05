package com.players_project;

public class Player {

	private int JerseyNo;
	
	private String Name;
	
	private int Runs;
	
	private int Wickets;
	
	private String TeamName;
	
	

	@Override
	public String toString() {
		return "Player ["
				+"JerseyNo=: " + JerseyNo +
				",    Name=: " + Name +
				",    Runs=: " + Runs + 
				",   Wickets=:" + Wickets+
				",  TeamName=:" + TeamName + "]";
	}

	public Player() {
		super();
	}

	public Player(int jerseyNo, String name, int runs, int wickets, String teamName) {
		super();
		JerseyNo = jerseyNo;
		Name = name;
		Runs = runs;
		Wickets = wickets;
		TeamName = teamName;
	}

	public int getJerseyNo() {
		return JerseyNo;
	}

	public void setJerseyNo(int jerseyNo) {
		JerseyNo = jerseyNo;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getRuns() {
		return Runs;
	}

	public void setRuns(int runs) {
		Runs = runs;
	}

	public int getWickets() {
		return Wickets;
	}

	public void setWickets(int wickets) {
		Wickets = wickets;
	}

	public String getTeamName() {
		return TeamName;
	}

	public void setTeamName(String teamName) {
		TeamName = teamName;
	}

	
	
	
}
