package utilities;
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

class CharacterLoader {

    private static final List<String> TRAITS_NAME = Arrays.stream(Trait.values()).map(t -> t.toString()).collect(Collectors.toList());
    private final Set<Character> characters = new HashSet<>();

     CharacterLoader(final String file) {
         Utilities.requireNonNull(file);
         final DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
         try {
             final DocumentBuilder dBuilder = builderFactory.newDocumentBuilder();
             final Document document = dBuilder.parse(CharacterLoader.class.getResourceAsStream("/characters.xml"));
             document.normalize();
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
         } catch (ParserConfigurationException e1) {
             e1.printStackTrace();
         } catch (SAXException | IOException e) {
             e.printStackTrace();
         }
     }

    public Set<Character> getCharacters() {
        return Collections.unmodifiableSet(characters);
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
