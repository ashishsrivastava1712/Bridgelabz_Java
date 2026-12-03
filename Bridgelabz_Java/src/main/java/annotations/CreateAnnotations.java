/*
 * Program     : Create Annotations
 * Description : Implements Create Annotations as part of Annotations practice exercises.
 *               The program processes array/collection elements and displays the formatted output.
 * Author      : Ashish Srivastava
 * Date        : 26/10/2026
 */
package java_annotationsandthirdpartylibrary;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Inherited // @Inherited applies to class annotations, so it has no effect with METHOD only.

@interface MethodInfo {
    String author() default "Ashish";
    String date();
    int revision() default 1;
    String comments() default "";
}

// Defines CreateAnnotations class logic and operations
public class CreateAnnotations {

    @MethodInfo(date = "October 31, 2026", comments = "A small annotation example")
    public void sayHello() {
        System.out.println("Hello");
    }

    // Entry point of the program
    public static void main(String[] args) {
        CreateAnnotations example = new CreateAnnotations();
        example.sayHello();
    }
}
