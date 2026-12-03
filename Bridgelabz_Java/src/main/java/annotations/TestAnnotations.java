/*
 * Program     : Test Annotations
 * Description : Implements Test Annotations as part of Annotations practice exercises.
 *               The program processes array/collection elements, applies iterative logic to compute the required result and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

// Defines TestAnnotations class logic and operations
public class TestAnnotations {

    @Override
    @MethodInfo(author = "Ashish, date = "October 31, 2026",
            revision = 1, comments = "Overrides Object.toString()")
    // Performs to string logic
    public String toString() {
        return "This method has MethodInfo metadata.";
    }

    @Deprecated
    @MethodInfo(date = "October 31, 2026", comments = "Use a newer method instead")
    public void oldMethod() {
        System.out.println("This is an old method.");
    }

    // Entry point of the program
    public static void main(String[] args) {
        Method[] methods = TestAnnotations.class.getDeclaredMethods();

        // Iterate through elements to execute core computation
        for (Method method : methods) {
            // Validate condition and branch execution accordingly
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo info = method.getAnnotation(MethodInfo.class);

                System.out.println("Method: " + method.getName());
                System.out.println("Author: " + info.author());
                System.out.println("Date: " + info.date());
                System.out.println("Revision: " + info.revision());
                System.out.println("Comments: " + info.comments());

                // Iterate through elements to execute core computation
                for (Annotation annotation : method.getDeclaredAnnotations()) {
                    System.out.println("Annotation: " + annotation);
                }
                System.out.println();
            }
        }
    }
}
