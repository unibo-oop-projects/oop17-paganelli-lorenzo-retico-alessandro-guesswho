package model.character;

import java.util.Collection;

import model.attribute.Attribute;

/**
 * Modeling interface for Character Builder.
 * Note that there is no way to build a Character with no Attributes, in that case an
 * IllegalArgumentException will be thrown.
 */
public interface CharacterBuilder {

    /**
     * Allows to set Character's name.
     * @throws IllegalStateException 
     *              in case Character has already been built
     *         IllegalArgumentException 
     *              in case of null argument
     * @param name 
     *              to be set
     * @return the updated Character Builder
     */
    CharacterBuilder setName(String name);

    /**
     * Allows to add an Attribute.
     * @throws  IllegalStateException 
     *              in case Character has already been built
     *          IllegalArgumentException 
     *              in case of null argument or
     *              in case you are adding an attribute which describes a Trait you already described
     * @param attribute 
     *              to add
     * @return the updated Character Builder
     */
    CharacterBuilder add(Attribute attribute);

    /**
     * Allows to add multiple Attributes.
     * @throws  IllegalStateException 
     *              in case Character has already been built
     *          IllegalArgumentException 
     *              in case of null argument or
     *              in case you are adding an attribute which describes a Trait you already described
     * @param attributes 
     *              to add
     * @return the updated Character Builder
     */
    CharacterBuilder addAll(Attribute...attributes);

    /**
     * Allows to add multiple Attributes.
     * @throws  IllegalStateException 
     *              in case Character has already been built
     *          IllegalArgumentException 
     *              in case of null argument or
     *              in case you are adding an attribute which describes a Trait you already described
     * @param attributes 
     *              to add
     * @return the updated Character Builder
     */
    CharacterBuilder addAll(Collection<Attribute> attributes);

    /**
     * Allows to build the Character, it can be called just once.
     * @throws IllegalStateException 
     *              in case Character has already been built  or
     *              in case Name and Attributes have not been set
     * @return the Character
     */
    Character build();

}
