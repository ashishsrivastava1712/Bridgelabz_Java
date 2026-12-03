/*
 * Program     : Custom Method-Level Annotation
 * Description : Defines a custom method annotation to audit method executions and
 *               uses reflection to discover and invoke annotated methods dynamically.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Custom annotation targeting individual methods and retained at runtime
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface AuditCall {
    String label() default "Operation";
}

// Service class containing both audited and regular methods
class PaymentProcessor {

    // Annotated method that will be detected and logged by the reflection runner
    @AuditCall(label = "Validate Invoice")
    public void validateInvoice() {
        System.out.println("  -> Checking invoice line items and tax totals.");
    }

    // Annotated method with a distinct audit label
    @AuditCall(label = "Settle Payment")
    public void settlePayment() {
        System.out.println("  -> Transferring settlement amount to merchant account.");
    }

    // Unannotated helper method that the reflection runner skips
    public void internalCleanup() {
        System.out.println("  -> Performing routine internal cleanup.");
    }
}

public class CustomMethodAnnotation {

    public static void main(String[] args) throws Exception {
        // Create an instance of the service whose methods will be scanned
        PaymentProcessor processor = new PaymentProcessor();

        // Retrieve all methods declared directly in PaymentProcessor
        Method[] declaredMethods = PaymentProcessor.class.getDeclaredMethods();

        System.out.println("Scanning methods marked with @AuditCall:");

        // Iterate over each declared method and invoke only those with @AuditCall
        for (Method currentMethod : declaredMethods) {
            if (currentMethod.isAnnotationPresent(AuditCall.class)) {
                AuditCall auditInfo = currentMethod.getAnnotation(AuditCall.class);

                // Print the audit label before dynamically executing the method
                System.out.println("[AUDIT] Label: " + auditInfo.label()
                        + " | Method: " + currentMethod.getName() + "()");
                currentMethod.invoke(processor);
            }
        }
    }
}
