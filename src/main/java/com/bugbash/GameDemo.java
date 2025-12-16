package com.bugbash;

import java.util.List;

/**
 * Demo to show the Factory Droid game in action.
 */
public class GameDemo {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      Factory Droid Game Demo           ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Create a 10x10 grid
        Grid grid = new Grid(10, 10);
        System.out.println("Created a 10x10 grid\n");

        // Add some obstacles
        System.out.println("Adding obstacles...");
        grid.addObstacle(new Position(3, 3));
        grid.addObstacle(new Position(3, 4));
        grid.addObstacle(new Position(3, 5));
        grid.addObstacle(new Position(4, 5));
        grid.addObstacle(new Position(5, 5));
        System.out.println("Obstacles placed at: (3,3), (3,4), (3,5), (4,5), (5,5)\n");

        // Create a droid factory
        DroidFactory factory = new DroidFactory(grid);

        // Create a worker droid
        Position startPos = new Position(0, 0);
        FactoryDroid droid = factory.createWorkerDroid(startPos);
        System.out.println("Created droid: " + droid);

        // Create a pathfinder
        PathFinder pathFinder = new PathFinder(grid);

        // Find a path from start to goal
        Position goal = new Position(7, 7);
        System.out.println("\nFinding path from " + startPos + " to " + goal + "...");

        List<Position> path = pathFinder.findPath(startPos, goal);

        if (path != null) {
            System.out.println("Path found with " + path.size() + " steps:");
            System.out.print("  " + startPos);
            for (Position p : path) {
                System.out.print(" → " + p);
            }
            System.out.println("\n");

            // Visualize the grid
            printGrid(grid, startPos, goal, path);

            // Execute the path
            System.out.println("\nExecuting path...");
            boolean success = droid.followPath(path);

            if (success) {
                System.out.println("✓ Droid successfully reached " + droid.getPosition());
                System.out.println("  Final state: " + droid.getState());
            } else {
                System.out.println("✗ Droid got blocked at " + droid.getPosition());
                System.out.println("  Final state: " + droid.getState());
            }
        } else {
            System.out.println("No path found!");
        }

        // Demo multiple droids
        System.out.println("\n" + "─".repeat(40));
        System.out.println("Creating additional droids...\n");

        FactoryDroid scout = factory.createScoutDroid(new Position(9, 0));
        FactoryDroid builder = factory.createBuilderDroid(new Position(0, 9));

        System.out.println("Scout: " + scout);
        System.out.println("Builder: " + builder);
        System.out.println("\nTotal droids created: " + factory.getDroidCount());

        // Demo distance calculation
        System.out.println("\n" + "─".repeat(40));
        System.out.println("Distance calculations:\n");

        Position p1 = new Position(0, 0);
        Position p2 = new Position(3, 4);
        System.out.println("From " + p1 + " to " + p2 + ":");
        System.out.println("  Manhattan distance: " + p1.manhattanDistance(p2));
        System.out.printf("  Euclidean distance: %.2f%n", p1.euclideanDistance(p2));

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║           Demo Complete!               ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    private static void printGrid(Grid grid, Position start, Position goal, List<Position> path) {
        System.out.println("Grid visualization:");
        System.out.println("  S = Start, G = Goal, # = Obstacle, · = Path, . = Empty\n");

        for (int y = grid.getHeight() - 1; y >= 0; y--) {
            System.out.print("  ");
            for (int x = 0; x < grid.getWidth(); x++) {
                Position pos = new Position(x, y);
                if (pos.equals(start)) {
                    System.out.print("S ");
                } else if (pos.equals(goal)) {
                    System.out.print("G ");
                } else if (grid.isObstacle(pos)) {
                    System.out.print("# ");
                } else if (path.contains(pos)) {
                    System.out.print("· ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}

