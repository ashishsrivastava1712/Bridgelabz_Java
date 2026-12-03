/*
 * Program     : Repeatable Annotation Demonstration
 * Description : Defines a @Repeatable annotation backed by a container annotation,
 *               applies multiple permission tags to a class, and reads them reflectively.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Container annotation required to hold repeated @AccessGrant declarations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface AccessGrants {
    AccessGrant[] value();
}

// Repeatable annotation allowing multiple role permissions on the same target
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(AccessGrants.class)
@interface AccessGrant {
    String scope();
}

// Apply the @AccessGrant annotation multiple times to a single account controller
@AccessGrant(scope = "READ_REPORTS")
@AccessGrant(scope = "APPROVE_EXPENSES")
@AccessGrant(scope = "MANAGE_USERS")
class PortalAccount {

    // Simple display method representing an account action
    public void showOwner() {
        System.out.println("Account owner: Neha Verma");
    }
}

public class RepeatableAnnotationDemo {

    // Retrieves and prints all repeated @AccessGrant annotations on a class
    private static void printGrants(Class<?> targetClass) {
        // getAnnotationsByType automatically unwraps the container annotation
        AccessGrant[] grants = targetClass.getAnnotationsByType(AccessGrant.class);

        System.out.println("Assigned permissions for " + targetClass.getSimpleName() + ":");

        // Print each permission scope discovered via reflection
        for (int i = 0; i < grants.length; i++) {
            System.out.println("  " + (i + 1) + ". " + grants[i].scope());
        }
    }

    public static void main(String[] args) {
        // Inspect the PortalAccount class for all repeated annotations
        printGrants(PortalAccount.class);

        // Invoke a regular instance method on PortalAccount
        PortalAccount account = new PortalAccount();
        account.showOwner();
    }
}
