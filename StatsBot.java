import becker.robots.*;

public class StatsBot extends RobotSE {

    //instance variables
    private int eastMoves;
    private int westMoves;
    private int northMoves;
    private int southMoves;
    private int totalMoves;
    private int thingsPickedUp;

    public StatsBot(City city, int street, int avenue, Direction dir, int things) {

        super(city, street, avenue, dir, things);


        //all variables starting off at zero
        eastMoves = 0;
        westMoves = 0;
        northMoves = 0;
        southMoves = 0;
        totalMoves = 0;
        thingsPickedUp = 0;
    }


    /**
     * method to face north
     */
    public void faceNorth() {
        //the robot will keep turning left until it's direction is north
        while (getDirection() != Direction.NORTH) {
            turnLeft();
        }
    }

    /**
     * method to face east
     */
    public void faceEast() {
        //the robot will keep turning left until it's direction is east
        while (getDirection() != Direction.EAST) {
            turnLeft();
        }
    }

    /**
     * method to face south
     */
    public void faceSouth() {
        //the robot will keep turning left until it's direction is south
        while (getDirection() != Direction.SOUTH) {
            turnLeft();
        }
    }

    /**
     * method to face west
     */
    public void faceWest() {
        //the robot will keep turning left until it's direction is west
        while (getDirection() != Direction.WEST) {
            turnLeft();
        }
    }

    /**
     * Method to move north
     */
    public void moveNorth() {
        faceNorth(); //first it faces north
        move(); 
        //increases northMoves, and totalMoves, for future probabilities
        northMoves++;
        totalMoves++;
    }

    /**
     * Method to move east
     */
    public void moveEast() {
        faceEast(); //faces east
        move();
        //increases variables for future proabilties
        eastMoves++;
        totalMoves++;
    }

    /**
     * Method to move south
     */
    public void moveSouth() {
        faceSouth();
        move(); 
        //increases variables for future probabilties
        southMoves++;
        totalMoves++;
    }

    /**
     * Method to move west
     */
    public void moveWest() {
        faceWest(); //faces west first
        move();
        //increases variables for future probabilities
        westMoves++;
        totalMoves++;
    }

    /**
     * Method to pick things up, while also recording the amount
     */
    public void pickAndCount() {
        pickThing();
        thingsPickedUp++;
    }

    //accessor methods (getters), to allow us to access the instance variables from RobotTask
    public int getEastMoves() {
        return eastMoves;
    }

    public int getWestMoves() {
        return westMoves;
    }

    public int getNorthMoves() {
        return northMoves;
    }

    public int getSouthMoves() {
        return southMoves;
    }

    public int getTotalMoves() {
        return totalMoves;
    }

    public int getThingsPickedUp() {
        return thingsPickedUp;
    }



}