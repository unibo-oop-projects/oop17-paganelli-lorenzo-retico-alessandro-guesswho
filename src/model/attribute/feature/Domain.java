package model.attribute.feature;


/**
 * .
 * @param <X> .
 */
public interface Domain<X> {

    /**
     * 
     * @return .
     */
    default String getName() {
        return "value";
    }

    /**
     * 
     * @return .
     */
    Class<?> getType();

    /**
     * 
     * @param string .
     * @return .
     */
    X from(String string);

}
