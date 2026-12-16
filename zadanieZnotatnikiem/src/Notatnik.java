import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Notatnik {

    private JPanel panel1;
    private JPanel buttonPanel;
    private JButton nowyButton;
    private JButton otwórzButton;
    private JButton zapiszButton;
    private JButton wyczyśćButton;
    private JButton zamknijButton;
    private JTextArea edytorTekstu;

    public Notatnik() {


        nowyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                edytorTekstu.setText("");
            }
        });


        otwórzButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JFileChooser chooser = new JFileChooser();
                int wynik = chooser.showOpenDialog(null);

                if (wynik == JFileChooser.APPROVE_OPTION) {

                    File plik = chooser.getSelectedFile();

                    try {
                        Scanner scanner = new Scanner(plik);
                        edytorTekstu.setText("");

                        while (scanner.hasNextLine()) {
                            edytorTekstu.append(scanner.nextLine() + "\n");
                        }

                        scanner.close();

                    } catch (Exception ex) {
                        edytorTekstu.setText("Nie powiodło się!");
                    }
                }
            }
        });


        zapiszButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
JFileChooser chooser = new JFileChooser();
int wynik = chooser.showSaveDialog(null);
if(wynik == JFileChooser.APPROVE_OPTION){
    File plik = chooser.getSelectedFile();

    try{
        PrintWriter zapis = new PrintWriter(plik);
        zapis.print(edytorTekstu.getText());
        zapis.close();
    }catch (Exception ex){
        edytorTekstu.setText("Nie powiodło się!");
    }
}


            }
        });


        wyczyśćButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                edytorTekstu.setText("");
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
        JFrame frame = new JFrame("Notatnik");
        frame.setContentPane(new Notatnik().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}