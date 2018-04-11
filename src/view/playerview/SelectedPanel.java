package view.playerview;

import java.awt.*;
import javax.swing.*;

import controller.resources.Resources;
import utilities.*;

class SelectedPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final int GAP = (Utilities.getScreenDimension().width / Utilities.getScreenDimension().height) * 10;
    private static final int SELECTED_FONT_SIZE = (Utilities.getScreenDimension().width / Utilities.getScreenDimension().height) * 17;
    private static final int ATTEMPTS_FONT_SIZE = (Utilities.getScreenDimension().width / Utilities.getScreenDimension().height) * 33;

    private final JLabel selectedLabel;
    private final JLabel attemptsLabel;

    SelectedPanel(final Integer startingAttempts) {
        super();
        System.out.println(Utilities.getScreenDimension().getWidth() / Utilities.getScreenDimension().getHeight());
        Utilities.requireNonNull(startingAttempts);
        selectedLabel = new JLabel("Please select");
        final Font defaultFont = selectedLabel.getFont();
        final ImageIcon icon = new ImageIcon(Resources.getDefaultImage());
        selectedLabel.setFont(new Font(defaultFont.getFontName(), defaultFont.getStyle(), SELECTED_FONT_SIZE));
        selectedLabel.setIcon(icon);
        selectedLabel.setIconTextGap(GAP);
        selectedLabel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Selected"));
        attemptsLabel = new JLabel(String.valueOf(startingAttempts), JLabel.CENTER); 
        attemptsLabel.setFont(new Font(defaultFont.getFontName(), defaultFont.getStyle(), ATTEMPTS_FONT_SIZE));
        attemptsLabel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Attempts"));
        this.setLayout(new GridLayout(1, 2));
        this.add(selectedLabel);
        this.add(attemptsLabel);
    }

    public void setSelected(final String name) {
        Utilities.requireNonNull(name);
        selectedLabel.setText(name);
        selectedLabel.setIcon(new ImageIcon(Resources.getCharacterImage(name)));
    }

    public void decreaseAttempts() {
        attemptsLabel.setText(String.valueOf(Integer.parseInt(attemptsLabel.getText()) - 1));
    }

}
