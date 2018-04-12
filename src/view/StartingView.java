package view;

import java.awt.*;
import javax.swing.*;
import controller.gamecontroller.ControllerImpl;
import controller.gameoptions.*;
import controller.resources.LoadingException;
import utilities.*;
import view.gamedialog.DialogFactory;
import view.viewposition.PositionManager;
import view.viewposition.ViewPosition;

/***/
public class StartingView extends JFrame {

    /***/
    private static final long serialVersionUID = 1L;
    private static final int WIDTH_PROPORTION = 4;
    private static final int HEIGHT_PROPORTION = 5;

    /***/
    public StartingView() {
        super();
        this.setLayout(new BorderLayout());
        final JButton jStart = new JButton("start");
        final Selection<Modality> modalities = new Selection<>("modality", Modality.values());
        final Selection<Difficulty> difficulties = new Selection<>("difficulty", Difficulty.values());
        final Selection<Pack> packs = new Selection<>("pack", Pack.values());
        jStart.addActionListener(e -> {
            try {
                new ControllerImpl(modalities.getSelected(), difficulties.getSelected(), packs.getSelected());
            } catch (LoadingException ex) {
                DialogFactory.showErrorDialog(this, "Couldn't load resources");
                ex.printStackTrace();
            } finally {
                dispose();
            }
        });
        final JPanel center = new JPanel();
        final JPanel south = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(modalities);
        center.add(difficulties);
        center.add(packs);
        south.add(jStart);
        this.add(BorderLayout.CENTER, center);
        this.add(BorderLayout.SOUTH, south);
        this.setMinimumSize(new Dimension(Utilities.getScreenDimension().width / WIDTH_PROPORTION, 
                Utilities.getScreenDimension().height / HEIGHT_PROPORTION));
        this.pack();
        this.setLocation(PositionManager.getSpecificPosition(this.getSize(), ViewPosition.CENTER));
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
            this.setLayout(new GridLayout(1, 2));
            final JPanel left = new JPanel(new BorderLayout());
            final JPanel right = new JPanel(new BorderLayout());
            this.fieldName = new JLabel(name + ": ");
            this.selectionBox = new JComboBox<>(selections);
            selectionBox.setMaximumSize(new Dimension(Utilities.getScreenDimension().width / SCREEN_PROPORTION, 
                    Utilities.getScreenDimension().height / SCREEN_PROPORTION));
            left.add(fieldName, BorderLayout.EAST);
            right.add(selectionBox, BorderLayout.WEST);
            this.add(left);
            this.add(right);
        }

        public X getSelected() {
            return selectionBox.getItemAt(selectionBox.getSelectedIndex());
        }

    }

}
