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
     */
    public FactoryDroid createDroid(String type, Position startPosition) {
        if (type == null) {
            return null;
        }

        String droidId = type + "-" + (++droidCounter);

        FactoryDroid droid;
        switch (type.toUpperCase()) {
            case "WORKER":
                droid = new FactoryDroid(droidId, startPosition, grid);
                break;
            case "SCOUT":
                droid = new FactoryDroid(droidId, startPosition, grid);
                break;
            case "BUILDER":
                droid = new FactoryDroid(droidId, startPosition, grid);
                break;
            default:
                return null;
        }

        // Occupy starting position on grid
        if (startPosition != null) {
            grid.occupy(startPosition);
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
