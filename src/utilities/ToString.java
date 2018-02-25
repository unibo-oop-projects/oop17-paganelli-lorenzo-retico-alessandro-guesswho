package utilities;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * ToString Annotation.
 * Can be used to set correct articles to the different Traits, the article will be used to compose questions about
 * the Trait.
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ToString {
    /**
     * @return a String representing the article
     */
    String article() default "";
}
