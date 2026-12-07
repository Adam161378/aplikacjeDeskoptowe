import javax.swing.*;
import java.awt.event.*;

public class dodawanieDanych extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JTextField inputID;
    private JTextField inputImie;
    private JTextField inputNazwisko;
    private JTextField inputDzien;
    private JTextField inputMiesiac;
    private JTextField inputRok;

    public dodawanieDanych() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() {
        dispose();
    }
        public Osoba funkcja() {
            int id = Integer.parseInt(inputID.getText());
            String imie = inputImie.getText();
            String nazwisko = inputNazwisko.getText();
            int dzien = Integer.parseInt(inputDzien.getText());
            int miesiac = Integer.parseInt(inputMiesiac.getText());
            int rok = Integer.parseInt(inputRok.getText());

            Osoba o = new Osoba(id, imie, nazwisko, dzien, miesiac, rok);

            return o;
        }

    private void onCancel() {

        dispose();
    }


    public static void main(String[] args) {

    }
}
