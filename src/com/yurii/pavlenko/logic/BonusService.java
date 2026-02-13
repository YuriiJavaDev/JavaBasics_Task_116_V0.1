package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.format.ResultFormatter;

/**
 * BonusService: Handles bonus logic and reference testing.
 */
public class BonusService {
    /**
     * Orchestrates the swap attempt and sends results to formatting.
     */
    public static void executeSwapAttempt(int[] currentBonuses) {
        // Attempt to swap the entire list
        tryToSwapBonusList(currentBonuses);

        // Pass the (unchanged) original array to the formatting layer
        ResultFormatter.showBonusStatus(currentBonuses);
    }

    /**
     * Attempts to replace the input array with a new one.
     * Logic Note: This fails because the local reference is reassigned,
     * but the original reference in DataInitializer remains unchanged.
     * @param playerCurrentBonuses The local copy of the array reference.
     */
    public static void tryToSwapBonusList(int[] playerCurrentBonuses) {
        // This only affects the local variable within this method's scope
        playerCurrentBonuses = new int[]{10, 20, 30};
    }
}