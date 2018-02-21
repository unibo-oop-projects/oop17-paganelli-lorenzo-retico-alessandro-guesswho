package Model;

import java.util.*;

public enum Trait {
    
    HAIRS(Feature.Color.class, Feature.Length.class, Feature.HairStyle.class),
    BEARD("a",Feature.Color.class),
    MOUSTACHE(),
    HAT("a"),
    GLASSES(),
    GENDER(Feature.Gender.class);
    
    private final Set<Class<?>> features;
    private String article = "";
    
    private Trait(Class<?>... features) {
        this.features = new HashSet<>(Arrays.asList(features));
    }
    
    private Trait(String article, Class<?>... features) {
        this(features);
        this.article = article;
    }
    
    public Set<Class<?>> getPossibleFeatures() {
        return Collections.unmodifiableSet(features);
    }
    
    public String article() {
        return this.article;
    }
    
    public String toString() {
        return super.toString().toLowerCase();
    }
    
    public static class Feature {
        
        public enum HairStyle {
            CURLY, STRAIGHT;
        }
        
        public enum Length {
            SHORT, LONG;
        }
        
        public enum Color {
            BLACK, WHITE, BROWN, BLONDE, GREEN;
        }
        
        public enum Gender {
            MALE, FEMALE;
        }
        
    }

}
