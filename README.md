# Robot Movement Statistics

## Description

This project uses the Becker Robots library to control a robot navigating through a maze while collecting objects placed throughout the world. As the robot moves through the maze, it records statistics about its movement, including how many times it travels in each direction and how often it collects objects.

After completing the maze, the program calculates and displays the probability of moving in each direction and the probability of picking up an object at an intersection.

## Files

* **RobotMain.java** – Starts the program and runs the robot task.
* **RobotTask.java** – Creates the maze world, initializes the robot, controls its path through the maze, and outputs the final movement statistics.
* **StatsBot.java** – Custom robot class that extends the Becker Robots functionality by adding movement tracking, object collection counting, and directional movement methods.
* **maze.txt** – The Becker world file containing the maze layout and objects the robot must collect.
* **becker.jar** – The Becker Robots library required to run the project.

## Object-Oriented Design

The project uses **inheritance** by extending the Becker Robots `RobotSE` class to create a custom `StatsBot` class. This allows the robot to reuse existing robot functionality while adding new features such as tracking movement statistics and counting collected objects.

The project also demonstrates **encapsulation** by storing movement counters as private instance variables and accessing them through getter methods.

## Algorithm

1. Load the maze world.
2. Create a `StatsBot` robot at the starting location.
3. Navigate through the maze using custom directional movement methods.
4. Collect objects throughout the maze while recording the number collected.
5. Track the number of north, south, east, and west movements.
6. Calculate movement and collection probabilities using the collected statistics.
7. Output the final statistics to the console.

## Requirements

* Java
* **becker.jar** (Becker Robots library)
