package model;

import java.util.*;
import utilities.Utilities;

/*
 * The presence of this Builder is due to the fact that this pattern (single X value, Set of Y values) appears 
 * quite often in the model.
 */
/**
 * Abstract Builder for generic objects of type Z. 
 * This builder is meant for objects with two fields:
 * @param <X> a single value from X type
 * @param <Y> a Set of Y values
 * @param <Z> the type of the object that will be built
 * It implements all the basic operations, can be obtained by implementing the build method.
 */
public abstract class AbstractBuilder<X, Y, Z> {

    private X x;
    private final Set<Y> ys = new HashSet<>();
    private boolean hasBuilt;

    /**
     * Getter method.
     * @return the single X value
     */
    public X getX() {
        return x;
    }

    /**
     * Getter Method.
     * @return the Set of Y values
     */
    public Set<Y> getYs() {
        return Collections.unmodifiableSet(ys);
    }

    /**
     * Allows to set X value.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @throws IllegalStateException 
     *              in case it has already been built
     * @param x the new value
     * @return the Builder
     */
    public AbstractBuilder<X, Y, Z> setX(final X x) {
        Utilities.requireNonNull(x);
        this.check();
        this.x = x;
        return this;
    }

    /**
     * Allows to add a new value to the Ys Set.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @throws IllegalStateException 
     *              in case it has already been built
     * @param y the new value
     * @return builder
     */
    public AbstractBuilder<X, Y, Z> addY(final Y y) {
        Utilities.requireNonNull(y);
        this.check();
        ys.add(y);
        return this;
    }

    /**
     * Allows to add multiple values to the Ys Set.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @throws IllegalStateException 
     *              in case it has already been built
     * @param ys the new values
     * @return the Builder
     */
    public AbstractBuilder<X, Y, Z> addAllY(final Collection<Y> ys) {
        Utilities.requireNonNull(ys);
        ys.stream().forEach(this::addY);
        return this;
    }

    /**
     * Allows to add multiple values to the Ys Set.
     * @throws IllegalArgumentException 
     *              in case of null argument
     * @throws IllegalStateException 
     *              in case it has already been built
     * @param ys the new values
     * @return the Builder
     */
    public AbstractBuilder<X, Y, Z> addAllY(@SuppressWarnings("unchecked") final Y...ys) {
        return this.addAllY(Arrays.asList(ys));
    }

    /**
     * Allows to build, it can be called just once.
     * @throws IllegalStateException 
     *              in case it has already been built or
     *              in case fields have not been set
     * @return the Z Object.
     */
    public Z build() {
        this.check();
        if (getX() == null || getYs().isEmpty()) {
            throw new IllegalStateException("Fields have not been set");
        }
        hasBuilt = true;
        return this.buildZ();
    }

    /**
     * Allows to build the final object.
     * @return the object
     */
    protected abstract Z buildZ();

    private void check() {
        if (hasBuilt) {
            throw new IllegalStateException("Has already been built");
        }
    }

}
