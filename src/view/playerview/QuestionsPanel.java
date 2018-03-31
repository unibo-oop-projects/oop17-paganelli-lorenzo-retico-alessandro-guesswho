package view.playerview;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Set;
import javax.swing.*;
import model.question.Question;

class QuestionsPanel extends JPanel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private final JButton jAsk = new JButton("ask");
    private final JComboBox<Question> questions;

    QuestionsPanel() {
        super();
        this.setLayout(new FlowLayout());
        jAsk.setEnabled(false);
        questions = new JComboBox<>();
        this.add(questions);
        this.add(jAsk);
        //this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, PlayerViewImpl.BORD_THICKNESS));
    }

    public void addActionListener(final ActionListener al) {
        jAsk.addActionListener(al);
    }

    public void setEnabled(final boolean b) {
        jAsk.setEnabled(b);
    }

    public void update(final Set<Question> remaining) {
        questions.removeAllItems();
        remaining.forEach(q -> questions.addItem(q));
        if (remaining.isEmpty()) {
            questions.setEnabled(false);
            jAsk.setVisible(false);
        }
    }

    public Question getSelectedQuestion() {
        return questions.getItemAt(questions.getSelectedIndex());
    }

}
