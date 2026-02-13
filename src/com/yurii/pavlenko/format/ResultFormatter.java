package com.yurii.pavlenko.format;

import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * ResultFormatter: Responsible for outputting the verification report.
 */
public class ResultFormatter {
    public static void showBonusStatus(int[] bonuses) {
        // Formatting Layer: Retrieve the first element to check for changes
        int firstBonus = bonuses[0];
        String report = "First bonus in collection: " + firstBonus;

        // Final delivery
        ConsolePrinter.print(report);
    }
}