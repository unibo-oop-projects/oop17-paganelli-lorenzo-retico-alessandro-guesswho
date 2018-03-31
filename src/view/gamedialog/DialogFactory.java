package view.gamedialog;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

import static javax.swing.JOptionPane.*;
import static java.awt.Dialog.ModalityType.*;

/***/
public final class DialogFactory {

    private DialogFactory() {
    }

    /*------------------- USED -------------------*/

    /**
     * @param owner .
     * @param message .
     * @param modal .
     * @throws InterruptedException .
     */
    public static void showMessageDialog(final Window owner, final String message, final boolean modal) throws InterruptedException {
        final GameDialog dialog = DialogFactory.createMessageDialog(owner, message, modal, e -> {
        });
        dialog.show(owner);
        dialog.getAnswer().orElseThrow(InterruptedException::new);
    }

    /**
     * @param owner .
     * @param message .
     * @param modal .
     * @param onClose .
     * @throws InterruptedException .
     */
    public static void showMessageDialog(final Window owner, final String message, final boolean modal, final ActionListener onClose) throws InterruptedException {
        final GameDialog dialog = DialogFactory.createMessageDialog(owner, message, modal, onClose);
        dialog.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
        dialog.show(owner);
        dialog.getAnswer().orElseThrow(InterruptedException::new);
    }

    /**
     * @param owner .
     * @param question .
     * @return .
     * @throws InterruptedException .
     */
    public static boolean showQuestionDialog(final Window owner, final String question) throws InterruptedException {
        final GameDialog dialog = DialogFactory.createDialog(owner, "Question", question, true);
        final JButton jYes = new JButton("yes");
        final JButton jNo = new JButton("no");
        jYes.addActionListener(e -> { 
            dialog.setAnswer(true); 
            dialog.remove(); 
        });
        jNo.addActionListener(e -> { 
            dialog.setAnswer(false); 
            dialog.remove(); 
        });
        dialog.addComponents(BorderLayout.SOUTH, jYes);
        dialog.addComponents(BorderLayout.SOUTH, jNo);
        dialog.setIcon(UIManager.getIcon("OptionPane.questionIcon"));
        dialog.show(owner);
        return dialog.getAnswer().orElseThrow(InterruptedException::new);
    }

    /**
     * @param owner .
     * @param message .
     */
    public static void showErrorDialog(final Window owner, final String message) {
        final GameDialog dialog = DialogFactory.createMessageDialog(owner, message, true, e -> {
        });
        dialog.getDialog().setAlwaysOnTop(true);
        dialog.setIcon(UIManager.getIcon("OptionPane.errorIcon"));
        dialog.show(owner);
    }

    /*------------------- NOT USED -------------------*/

    /**
     * @param owner .
     * @param message .
     */
    public static void showMessageDialog(final Window owner, final String message) {
        DialogFactory.createMessageDialog(owner, message, false, e -> {
        }).show(owner);
    }

    /**
     * @param owner .
     * @param message .
     * @param onClose .
     */
    public static void showMessageDialog(final Window owner, final String message, final ActionListener onClose) {
        DialogFactory.createMessageDialog(owner, message, false, onClose).show(owner);
    }

    /**
     * @param owner .
     * @param message .
     * @return .
     */
    public static int showModalMessageDialog(final Window owner, final String message) {
        final GameDialog dialog = DialogFactory.createMessageDialog(owner, message, true, e -> {
        });
        dialog.show(owner);
        return dialog.getAnswer().isPresent() ? OK_OPTION : CLOSED_OPTION;
    }

    /**
     * @param owner .
     * @param message .
     * @param onClose .
     * @return .
     */
    public static int showModalMessageDialog(final Window owner, final String message, final ActionListener onClose) {
        final GameDialog dialog = DialogFactory.createMessageDialog(owner, message, true, onClose);
        dialog.show(owner);
        return dialog.getAnswer().isPresent() ? OK_OPTION : CLOSED_OPTION;
    }

    private static GameDialog createMessageDialog(final Window owner, final  String msg, final boolean modal, final ActionListener onClose) {
        final GameDialog dialog = DialogFactory.createDialog(owner, "Message", msg, modal);
        final JButton jOk = new JButton("ok");
        jOk.addActionListener(e -> { 
            dialog.setAnswer(true); 
            dialog.remove(); 
            onClose.actionPerformed(e);
        });
        dialog.addComponents(BorderLayout.SOUTH, jOk);
        return dialog;
    }

    private static GameDialog createDialog(final Window owner, final String title, final String msg, final boolean modal) {
        return new GameDialog(owner, title, msg, modal ? DOCUMENT_MODAL : MODELESS);
    }

}
