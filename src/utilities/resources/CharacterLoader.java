package utilities.resources;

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
import utilities.Utilities;

/**
 * 
 * An utility class that allows to load and obtain a set of characters by an XML file.
 *
 */
public final class CharacterLoader {

    private static final List<String> TRAITS_NAME = Arrays.stream(Trait.values()).map(t -> t.toString()).collect(Collectors.toList());

    private CharacterLoader() {
    }
    /**
     * @param fileName .
     * @return .
     * @throws LoadCharacterException .
     */
    public static Set<Character> loadCharacters(final String fileName) throws LoadCharacterException {
        Utilities.requireNonNull(fileName);
        final Set<Character> characters = new HashSet<>();
        final DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
        try {
            final DocumentBuilder dBuilder = builderFactory.newDocumentBuilder();
            final Document document = dBuilder.parse(new File(fileName));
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
                characters.add(builder.build());
            }
            return Collections.unmodifiableSet(characters);
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new LoadCharacterException();
        } 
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
