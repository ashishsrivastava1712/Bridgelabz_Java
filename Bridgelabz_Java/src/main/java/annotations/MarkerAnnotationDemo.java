/*
 * Program     : Marker Annotation Demonstration
 * Description : Defines a parameterless marker annotation to flag priority tasks
 *               and uses reflection at runtime to identify and run flagged methods.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Marker annotation with no members used solely to tag eligible methods
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface PriorityTask {
}

// Job runner class containing a mix of tagged and untagged maintenance steps
class MaintenanceRunner {

    // Marked as a priority task to be executed by the reflection dispatcher
    @PriorityTask
    public void backupDatabase() {
        System.out.println("Executing priority task: Database snapshot backed up.");
    }

    // Marked as a priority task for immediate security audit
    @PriorityTask
    public void verifyCertificates() {
        System.out.println("Executing priority task: TLS certificates verified.");
    }

    // Unmarked regular method that will be ignored by the priority dispatcher
    public void archiveOldLogs() {
        System.out.println("Executing routine task: Old logs archived.");
    }
}

public class MarkerAnnotationDemo {

    public static void main(String[] args) throws Exception {
        // Instantiate the target runner object
        MaintenanceRunner runner = new MaintenanceRunner();

        // Inspect every method declared in MaintenanceRunner
        Method[] methods = MaintenanceRunner.class.getDeclaredMethods();

        System.out.println("Discovering @PriorityTask methods via reflection:");

        // Execute only methods tagged with the @PriorityTask marker annotation
        for (Method candidate : methods) {
            if (candidate.isAnnotationPresent(PriorityTask.class)) {
                System.out.println(" -> Triggering: " + candidate.getName() + "()");
                candidate.invoke(runner);
            } else {
                System.out.println(" -> Skipping unmarked method: " + candidate.getName() + "()");
            }
        }
    }
}
