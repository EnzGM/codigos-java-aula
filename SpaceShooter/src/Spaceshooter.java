import javax.swing.*;
import java.awt.*;

public class Spaceshooter extends JPanel {

    public static final int largura = 800;
    public static final  int altura = 600;
    public static final String titulo = "Space Shooter - Aula 01";

    private  int navex = largura / 2 -25;
    private  int navey = altura -80;

    private int naveLargura = 50;
    private  int naveAltura = 40;

    public Spaceshooter() {
        setPreferredSize(new Dimension(largura, altura));
        setBackground(Color.black);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.white);

        int [][] estrelas = {
                {100,500}, {200,150}, {350, 80}, {500,200}, {650, 100}, {50,300},
                {100,400}, {400,350}, {600,450},
                {750,300}, {120,500}, {300,250}, {550, 50}, {700,500}, {450, 400}

        };
        for (int[]estrela : estrelas){
            g2d.fillOval((estrela[0]), estrela[1], 3,3);
        }

        //colocar a nave
        g2d.setColor(new Color(189, 0, 0));
        g2d.fillRect(navex, navey, naveLargura, naveAltura);

        //desenhar cabine
        g2d.setColor(new Color(101, 4, 32));
        g2d.fillRect(navex+15, navey-15, 20, 20);

        //Desenhar asas

        //Asa Essquerda
        g2d.setColor(new Color(177, 125, 125));
        int[] asaEsqx = {navex, navex - 15, navex};
        int[] asaEsqy = {navey, navey + naveAltura, navey +naveAltura};

        g2d.fillPolygon(asaEsqx, asaEsqy, 3);

        //Asa Direita

        g2d.setColor(new Color(142, 94, 94));
        int[] asaDirx = {navex+ naveLargura +15 , navex +naveLargura +15, naveLargura +390};
        int[] asaDiry = {navey, navey + naveAltura, navey + naveAltura};

        g2d.fillPolygon((asaDirx),asaDiry, 3);

        //Textos Informativos
        g2d.setColor(Color.orange);
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 14));
        g2d.drawString("Sistema de Coordenadas", 10, 20);
        g2d.drawString("Origem (0, 0,) = canto superior esquerdo", 10, 40);
        g2d.drawString("Posição da nave: ("+ navex +", " + navey + ")", 10, 60);
        g2d.drawString("Tamanho tela " + largura + ", " + altura + " pixels", 10, 80);




    }

    public static void main(String[] args) {
        JFrame janela = new JFrame(titulo);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);

        Spaceshooter jogo = new Spaceshooter();
        janela.add(jogo);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

    }

}