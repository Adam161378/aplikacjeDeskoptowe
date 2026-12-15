import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class form {
    private JTextArea textArea1;
    private JButton nowyButton;
    private JButton OpenButton;
    private JButton zapiszButton;
    private JButton wyczyśćButton;
    private JButton zamknijButton;
    private JPanel PoleButtonow;
    private JPanel main;

    public form() {
        nowyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea1.setText("");
            }
        });

        OpenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();

                if (chooser.showOpenDialog(main) == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();

                    try {
                        textArea1.setText(Files.readString(file.toPath()));
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(
                                main,
                                "Nie można otworzyć pliku: " + ex.getMessage()
                        );
                    }
                }
            }
        });
        zamknijButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("form");
        frame.setContentPane(new form().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(800, 550);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Notatnik");
        frame.setVisible(true);
    }
}
