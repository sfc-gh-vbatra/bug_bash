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
     * BUG: No null check for grid
     */
    public PathFinder(Grid grid) {
        // BUG: Should check if grid is null
        this.grid = grid;
    }

    /**
     * BUG: Heuristic uses wrong calculation (should use Manhattan distance)
     */
    private int heuristic(Position a, Position b) {
        // BUG: Using Euclidean instead of Manhattan for grid-based movement
        // Also rounding can cause issues
        return (int) a.euclideanDistance(b);
    }

    /**
     * Finds a path from start to goal using A* algorithm.
     *
     * BUG: Doesn't validate start/goal positions
     * BUG: Doesn't clear state from previous searches
     */
    public List<Position> findPath(Position start, Position goal) {
        // BUG: No validation that start and goal are valid positions on grid
        // BUG: No null checks for start or goal

        if (start.equals(goal)) {
            return new ArrayList<>(); // Already at goal
        }

        // BUG: Not clearing previous state - cameFrom and gScore still have old data
        // Should do: cameFrom.clear(); gScore.clear();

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
