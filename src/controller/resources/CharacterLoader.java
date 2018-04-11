package controller.resources;

import java.io.File;
import java.io.IOException;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;
import model.attribute.*;
import model.character.*;
import model.character.Character;
import utilities.Utilities;

final class CharacterLoader {

    private CharacterLoader() {
    }

    public static Set<Character> loadCharacters(final String fileName) throws LoadingException {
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
            throw new LoadingException();
        } 
    }

    private static List<Attribute> getAttributes(final Element characterElement) {
        final List<Attribute> attributes = new LinkedList<>();
        Arrays.stream(Trait.values()).forEach(trait -> {
            final String features = characterElement.getAttribute(trait.toString());
            if (!features.isEmpty()) {
                attributes.add(AttributeFactory.from(trait, features.equals("yes") 
                        ? Collections.emptySet() : AttributeFactory.getFeatures(features, trait)));
            }
        });
        return attributes;
    }

}
