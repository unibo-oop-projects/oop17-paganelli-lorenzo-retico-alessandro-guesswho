package model;

/**
 * 
 */
public interface CharacterBuilder {

    /**
     * @param name .
     */
    void setName(String name);

    /**
     * @param attribute .
     */
    void add(Attribute attribute);

    /**
     * @return .
     */
    Character build();

}
