/*
 * Program     : Built-In Java Annotations Demonstration
 * Description : Demonstrates standard Java built-in annotations including @Override,
 *               @Deprecated, and @SuppressWarnings on a simple hierarchy and raw list.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.util.ArrayList;
import java.util.List;

// Base vehicle class providing a default status description
class BaseVehicle {

    // Returns a generic description for a vehicle
    public String describe() {
        return "Generic motorized vehicle";
    }
}

public class BuiltInAnnotationsDemo extends BaseVehicle {

    // Ensures this method accurately overrides the superclass describe() method
    @Override
    public String describe() {
        return "Electric sedan with smart telemetry";
    }

    // Marks an older API method that callers should avoid in favor of newer methods
    @Deprecated
    public void legacyStartupSequence() {
        System.out.println("Running legacy startup check (deprecated).");
    }

    // Recommended replacement for the deprecated startup sequence
    public void modernStartupSequence() {
        System.out.println("Running modern diagnostic startup check.");
    }

    // Silences unchecked compiler warnings when interacting with raw generic collections
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public void demonstrateRawCollection() {
        // Using a raw ArrayList deliberately to trigger unchecked operations
        List rawNames = new ArrayList();
        rawNames.add("Ashish");
        rawNames.add("Priya");
        System.out.println("Raw list entries: " + rawNames);
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        // Instantiate the demo class and exercise overridden and annotated methods
        BuiltInAnnotationsDemo demo = new BuiltInAnnotationsDemo();

        // Invoke overridden method
        System.out.println("Vehicle info: " + demo.describe());

        // Invoke deprecated method alongside its modern replacement
        demo.legacyStartupSequence();
        demo.modernStartupSequence();

        // Invoke method guarded by @SuppressWarnings
        demo.demonstrateRawCollection();
    }
}
