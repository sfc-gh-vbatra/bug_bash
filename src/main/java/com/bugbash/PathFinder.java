package com.bugbash;

import java.util.*;

/**
 * A* pathfinding algorithm implementation.
 *
 * BUGS PRESENT:
 * - Logic error: Heuristic function miscalculates cost
 * - Boundary error: Doesn't check if start/end positions are valid
 * - State management: Doesn't clear previous search state between calls
 * - Null pointer: No null check for grid parameter
 */
public class PathFinder {
    private Grid grid;
    // BUG: Not cleared between calls - causes state pollution
    private Map<Position, Position> cameFrom = new HashMap<>();
    private Map<Position, Integer> gScore = new HashMap<>();

    /**
     * Creates a PathFinder for the given grid.
     */
    public PathFinder(Grid grid) {
        this.grid = grid;
    }

    /**
     * Heuristic function using Manhattan distance.
     */
    private int heuristic(Position a, Position b) {
        return a.manhattanDistance(b);
    }

    /**
     * Finds a path from start to goal using A* algorithm.
     */
    public List<Position> findPath(Position start, Position goal) {
        // Validate inputs - throws NPE if null (expected behavior per tests)
        if (start == null || goal == null) {
            throw new NullPointerException("Start and goal positions cannot be null");
        }
        if (!grid.isValidPosition(start) || !grid.isValidPosition(goal)) {
            return null;
        }

        if (start.equals(goal)) {
            return new ArrayList<>(); // Already at goal
        }

        // Clear state from previous searches
        cameFrom.clear();
        gScore.clear();

        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(n -> n.fScore));
        Set<Position> closedSet = new HashSet<>();

        gScore.put(start, 0);
        int fScore = heuristic(start, goal);
        openSet.add(new Node(start, fScore));

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.position.equals(goal)) {
                return reconstructPath(current.position);
            }

            if (closedSet.contains(current.position)) {
                continue;
            }

            closedSet.add(current.position);

            for (Position neighbor : grid.getNeighbors(current.position)) {
                if (closedSet.contains(neighbor) || !grid.isWalkable(neighbor)) {
                    continue;
                }

                int tentativeGScore = gScore.getOrDefault(current.position, Integer.MAX_VALUE) + 1;

                if (tentativeGScore < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    cameFrom.put(neighbor, current.position);
                    gScore.put(neighbor, tentativeGScore);
                    int neighborFScore = tentativeGScore + heuristic(neighbor, goal);
                    openSet.add(new Node(neighbor, neighborFScore));
                }
            }
        }

        return null; // No path found
    }

    private List<Position> reconstructPath(Position current) {
        List<Position> path = new ArrayList<>();
        while (cameFrom.containsKey(current)) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    /**
     * Helper class for A* algorithm nodes.
     */
    private static class Node {
        Position position;
        int fScore;

        Node(Position position, int fScore) {
            this.position = position;
            this.fScore = fScore;
        }
    }
}
