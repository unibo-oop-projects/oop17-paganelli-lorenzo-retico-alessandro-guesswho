package view.playerview;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.stream.Collectors;
import java.util.List;
import java.util.*;
import model.character.Character;

import javax.swing.*;

import controller.resources.Resources;

class CharactersPanel extends JPanel {

    /***/
    private static final long serialVersionUID = 1L;
    private static final int CHARACTERS_PER_ROW = 10;

    private final List<CharacterButton> characters;

    /**
     * @param observer .
     */
    CharactersPanel() {
        super();
        this.setLayout(new GridLayout(0, CHARACTERS_PER_ROW));
        characters = Resources.getNamesAndImages().entrySet().stream()
                .map(entry -> new CharacterButton(entry.getKey(), entry.getValue()))
                .peek(comp -> this.add(comp))
                .collect(Collectors.toList());
        //this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, PlayerViewImpl.BORD_THICKNESS));
    }

    public void addActionListener(final ActionListener al) {
        characters.forEach(c -> c.getButton().addActionListener(al));
    }

    public void removeActionListener(final ActionListener al) {
        characters.forEach(c -> c.getButton().removeActionListener(al));
    }

    public void setEnabled(final boolean b) {
        characters.forEach(c -> c.getButton().setEnabled(b));
    }

    public void update(final Set<Character> remaining) {
        characters.removeIf(c -> !remaining.stream().map(character -> character.getName())
                .anyMatch(name -> name.equals(c.getButton().getText())));
    }

    private class CharacterButton extends JComponent {

        /***/
        private static final long serialVersionUID = 1L;
        private static final int BORD_THICKNESS = 1;
        private final JButton button;
        private final JLabel imageLabel;

        /**
         * @param name .
         * @param image .
         */
        CharacterButton(final String name, final Image image) {
            super();
            button = new JButton(name);
            imageLabel = new JLabel(new ImageIcon(image));
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            imageLabel.setAlignmentX(CENTER_ALIGNMENT);
            button.setAlignmentX(CENTER_ALIGNMENT);
            this.add(imageLabel);
            this.add(button);
            this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, BORD_THICKNESS));
        }

        public JButton getButton() {
            return button;
        }

    }

}
