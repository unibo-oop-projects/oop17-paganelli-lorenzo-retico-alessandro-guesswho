package utilities;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import model.attribute.Attribute;
import model.attribute.AttributeFactory;
import model.attribute.Trait;
import model.character.Character;
import model.character.CharacterBuilder;
import model.character.CharacterBuilderImpl;

/**
 * 
 * An utility class that allows to load and obtain a set of characters by an XML file.
 *
 */
public final class CharacterLoader {

    private static final List<String> TRAITS_NAME = Arrays.stream(Trait.values()).map(t -> t.toString()).collect(Collectors.toList());
    private static final Set<Character> CHARACTERS = new HashSet<>();

    private CharacterLoader() {
    }
    /**
     * Loads characters by fileName file.
     * @param fileName the name of the file by which load the characters
     * @throws LoadCharacterException in case of error during character loading
     */
    public static void loadCharacter(final String fileName) throws LoadCharacterException {
        Utilities.requireNonNull(fileName);
        CHARACTERS.clear();
        final DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
        try {
            final DocumentBuilder dBuilder = builderFactory.newDocumentBuilder();
            final Document document = dBuilder.parse(new File("res" + System.getProperty("file.separator") + fileName));
            final NodeList rootNodes = document.getElementsByTagName("characters");
            final Node rootNode = rootNodes.item(0);
            final Element rootElement = (Element) rootNode;
            final NodeList charactersList = rootElement.getElementsByTagName("character");
            for (int i = 0; i < charactersList.getLength(); i++) {
                final Node node = charactersList.item(i);
                final Element character = (Element) node;
                final CharacterBuilder builder = new CharacterBuilderImpl();
                builder.setName(character.getAttribute("name"));
                final List<Attribute> attributes = getAttributes(character);
                attributes.forEach(a -> builder.add(a));
                CHARACTERS.add(builder.build());
            }
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new LoadCharacterException();
        } 
    }
    /**
     * Gets characters loaded.
     * @return the characters
     */
    public static Set<Character> getCharacters() {
        if (CHARACTERS.isEmpty()) {
            throw new UnsupportedOperationException();
        }
        return Collections.unmodifiableSet(CHARACTERS);
    }

    private static List<Attribute> getAttributes(final Element characterElement) {
        final List<Attribute> attributes = new LinkedList<>();
        TRAITS_NAME.stream().forEach(a -> {
            final String attr = characterElement.getAttribute(a);
            if (!attr.isEmpty()) {
                a = attr.equals("yes") ? a : a.concat(attr);
                attributes.add(AttributeFactory.fromString(a));
            }
        });
        return attributes;
    }

}
