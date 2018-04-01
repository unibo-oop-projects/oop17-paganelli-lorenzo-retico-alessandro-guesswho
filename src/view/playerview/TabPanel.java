package view.playerview;
import java.util.Set;

import javax.swing.JComboBox;
import javax.swing.JPanel;

import model.question.Question;

class TabPanel extends JPanel { 

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private final JComboBox<Question> questions = new JComboBox<>();

    TabPanel() {
        super();
        this.add(questions);
    }

    public void update(final Set<Question> questions) {
        this.questions.removeAllItems();
        questions.stream().forEach(q -> this.questions.addItem(q));
    }

    public Question getQuestion() {
        return (Question) questions.getSelectedItem();
    }

}
