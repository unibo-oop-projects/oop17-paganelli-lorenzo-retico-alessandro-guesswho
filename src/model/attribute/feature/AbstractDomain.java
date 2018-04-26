package model.attribute.feature;

import java.util.Objects;

/*
 * Abstract Domain, also defines equals and hash code.
 */
abstract class AbstractDomain<T> implements Domain<T> {

    @Override
    public String getName() {
        return "value";
    }

    @Override
    public abstract Class<T> getType();

    @Override
    public abstract T apply(String t);

    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Domain<?> ? ((Domain<?>) obj).getClass().equals(this.getClass()) : false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getClass());
    }

}
