/*
 * Program     : Custom Class-Level Annotation
 * Description : Defines a custom runtime-retained class annotation storing module
 *               metadata and inspects its attributes using Java Reflection.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Custom annotation applicable exclusively to types (classes, interfaces, enums)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ModuleMetadata {
    String maintainer();
    String releaseVersion() default "1.0";
    String summary() default "No summary provided";
}

// Apply the custom metadata annotation to a sample inventory module class
@ModuleMetadata(
    maintainer = "Ashish Srivastava",
    releaseVersion = "2.4",
    summary = "Manages warehouse stock records and reorder alerts"
)
class InventoryModule {

    // Sample business method inside the annotated class
    public void displayStatus() {
        System.out.println("InventoryModule is active and healthy.");
    }
}

public class CustomClassAnnotation {

    // Inspects a given class for @ModuleMetadata and prints its attributes
    private static void inspectModule(Class<?> targetType) {
        // Verify whether the annotation is attached to the target class
        if (targetType.isAnnotationPresent(ModuleMetadata.class)) {
            ModuleMetadata meta = targetType.getAnnotation(ModuleMetadata.class);

            // Display all annotation element values retrieved via reflection
            System.out.println("Inspected Class : " + targetType.getSimpleName());
            System.out.println("Maintainer      : " + meta.maintainer());
            System.out.println("Release Version : " + meta.releaseVersion());
            System.out.println("Summary         : " + meta.summary());
        } else {
            System.out.println(targetType.getSimpleName() + " has no @ModuleMetadata annotation.");
        }
    }

    public static void main(String[] args) {
        // Inspect the annotated InventoryModule class at runtime
        inspectModule(InventoryModule.class);

        // Execute a regular method on the annotated class
        InventoryModule module = new InventoryModule();
        module.displayStatus();
    }
}
