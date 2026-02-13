# Bonus List Swap Experiment (JavaBasics_Task_116_V0.1)

## 📖 Description
This project explores Java's memory model, specifically focusing on how object references are passed to methods. It demonstrates that while method calls can modify the internal state of an object (like an array's elements), reassigning the reference itself inside the method has no effect on the original caller's reference.

## 📋 Requirements Compliance
**Demonstrate the limitations of reference reassignment in Java.**

**Requirements:**
- Application entry: `BonusApp`.
- Initial data: `myBonusCollection = {1, 2, 3}` provided by `DataInitializer`.
- Logic: `tryToSwapBonusList` attempts to reassign the array to `new int[]{10, 20, 30}`.
- Formatting: `ResultFormatter` verifies the first element of the original array.
- Expected Output: The first bonus must remain `1`.

## 🚀 Architectural Stack
- **Scope Analysis**: Isolating the difference between local variable scope and heap-object modification.
- **Unidirectional Flow**: `Init` -> `Logic` -> `Format` -> `Print`.

## 🏗️ Implementation Details
- **Reference Reassignment**: The `BonusService` reassigns its local parameter. Because Java passes the *value* of the reference, the original variable in `DataInitializer` continues to point to the original memory address.
- **Verification**: The system proves that the original array `{1, 2, 3}` was never replaced.

## 📋 Expected result
```text
First bonus in collection: 1
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │    └── BonusApp.java          # App Trigger
                    ├── init/
                    │    └── DataInitializer.java   # Data Provider
                    ├── logic/
                    │    └── BonusService.java      # Swap Logic (Failing)
                    ├── format/
                    │    └── ResultFormatter.java   # Result Checker
                    └── print/
                         └── ConsolePrinter.java    # Output

Code
```java
package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.format.ResultFormatter;

public class BonusService {

    public static void executeSwapAttempt(int[] currentBonuses) {
        tryToSwapBonusList(currentBonuses);
        ResultFormatter.showBonusStatus(currentBonuses);
    }

    public static void tryToSwapBonusList(int[] playerCurrentBonuses) {
        playerCurrentBonuses = new int[]{10, 20, 30};
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
