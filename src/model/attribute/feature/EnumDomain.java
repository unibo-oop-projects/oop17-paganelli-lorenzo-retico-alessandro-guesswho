package model.attribute.feature;

import java.util.*;

interface EnumDomain extends Domain<Enum<?>> {

    default String getName() {
        return getClass().getSimpleName().toLowerCase(Locale.ITALIAN);
    }

    default Class<?> getType() {
        return getClass();
    }

    default Enum<?> from(final String string) {
        return Arrays.stream((Enum<?>[]) this.getClass().getEnumConstants())
                .filter(element -> element.toString().toLowerCase(Locale.ITALIAN).equals(string))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("The string does not match any feature: " +  string));
    }

}
