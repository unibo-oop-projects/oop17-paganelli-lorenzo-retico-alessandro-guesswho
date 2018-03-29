package concurrentview;

import java.awt.Component;
import java.awt.Dialog.ModalityType;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Point;
import java.awt.Window;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * A Message dialog implementation.
 *
 */
class MessageDialog {

    private static final int WIDTH_PROPORTION = 3;
    private static final int HEIGHT_PROPORTION = 3;

    private final JDialog dialog; 
    private Optional<Boolean> answer = Optional.empty();
    private final Map<String, JPanel> panels = new HashMap<>();

    MessageDialog(final Window owner, final String title, final ModalityType modality) {
        dialog = new JDialog(owner, title, modality);
    }

    public void addButtons(final String position, final Component... components) {
        if (panels.containsKey(position)) {
            final JPanel panel = panels.get(position);
            Arrays.asList(components).stream().forEach(c -> panel.add(c));
        } else {
            final JPanel panel = new JPanel(new FlowLayout());
            Arrays.asList(components).stream().forEach(c -> panel.add(c));
            dialog.getContentPane().add(panel, position);
            panels.put(position, panel);
        }
    }

    public void show(final JFrame parent) {
        setDialog(parent);
        dialog.setVisible(true);
    }

    public void remove() {
        dialog.dispose();
    }

    public void setAnswer(final boolean answer) {
        this.answer = Optional.of(answer);
    }

    public Optional<Boolean> getAnswer() {
        return answer;
    }

    private void setDialog(final JFrame parent) {
        dialog.pack();
        dialog.setMinimumSize(dialog.getSize());
        dialog.setSize(calculateSize(parent));
        dialog.setResizable(false);
        dialog.setLocation(calculateCenterPosition(parent));
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
    }

    private Point calculateCenterPosition(final JFrame parent) {
        final Point location = parent.getLocation();
        location.translate((parent.getWidth() - dialog.getWidth()) / 2, (parent.getHeight() - dialog.getHeight()) / 2);
        return location;
    }

    private Dimension calculateSize(final JFrame parent) {
        final boolean widthBool = dialog.getMinimumSize().getWidth() > parent.getWidth();
        final boolean heightBool = dialog.getMinimumSize().getHeight() > parent.getHeight();
        final int width = widthBool ? dialog.getMinimumSize().width : parent.getWidth() / WIDTH_PROPORTION;
        final int height = heightBool ? dialog.getMinimumSize().height : parent.getHeight() / HEIGHT_PROPORTION;
        return new Dimension(width, height);
    }
}
