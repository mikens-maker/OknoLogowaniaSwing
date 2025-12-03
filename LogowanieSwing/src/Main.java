import javax.swing.*;
import java.awt.*;
    class EkranLogowania extends JFrame {
        public EkranLogowania() {
            super("Logowanie");
            setLayout(new BorderLayout());
            JPanel panelGlowny = new JPanel();
            panelGlowny.setLayout(new GridLayout(3, 3, 6, 10));
            JLabel labelUzytkownik = new JLabel("Uzytkownik:");
            JTextField poleUzytkownik = new JTextField();
            JLabel labelHaslo = new JLabel("Haslo:");
            JPasswordField poleHaslo = new JPasswordField();
            panelGlowny.add(labelUzytkownik);
            panelGlowny.add(poleUzytkownik);
            panelGlowny.add(labelHaslo);
            panelGlowny.add(poleHaslo);
            add(panelGlowny, BorderLayout.CENTER);
            JPanel panelPrzyciski = new JPanel();
            panelPrzyciski.setLayout(new FlowLayout(FlowLayout.CENTER));
            JButton przyciskZaloguj = new JButton("Zaloguj");
            JButton przyciskAnuluj = new JButton("Anuluj");
            panelPrzyciski.add(przyciskZaloguj);
            panelPrzyciski.add(przyciskAnuluj);
            add(panelPrzyciski, BorderLayout.SOUTH);
            pack();
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }
        public static void main(String[] args) {
            new EkranLogowania();
        }
    }