/*
 * Program     : Type Annotation Demonstration
 * Description : Declares a custom type-use annotation (@NotBlank) targeting
 *               ElementType.TYPE_USE and applies it on variables, parameters, and generics.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

// Type-use annotation usable wherever a type reference appears in Java code
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE_USE)
@interface NotBlank {
}

public class TypeAnnotationDemo {

    // Applies @NotBlank to both the method parameter type and return type
    private static @NotBlank String formatGreeting(@NotBlank String fullName) {
        // Guard defensively at runtime in addition to static type documentation
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        return "Welcome aboard, " + fullName.trim() + "!";
    }

    public static void main(String[] args) {
        // Annotate a local variable type with @NotBlank
        @NotBlank String memberName = "Priya Sharma";
        System.out.println(formatGreeting(memberName));

        // Annotate a generic type argument inside a parameterized List
        List<@NotBlank String> teamMembers = new ArrayList<>();
        teamMembers.add("Ashish");
        teamMembers.add("Kabir");
        teamMembers.add("Ananya");

        // Display each non-blank team member stored in the annotated list
        System.out.println("Registered team members:");
        for (@NotBlank String person : teamMembers) {
            System.out.println(" - " + person);
        }
    }
}
