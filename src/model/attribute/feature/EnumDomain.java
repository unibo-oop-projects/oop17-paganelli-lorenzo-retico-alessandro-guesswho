package model.attribute.feature;

import java.util.*;

/*
 * This interface allows Enumerations to implement Domain interface by implementing it.
 * It's made not to repeat code, if a Class that is not enum implements it some errors will occur.
 */
interface EnumDomain extends Domain<Enum<?>> {

    default String getName() {
        return getClass().getSimpleName().toLowerCase(Locale.ITALIAN);
    }

    @SuppressWarnings("unchecked")
    default Class<Enum<?>> getType() {
        return (Class<Enum<?>>) getClass();
    }

    default Enum<?> apply(final String string) {
        return Arrays.stream((Enum<?>[]) this.getClass().getEnumConstants())
                .filter(element -> element.toString().toLowerCase(Locale.ITALIAN).equals(string))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("The string does not match any feature: " +  string));
    }

}
