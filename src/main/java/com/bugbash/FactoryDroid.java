package com.bugbash;

import java.util.List;

/**
 * Represents a factory droid with movement capabilities.
 *
 * BUGS PRESENT:
 * - State management: State transitions don't validate previous state
 * - Null pointer: moveTo() doesn't check for null target position
 * - Boundary error: Can move outside grid boundaries
 * - Logic error: Path following doesn't handle empty paths correctly
 */
public class FactoryDroid {
    private final String id;
    private Position position;
    private Grid grid;
    private DroidState state;
    private List<Position> currentPath;

    public FactoryDroid(String id, Position startPosition, Grid grid) {
        this.id = id;
        this.position = startPosition;
        this.grid = grid;
        this.state = DroidState.IDLE;
        this.currentPath = null;
    }

    public String getId() {
        return id;
    }

    public Position getPosition() {
        return position;
    }

    public DroidState getState() {
        return state;
    }

    public Grid getGrid() {
        return grid;
    }

    /**
     * BUG: No state transition validation - should only allow certain transitions
     */
    public void setState(DroidState newState) {
        // BUG: Should validate that transitions are valid
        // e.g., can't go from ERROR to MOVING directly
        this.state = newState;
    }

    /**
     * BUG: No null check for targetPosition
     * BUG: Doesn't validate if target is within grid boundaries
     */
    public boolean moveTo(Position targetPosition) {
        // BUG: No null check - will throw NullPointerException
        // BUG: Doesn't check if target is valid on grid before moving

        if (state == DroidState.ERROR) {
            return false;
        }

        // Vacate current position
        grid.vacate(position);

        // BUG: Moving without checking boundaries or obstacles
        position = targetPosition;
        setState(DroidState.MOVING);

        // Try to occupy new position
        boolean occupied = grid.occupy(position);
        if (occupied) {
            setState(DroidState.IDLE);
            return true;
        } else {
            setState(DroidState.BLOCKED);
            return false;
        }
    }

    /**
     * Move to an adjacent position (one step).
     */
    public boolean moveOneStep(Position nextPosition) {
        if (nextPosition == null) {
            setState(DroidState.ERROR);
            return false;
        }

        // Check if positions are adjacent (Manhattan distance of 1)
        if (position.manhattanDistance(nextPosition) != 1) {
            setState(DroidState.ERROR);
            return false;
        }

        return moveTo(nextPosition);
    }

    /**
     * BUG: Doesn't handle empty path correctly
     */
    public boolean followPath(List<Position> path) {
        // BUG: Doesn't check if path is empty before accessing
        if (path == null) {
            setState(DroidState.ERROR);
            return false;
        }

        this.currentPath = path;
        setState(DroidState.MOVING);

        // BUG: What if path is empty? Will cause issues
        for (Position nextPos : path) {
            if (!moveOneStep(nextPos)) {
                setState(DroidState.BLOCKED);
                return false;
            }
        }

        setState(DroidState.IDLE);
        this.currentPath = null;
        return true;
    }

    /**
     * Resets droid from ERROR state.
     */
    public void reset() {
        if (state == DroidState.ERROR) {
            setState(DroidState.IDLE);
            currentPath = null;
        }
    }

    @Override
    public String toString() {
        return "FactoryDroid{id='" + id + "', position=" + position +
               ", state=" + state + "}";
    }
}
