package utilities;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
/**
 * 
 * An utility class that provides some useful methods.
 *
 */
public final class Utility {

    private Utility() {

    }
    /**
     * Return a random collection's element.
     * @param collection the collection by which get the element
     * @param <X> the type of collection's elements
     * @return a collection's random element
     */
    public static <X> X getRandom(final Collection<X> collection) {
        final List<X> list = new LinkedList<>(collection);
        Collections.shuffle(list);
        return list.get(0);
    }
}
