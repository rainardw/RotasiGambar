import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GloryMU extends JPanel {
    private final Image img;
    private double sudut = 0;
    private Timer timer;
    private boolean state;

    public GloryMU(String imgPath) {
        img = new ImageIcon(imgPath).getImage();
        state = true;

        // Timer untuk rotasi gambar
        timer = new Timer(50, e -> {
            sudut += Math.toRadians(2); 
            repaint();
        });
        timer.start();

        // Mouse listener dengan thread aman EDT
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                // Jalankan proses berat di thread lain (bukan EDT)
                new Thread(() -> {
                    long sum = 0;
                    for (long i = 0; i < 500_000_000L; i++) sum += i;
                    System.out.println(sum);

                    // Setelah selesai, perubahan UI harus lewat EDT
                    SwingUtilities.invokeLater(() -> {
                        if (state) timer.stop();
                        else timer.start();
                        state = !state;
                    });

                }).start();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        int w = img.getWidth(this);
        int h = img.getHeight(this);

        g2.translate(getWidth() / 2, getHeight() / 2);
        g2.rotate(sudut);
        g2.drawImage(img, -w / 2, -h / 2, this);

        g2.dispose();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Puzzle Muter");

        frame.setLayout(new GridLayout(3, 3));

        frame.add(new GloryMU("puzzle\\mu1.jpg"));
        frame.add(new GloryMU("puzzle\\mu2.jpg"));
        frame.add(new GloryMU("puzzle\\mu3.jpg"));
        frame.add(new GloryMU("puzzle\\mu4.jpg"));
        frame.add(new GloryMU("puzzle\\mu5.jpg"));
        frame.add(new GloryMU("puzzle\\mu6.jpg"));
        frame.add(new GloryMU("puzzle\\mu7.jpg"));
        frame.add(new GloryMU("puzzle\\mu8.jpg"));
        frame.add(new GloryMU("puzzle\\mu9.jpg"));

        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
