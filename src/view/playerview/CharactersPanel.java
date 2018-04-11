package view.playerview;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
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
        final Set<CharacterButton> removedCharacters = characters.stream().filter(c -> !remaining.stream()
                .map(character -> character.getName()).anyMatch(name -> name.equals(c.getButton().getText())))
                .peek(c -> c.disableImage()).collect(Collectors.toSet());
        characters.removeAll(removedCharacters);
    }

    private class CharacterButton extends JComponent {

        /***/
        private static final long serialVersionUID = 1L;
        private static final int BORD_THICKNESS = 2;
        private static final int BORDER = 3;
        private static final int MANTAIN_ASPECT_RATIO = -1;
        private final JButton button;
        private final JLabel imageLabel;
        private boolean isImageDisable;

        /**
         * @param name .
         * @param image .
         */
        CharacterButton(final String name, final Image image) {
            super();
            this.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(final ComponentEvent e) {
                    final Dimension componentDimension = new Dimension(e.getComponent().getHeight(), e.getComponent().getHeight() - button.getHeight());
                    if (componentDimension.width >= componentDimension.height) {
                        imageLabel.setIcon(new ImageIcon(image.getScaledInstance(MANTAIN_ASPECT_RATIO, componentDimension.height - BORDER, Image.SCALE_SMOOTH)));
                    } else {
                        imageLabel.setIcon(new ImageIcon(image.getScaledInstance(componentDimension.width - BORDER, MANTAIN_ASPECT_RATIO, Image.SCALE_SMOOTH)));
                    }
                    if (isImageDisable) {
                        imageLabel.setIcon(imageLabel.getDisabledIcon());
                    }
                }
            });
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

        public void disableImage() {
            this.isImageDisable = true;
            imageLabel.setIcon(imageLabel.getDisabledIcon());
        }

    }

}
