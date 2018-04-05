package utilities;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * 
 * An utility class that provides some useful methods.
 *
 */
public final class Utilities {

    private Utilities() {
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

    /**
     * Checks if a variable number of objects are null, in that case an IllegalArgumentException will be thrown.
     * @throws IllegalArgumentException
     *              with NULL_ARGUMENT message
     * @param objects
     *              the objects to check
     */
    public static void requireNonNull(final Object...objects) {
        if (Arrays.stream(objects).anyMatch(obj -> Utilities.isNull(obj))) {
            throw new IllegalArgumentException(Messages.NULL_ARGUMENT);
        }
    }

    /**
     * Checks if an object is null or, in case it is a Collection or an Array, contains null elements.
     * Note that if you are using your own made collection class, this won't work.
     * @param obj
     *              the object to check
     * @return a boolean
     *              true if the object is or contains null element, false otherwise
     */
    public static boolean isNull(final Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj.getClass().isArray()) {
            return Arrays.stream((Object[]) obj).anyMatch(elem -> Utilities.isNull(elem));
        }
        if (obj.getClass().isAssignableFrom(Collections.class)) {
            return ((Collection<?>) obj).stream().anyMatch(elem -> Utilities.isNull(elem));
        }
        return false;
    }

    /**
     * Allows to get the screen dimension.
     * @return the screen dimension
     */
    public static Dimension getScreenDimension() {
        return Toolkit.getDefaultToolkit().getScreenSize();
    }

    /**
     * Allows to calculate center position of a component relative to another.
     * @param parentPosition the position of the parent component
     * @param parentDimension the dimension of the parent component
     * @param childrenDimension the dimension of the children component
     * @return the position of the top-left corner point in order to have the children in the center of the parent
     */
    public static Point centerPositionRelativeTo(final Point parentPosition, final Dimension parentDimension, final Dimension childrenDimension) {
        final Point newPoint = new Point(parentPosition);
        newPoint.translate((parentDimension.width - childrenDimension.width) / 2, (parentDimension.height - childrenDimension.height) / 2);
        return newPoint;
    }

}
