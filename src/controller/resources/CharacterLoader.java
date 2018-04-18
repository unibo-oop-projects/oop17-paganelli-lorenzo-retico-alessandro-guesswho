package controller.resources;

import java.io.*;
import java.net.URISyntaxException;
import java.util.*;
import java.util.stream.IntStream;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import controller.gameoptions.GameSettings;
import model.attribute.*;
import model.attribute.feature.Trait;
import model.character.Character;
import model.character.CharacterBuilder;

/*
 * Loads the characters from the xml file, it gets the file name from GameSettings.getPack
 */
final class CharacterLoader {

    private static final String FILE_EXTENSION = ".xml";

    private CharacterLoader() {
    }

    public static Set<Character> loadCharacters() throws SAXException, IOException, ParserConfigurationException, URISyntaxException {
        final Set<Character> characters = new HashSet<>();
        final Element rootElement = (Element) DocumentBuilderFactory.newInstance().newDocumentBuilder()
                        .parse(new File(CharacterLoader.class.getResource("/" + GameSettings.getPack() + FILE_EXTENSION).toURI()))
                        .getElementsByTagName("characters")
                        .item(0);
        final NodeList charactersList = rootElement.getElementsByTagName("character");
        IntStream.range(0, charactersList.getLength()).forEach(n -> {
            final Element character = (Element) charactersList.item(n);
            final Set<Attribute> attributes = new HashSet<>();
            Arrays.stream(Trait.values()).forEach(t -> {
                final NodeList traitList = character.getElementsByTagName(t.toString());
                if (traitList.getLength() > 0) { // trait is present
                    final Element attribute = (Element) traitList.item(0);
                    final Set<Object> features = new HashSet<>();
                    t.getDomains().forEach(domain -> {
                        final String feature = attribute.getAttribute(domain.getName());
                        if (!feature.isEmpty()) {
                            features.add(domain.apply(feature));
                        }
                    });
                    attributes.add(AttributeFactory.from(t, features));
                }
            });
            characters.add(new CharacterBuilder().addAll(attributes).build());
        });
        return Collections.unmodifiableSet(characters);
    }

}
