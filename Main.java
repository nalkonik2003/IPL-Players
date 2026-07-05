package com.players_project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

	public static void main(String[] args) {
		
		Map<String,List<Player>> Ipl_2026_db=new HashMap<>();
		List<Player> rcb_team=new ArrayList<>();
		rcb_team.add(new Player(18,"Virat Kolhi",888,0,"RCB"));
		rcb_team.add(new Player(78,"Rajat Patidar",699,1,"RCB"));
		rcb_team.add(new Player(28,"Phil Salt",403,1,"RCB"));
		rcb_team.add(new Player(99,"jitesh sharma",261,0,"RCB"));
		rcb_team.add(new Player(19,"Devdutt padikkal",247,0,"RCB"));
		rcb_team.add(new Player(24,"Krunal pandya",182,5,"RCB"));
		rcb_team.add(new Player(17,"Tim David",214,0,"RCB"));
		rcb_team.add(new Player(15,"Yash Dayal",699,1,"RCB"));
		rcb_team.add(new Player(31,"suyash sharma",33,14,"RCB"));
		rcb_team.add(new Player(16,"Josh Hazlewood",88,11,"RCB"));
		
		List<Player> gt_team=new ArrayList<>();
		gt_team.add(new Player(77, "Shubman Gill", 650, 0, "GT"));
		gt_team.add(new Player(5, "Sai Sudharsan", 759, 0, "GT"));
		gt_team.add(new Player(23, "Jos Buttler", 538, 0, "GT"));
		gt_team.add(new Player(8, "Sherfane Rutherford", 291, 0, "GT"));
		gt_team.add(new Player(42, "Rahul Tewatia", 210, 3, "GT"));
		gt_team.add(new Player(15, "Washington Sundar", 180, 0, "GT"));
		gt_team.add(new Player(14, "Rashid Khan", 95, 9, "GT"));
		gt_team.add(new Player(9, "Kagiso Rabada", 18, 8, "GT"));
		gt_team.add(new Player(13, "Mohammed Siraj", 25, 6, "GT"));
		gt_team.add(new Player(33, "Prasidh Krishna", 12, 5, "GT"));
		
		List<Player> rr_team=new ArrayList<>();
		rr_team.add(new Player(16, "Sanju Samson", 480, 0, "RR"));
		rr_team.add(new Player(9, "Yashasvi Jaiswal", 690, 0, "RR"));
		rr_team.add(new Player(17, "Jos Buttler", 520, 0, "RR"));
		rr_team.add(new Player(23, "Riyan Parag", 573, 4, "RR"));
		rr_team.add(new Player(7, "Shimron Hetmyer", 310, 0, "RR"));
		rr_team.add(new Player(19, "Dhruv Jurel", 240, 0, "RR"));
		rr_team.add(new Player(42, "Ravichandran Ashwin", 110, 5, "RR"));
		rr_team.add(new Player(20, "Trent Boult", 35, 8, "RR"));
		rr_team.add(new Player(24, "Avesh Khan", 22, 7, "RR"));
		rr_team.add(new Player(11, "Sandeep Sharma", 15, 14, "RR"));
		
		List<Player> csk_team=new ArrayList<>();
		csk_team.add(new Player(7, "MS Dhoni", 161, 0, "CSK"));
		csk_team.add(new Player(33, "Ruturaj Gaikwad", 720, 0, "CSK"));
		csk_team.add(new Player(3, "Devon Conway", 450, 0, "CSK"));
		csk_team.add(new Player(8, "Ravindra Jadeja", 280, 12, "CSK"));
		csk_team.add(new Player(10, "Moeen Ali", 220, 8, "CSK"));
		csk_team.add(new Player(11, "Shivam Dube", 410, 2, "CSK"));
		csk_team.add(new Player(21, "Deepak Chahar", 45, 5, "CSK"));
		csk_team.add(new Player(90, "Matheesha Pathirana", 20, 8, "CSK"));
		csk_team.add(new Player(18, "Tushar Deshpande", 15, 9, "CSK"));
		csk_team.add(new Player(5, "Maheesh Theekshana", 35, 7, "CSK"));
		
		List<Player> mi_team=new ArrayList<>();
		mi_team.add(new Player(45, "Rohit Sharma", 418, 0, "MI"));
		mi_team.add(new Player(63, "Suryakumar Yadav", 640, 0, "MI"));
		mi_team.add(new Player(13, "Ishan Kishan", 410, 0, "MI"));
		mi_team.add(new Player(24, "Tilak Varma", 520, 0, "MI"));
		mi_team.add(new Player(77, "Hardik Pandya", 330, 11, "MI"));
		mi_team.add(new Player(19, "Tim David", 250, 0, "MI"));
		mi_team.add(new Player(8, "Jasprit Bumrah", 40, 2, "MI"));
		mi_team.add(new Player(15, "Gerald Coetzee", 35, 5, "MI"));
		mi_team.add(new Player(28, "Piyush Chawla", 20, 1, "MI"));
		mi_team.add(new Player(30, "Akash Madhwal", 12, 1, "MI"));
		
		Ipl_2026_db.put("RCB",rcb_team);
		Ipl_2026_db.put("Gt",gt_team);
		Ipl_2026_db.put("RR",rr_team);
		Ipl_2026_db.put("CSK",csk_team);
		Ipl_2026_db.put("MI",mi_team);
		
		for(String team:Ipl_2026_db.keySet()) {
			System.out.println("Team  :"+team);
			List<Player>Players=Ipl_2026_db.get(team);
			for(Player p:Players) {
				System.out.println(p);
			}
			System.out.println("============================================");
		}
		
		
		System.out.println(Ipl_2026_db);
	}

}
