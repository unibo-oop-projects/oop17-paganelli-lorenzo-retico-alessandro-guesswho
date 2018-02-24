package model;

/**
 * Modeling interface for Character Builder.
 */
public interface CharacterBuilder {

    /**
     * Allows to set Character's name.
     * @param name
     *          the name to be set
     * @return
     *          the updated Character Builder
     */
    CharacterBuilder setName(String name);

    /**
     * Allows to add an Attribute.
     * @param attribute to add
     * @return 
     *          the updated Character Builder
     */
    CharacterBuilder add(Attribute attribute);

    /**
     * Allows to add multiple Attributes.
     * @param attributes to add
     * @return 
     *          the updated Character Builder
     */
    CharacterBuilder addAll(Attribute...attributes);

    /**
     * Allows to build the Character, it can be called just once.
     * @return
     *          the Character
     */
    Character build();

}
