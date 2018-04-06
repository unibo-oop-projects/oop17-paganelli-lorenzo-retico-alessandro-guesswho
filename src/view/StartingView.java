package view;

import java.awt.*;
import javax.swing.*;
import controller.gamecontroller.ControllerImpl;
import controller.gameoptions.*;
import controller.resources.LoadingException;
import utilities.*;

/***/
public class StartingView extends JFrame {

    /***/
    private static final long serialVersionUID = 1L;
    private static final int WIDTH_PROPORTION = 4;
    private static final int HEIGHT_PROPORTION = 5;

    /***/
    public StartingView() {
        super();
        final JButton jStart = new JButton("start");
        final Selection<Modality> modalities = new Selection<>("modality", Modality.values());
        final Selection<Difficulty> difficulties = new Selection<>("difficulty", Difficulty.values());
        jStart.addActionListener(e -> {
            try {
                new ControllerImpl(modalities.getSelected(), difficulties.getSelected());
                dispose();
            } catch (LoadingException ex) {
                JOptionPane.showMessageDialog(this, "Couldn't load resources", "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
                dispose();
            }
        });
        final JPanel center = new JPanel();
        final JPanel south = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(modalities);
        center.add(difficulties);
        south.add(jStart);
        this.setLayout(new BorderLayout());
        this.add(BorderLayout.CENTER, center);
        this.add(BorderLayout.SOUTH, south);
        this.setMinimumSize(new Dimension(Utilities.getScreenDimension().width / WIDTH_PROPORTION, 
                Utilities.getScreenDimension().height / HEIGHT_PROPORTION));
        this.setLocation(Utilities.getScreenDimension().width / 2 - this.getSize().width / 2, 
                Utilities.getScreenDimension().height / 2 - this.getSize().height / 2);
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle(Messages.TITLE);
        this.setVisible(true);
    }

    private static class Selection<X> extends JComponent {

        /***/
        private static final long serialVersionUID = 1L;
        private static final int SCREEN_PROPORTION = 9;

        private final JLabel fieldName;
        private final JComboBox<X> selectionBox;

        /**
         * @param name .
         * @param selections .
         */
        @SafeVarargs
        Selection(final String name, final X...selections) {
            super();
            this.fieldName = new JLabel(name + ": ");
            this.selectionBox = new JComboBox<>(selections);
            selectionBox.setMaximumSize(new Dimension(Utilities.getScreenDimension().width / SCREEN_PROPORTION, 
                    Utilities.getScreenDimension().height / SCREEN_PROPORTION));
            this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
            this.add(fieldName);
            this.add(selectionBox);
        }

        public X getSelected() {
            return selectionBox.getItemAt(selectionBox.getSelectedIndex());
        }

    }

}
