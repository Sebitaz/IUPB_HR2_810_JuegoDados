import java.awt.Color;
import java.awt.Font;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class FrmJuego extends JFrame {

    private Random rnd;
    private Dado dado1;
    private Dado dado2;
    private JLabel lblDado1;
    private JLabel lblDado2;
    private JLabel lblLanzamientos;
    private JLabel lblCenas;
    private int Lanzamientos;
    private int Cenas;

    public FrmJuego() {

        dado1 = new Dado();
        dado2 = new Dado();
        rnd = new Random();

        setTitle("Juego");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        lblDado1 = new JLabel();
        String archivoImagen = "/imagenes/1.jpg";
        ImageIcon imgDado = new ImageIcon(getClass().getResource(archivoImagen));
        lblDado1.setIcon(imgDado);
        lblDado1.setBounds(10, 10, imgDado.getIconWidth(), imgDado.getIconHeight());
        add(lblDado1);

        lblDado2 = new JLabel();
        lblDado2.setIcon(imgDado);
        lblDado2.setBounds(20 + imgDado.getIconWidth(), 10, imgDado.getIconWidth(), imgDado.getIconHeight());
        add(lblDado2);

        JLabel lblTituloLanzamiento =new JLabel("Lanzamientos");
        lblTituloLanzamiento.setBounds(30 + 2 * imgDado.getIconWidth(), 10, 100, 30);
        lblTituloLanzamiento.setHorizontalAlignment(JLabel.CENTER);
        add(lblTituloLanzamiento);

        lblLanzamientos = new JLabel("0");
        lblLanzamientos.setBounds(30 + 2 * imgDado.getIconWidth(), 40, 100, 100);
        lblLanzamientos.setFont(new Font("Tahoma", 1, 72));
        lblLanzamientos.setHorizontalAlignment(JLabel.RIGHT);
        lblLanzamientos.setBackground(new Color(0,0,0));
        lblLanzamientos.setForeground(new Color(51,255,0));
        lblLanzamientos.setOpaque(true);
        add(lblLanzamientos);

        JLabel lblTituloCenas =new JLabel("Cenas");
        lblTituloCenas.setBounds(140 + 2 * imgDado.getIconWidth(), 10, 100, 30);
        lblTituloCenas.setHorizontalAlignment(JLabel.CENTER);
        add(lblTituloCenas);

        lblCenas = new JLabel("0");
        lblCenas.setBounds(140 + 2 * imgDado.getIconWidth(), 40, 100, 100);
        lblCenas.setFont(new Font("Tahoma", 1, 72));
        lblCenas.setHorizontalAlignment(JLabel.RIGHT);
        lblCenas.setBackground(new Color(0,0,0));
        lblCenas.setForeground(new Color(51,255,0));
        lblCenas.setOpaque(true);
        add(lblCenas);

        JButton btnIniciar = new JButton("Iniciar");
        btnIniciar.setBounds(10, 20 + imgDado.getIconHeight(), 100, 30);
        add(btnIniciar);

        JButton btnLanzar = new JButton("Lanzar");
        btnLanzar.setBounds(10, 60 + imgDado.getIconHeight(), 100, 30);
        add(btnLanzar);

        //Eventos
        btnIniciar.addActionListener(e -> {
            Iniciar();
        });

        btnLanzar.addActionListener(e -> {
            Lanzar();
        });

    }

    private void Iniciar()
    {
        Lanzamientos = 0;
        Cenas = 0;
        lblLanzamientos.setText(String.valueOf(Lanzamientos));
        lblCenas.setText(String.valueOf(Cenas));
    }

    private void Lanzar()
    {
        dado1.lanzar(rnd);
        dado1.mostrar(lblDado1);
        dado2.lanzar(rnd);
        dado2.mostrar(lblDado2);

        Lanzamientos++;
        lblLanzamientos.setText(String.valueOf(Lanzamientos));

        if (dado1.getNumero() + dado2.getNumero() >= 11) {
            Cenas++;
            lblCenas.setText(String.valueOf(Cenas));
        }
    }

}
 