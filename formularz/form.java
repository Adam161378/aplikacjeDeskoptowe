import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

public class form {
    private JPanel panel1;
    private JTextField textFieldID;
    private JTextField textFieldImieNazwisko;
    private JTextField textFieldData;
    private JButton pierwszy;
    private JButton poprzedni;
    private JButton nastepny;
    private JButton ostatni;
    private JPanel title;
    private JPanel labelID;
    private JPanel labelName;
    private JPanel labelDate;
    private JButton AddContact;
    private JButton KONIECButton;
    private LinkedList<Osoba> listaOsob = new LinkedList<>();
    private int aktualnaOsoba = 0;

    private void wstawDane(int i){
        Osoba o = listaOsob.get(i);
        textFieldID.setText(o.getId() + "");
        textFieldImieNazwisko.setText(o.getImie() + " " + o.getNazwisko());
        textFieldData.setText(o.getDzien() + "/" + o.getMiesiac() + "/" + o.getRok());
    }
    public form() throws IOException {
        Scanner scanner = new Scanner(new File("C:\\Users\\asadowski\\IdeaProjects\\untitled1\\src\\osoby.txt"));
        while(scanner.hasNextLine()){
            String linia = scanner.nextLine();
            String[] tablica = linia.split(";");
            System.out.println(Integer.parseInt(tablica[0]) +
                    tablica[1] +
                    tablica[2] +
                    Integer.parseInt(tablica[3]) +
                    Integer.parseInt(tablica[4]) +
                    Integer.parseInt(tablica[5]));
            Osoba o = new Osoba(Integer.parseInt(tablica[0]),
                    tablica[1],
                    tablica[2],
                    Integer.parseInt(tablica[3]),
                    Integer.parseInt(tablica[4]),
                    Integer.parseInt(tablica[5])
            );
            listaOsob.add(o);
        }
        if(listaOsob.size() > 0){
            wstawDane(0);
        }
        pierwszy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aktualnaOsoba = 0;
                wstawDane(aktualnaOsoba);
            }
        });
        poprzedni.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            if(aktualnaOsoba > 0){
                aktualnaOsoba--;
                wstawDane(aktualnaOsoba);
            }
            }
        });
        nastepny.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (aktualnaOsoba != listaOsob.size() - 1) {
                    aktualnaOsoba++;
                    wstawDane(aktualnaOsoba);
                }
            }
        });
        ostatni.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aktualnaOsoba = listaOsob.size() - 1;
                wstawDane(aktualnaOsoba);
            }
        });
        AddContact.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodawanieDanych dialog = new dodawanieDanych();
                dialog.pack();
                dialog.setVisible(true);
                dialog.setSize(450,300);
                dialog.setLocationRelativeTo(null);
                Osoba o = dialog.funkcja();
                listaOsob.add(o);
            }
        });
        KONIECButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args) throws IOException {
    form formularz = new form();
        JFrame frame = new JFrame("form");
        frame.setContentPane(new form().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(800,400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}


