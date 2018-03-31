package view.gamedialog;

import java.awt.*;
import java.awt.Dialog.ModalityType;
import java.util.*;
import javax.swing.*;

class GameDialog {

    private static final int WIDTH_PROPORTION = 3;
    private static final int HEIGHT_PROPORTION = 3;

    private final JDialog dialog; 
    private final JLabel label;
    private Optional<Boolean> answer = Optional.empty();
    private final Map<String, JPanel> panels = new HashMap<>();

    GameDialog(final Window owner, final String title, final String msg, final ModalityType modality) {
        dialog = new JDialog(owner, title, modality);
        label = new JLabel(msg);
        final JPanel p = new JPanel();
        p.add(label);
        dialog.add(p, BorderLayout.CENTER);
        panels.put(BorderLayout.CENTER, p);
    }

    public void addComponents(final String position, final Component... components) {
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

    public void setAnswer(final boolean answer) {
        this.answer = Optional.of(answer);
    }

    public Optional<Boolean> getAnswer() {
        return answer;
    }

    public JDialog getDialog() {
        return dialog;
    }

    public void setIcon(final Icon icon) {
        label.setIcon(icon);
    }

    public void show(final Window parent) {
        setDialog(parent);
        dialog.setVisible(true);
        //dialog.setAlwaysOnTop(true);
    }

    public void remove() {
        dialog.dispose();
    }

    private void setDialog(final Window parent) {
        dialog.pack();
        dialog.setMinimumSize(dialog.getSize());
        dialog.setSize(calculateSize(parent));
        dialog.setResizable(false);
        dialog.setLocation(calculateCenterPosition(parent));
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
    }

    private Point calculateCenterPosition(final Window parent) {
        final Point location = parent.getLocation();
        location.translate((parent.getWidth() - dialog.getWidth()) / 2, (parent.getHeight() - dialog.getHeight()) / 2);
        return location;
    }

    private Dimension calculateSize(final Window parent) {
        final boolean widthBool = dialog.getMinimumSize().getWidth() > parent.getWidth();
        final boolean heightBool = dialog.getMinimumSize().getHeight() > parent.getHeight();
        final int width = widthBool ? dialog.getMinimumSize().width : parent.getWidth() / WIDTH_PROPORTION;
        final int height = heightBool ? dialog.getMinimumSize().height : parent.getHeight() / HEIGHT_PROPORTION;
        return new Dimension(width, height);
    }
}
