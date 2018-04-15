package model.attribute.feature;

class StringDomain implements Domain<String> {

    @Override
    public Class<String> getType() {
        return String.class;
    }

    @Override
    public String apply(final String string) {
        return string;
    }

    public static StringDomain getInstance() {
        return new StringDomain();
    }

}
