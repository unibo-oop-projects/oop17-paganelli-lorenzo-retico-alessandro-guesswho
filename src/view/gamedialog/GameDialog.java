package view.gamedialog;

import java.awt.*;
import java.util.*;
import javax.swing.*;

class GameDialog extends JDialog {

    /***/
    private static final long serialVersionUID = 1L;

    private static final int WIDTH_PROPORTION = 3;
    private static final int HEIGHT_PROPORTION = 3;

    private final JLabel label;
    private Optional<Boolean> answer = Optional.empty();
    private final Map<String, JPanel> panels = new HashMap<>();

    GameDialog(final Window owner, final String title, final String msg, final ModalityType modality) {
        super(owner, title, modality);
        label = new JLabel(msg);
        final JPanel p = new JPanel();
        p.add(label);
        this.getContentPane().add(p, BorderLayout.CENTER);
        panels.put(BorderLayout.CENTER, p);
    }

    public void addComponents(final String position, final Component... components) {
        if (panels.containsKey(position)) {
            final JPanel panel = panels.get(position);
            Arrays.asList(components).stream().forEach(c -> panel.add(c));
        } else {
            final JPanel panel = new JPanel(new FlowLayout());
            Arrays.asList(components).stream().forEach(c -> panel.add(c));
            this.getContentPane().add(panel, position);
            panels.put(position, panel);
        }
    }

    public void setAnswer(final boolean answer) {
        this.answer = Optional.of(answer);
    }

    public Optional<Boolean> getAnswer() {
        return answer;
    }

    public void setIcon(final Icon icon) {
        label.setIcon(icon);
    }

    public void show(final Window parent) {
        setDialog(parent);
        this.setVisible(true);
    }

    private void setDialog(final Window parent) {
        pack();
        setSize(calculateSize(parent));
        setResizable(false);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
    }

    private Dimension calculateSize(final Window parent) {
        final Dimension newDimension = new Dimension(parent.getWidth() / WIDTH_PROPORTION, parent.getHeight() / HEIGHT_PROPORTION);
        final boolean widthBool = getSize().getWidth() < newDimension.getWidth();
        final boolean heightBool = getSize().getHeight() < newDimension.getHeight();
        return widthBool && heightBool ? newDimension : getSize();
    }
}
