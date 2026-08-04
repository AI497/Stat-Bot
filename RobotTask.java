import becker.robots.*;

public class RobotTask {

	public void run() {
		// TODO Auto-generated method stub
		
		// build a random city called waterloo
		City maze = new City("maze.txt");
		maze.showThingCounts(true); //shows the number of things per intersection

	
		// build a robot in the city waterloo starting at street 4, avenue 1
		StatsBot r = new StatsBot(maze, 4, 4, Direction.NORTH, 0);

		
		//picks up first object
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();


		//movements to reach the second set of things, and pick all things
		r.moveWest();
		r.moveWest();
		r.moveNorth();
		r.moveWest();
		r.moveNorth();
		r.moveNorth();
		r.moveEast();
		r.moveEast();
		r.moveSouth();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();


		//movements to reach the third thing, and picking it up as well
		r.moveNorth();
		r.moveEast();
		r.moveSouth();
		r.moveEast();
		r.moveSouth();
		r.moveEast();
		r.moveSouth();
		r.moveSouth();
		r.moveEast();
		r.moveEast();
		r.moveEast();
		r.moveSouth();
		r.moveSouth();
		r.moveSouth();
		r.pickAndCount();

		//movements to reach the fourth set of things, and picking them all 
		r.moveNorth();
		r.moveNorth();
		r.moveNorth();
		r.moveWest();
		r.moveWest();
		r.moveWest();
		r.moveNorth();
		r.moveNorth();
		r.moveWest();
		r.moveNorth();
		r.moveWest();
		r.moveNorth();
		r.moveWest();
		r.moveWest();
		r.moveWest();
		r.moveNorth();
		for (int i = 0; i < 8; i++){
			r.moveEast();
		}
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();


		//movements to reach the fifth set of things, and picking all of them up
		for (int i = 0; i< 8; i++){
			r.moveWest();
		}
		r.moveSouth();
		r.moveSouth();
		r.moveWest();
		r.moveSouth();
		r.moveSouth();
		r.moveSouth();
		r.moveSouth();
		r.moveEast();
		r.moveSouth();
		r.pickAndCount();
		r.pickAndCount();


		//movements to reach the sixth set of things, and picking them all up
		r.moveNorth();
		r.moveEast();
		r.moveEast();
		r.moveEast();
		r.moveEast();
		r.moveSouth();
		r.moveEast();
		r.moveSouth();
		r.moveEast();
		r.moveSouth();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();
		r.pickAndCount();


		//variables for the probabilities of moving in each direction compared to the total moves
		double northProb  = ((double) r.getNorthMoves() / r.getTotalMoves()) * 100;
		double eastProb = ((double) r.getEastMoves() / r.getTotalMoves()) * 100;
		double southProb = ((double) r.getSouthMoves() / r.getTotalMoves()) * 100;
		double westProb = ((double) r.getWestMoves() / r.getTotalMoves()) * 100;

		//output
		System.out.println("North Probability: " + northProb + "%");
		System.out.println("East Probability: " + eastProb + "%");
		System.out.println("South Probability: " + southProb + "%");
		System.out.println("West Probability: " + westProb + "%");

		//variable for the total things picked
		double thingsProb = ((double) r.getThingsPickedUp() / r.getTotalMoves())*100;

		//output
		System.out.println("Probability of Picking Up A Thing in an Intersection: " + thingsProb + "%");
		
	}

}
