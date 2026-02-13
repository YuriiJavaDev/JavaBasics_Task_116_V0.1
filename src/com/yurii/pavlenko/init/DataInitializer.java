package com.yurii.pavlenko.init;

import com.yurii.pavlenko.logic.BonusService;

/**
 * DataInitializer: Provides the initial set of player bonuses.
 */
public class DataInitializer {
    public static void initBonusSwapTest() {
        // Initial set of player bonuses
        int[] myBonusCollection = {1, 2, 3};

        // Pass the reference to the logic layer
        BonusService.executeSwapAttempt(myBonusCollection);
    }
}