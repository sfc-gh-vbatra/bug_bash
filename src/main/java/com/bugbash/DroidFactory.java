package com.bugbash;

/**
 * Factory class for creating factory droids.
 *
 * BUGS PRESENT:
 * - Null pointer: Returns null for unknown types instead of throwing exception
 * - State management: Doesn't initialize droids with proper starting state
 */
public class DroidFactory {
    private Grid grid;
    private int droidCounter = 0;

    public DroidFactory(Grid grid) {
        this.grid = grid;
    }

    /**
     * Creates a droid of the specified type.
     *
     * BUG: Returns null for unknown types instead of throwing exception
     * BUG: Doesn't properly validate or occupy starting position
     */
    public FactoryDroid createDroid(String type, Position startPosition) {
        String droidId = type + "-" + (++droidCounter);

        // BUG: Returns null instead of throwing exception for unknown types
        // This can cause NullPointerException in calling code
        if (type == null) {
            return null;
        }

        FactoryDroid droid;
        switch (type.toUpperCase()) {
            case "WORKER":
                droid = new FactoryDroid(droidId, startPosition, grid);
                // BUG: Not occupying the starting position on the grid
                break;
            case "SCOUT":
                droid = new FactoryDroid(droidId, startPosition, grid);
                // BUG: Scout should maybe start in MOVING state but starts IDLE
                break;
            case "BUILDER":
                droid = new FactoryDroid(droidId, startPosition, grid);
                break;
            default:
                // BUG: Returns null instead of throwing IllegalArgumentException
                return null;
        }

        return droid;
    }

    /**
     * Creates a worker droid (convenience method).
     */
    public FactoryDroid createWorkerDroid(Position startPosition) {
        return createDroid("WORKER", startPosition);
    }

    /**
     * Creates a scout droid (convenience method).
     */
    public FactoryDroid createScoutDroid(Position startPosition) {
        return createDroid("SCOUT", startPosition);
    }

    /**
     * Creates a builder droid (convenience method).
     */
    public FactoryDroid createBuilderDroid(Position startPosition) {
        return createDroid("BUILDER", startPosition);
    }

    /**
     * Gets the total number of droids created by this factory.
     */
    public int getDroidCount() {
        return droidCounter;
    }
}
