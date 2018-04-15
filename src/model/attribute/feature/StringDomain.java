package model.attribute.feature;

class StringDomain implements Domain<String> {

    public Class<?> getType() {
        return String.class;
    }

    @Override
    public String from(final String string) {
        return string;
    }

    public static StringDomain getInstance() {
        return new StringDomain();
    }

}
