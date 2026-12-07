import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {

    private final int width;
    private final int height;
    private Thread gameThread;
    private boolean isRunning = false;
    private final int FPS = 60;
    private KeyHandler keyHandler = new KeyHandler();
    private MouseHandler mouseHandler = new MouseHandler();
    private final double screenX;
    private final double screenY;

    private final int tileSize = 32;
    private int[][] tileMap;
    private int mapRows;
    private int mapCols;

    public GamePanel(int width, int height) {
        this.width = width;
        this.height = height;
        this.screenX = width / 2.0;
        this.screenY = height / 2.0;
        initMap();
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setDoubleBuffered(true);
        setFocusable(true);
        addKeyListener(keyHandler);
    }
    private void initMap() {
        ArrayList lines = new ArrayList();
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("mapa.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("BŁĄD: Nie można odnaleźć lub odczytać pliku mapa.csv!");
            e.printStackTrace();
            return;
        }
        mapRows = lines.size();
        String[] firstRowTokens = ((String) lines.get(0)).split(",");
        mapCols = firstRowTokens.length;
        tileMap = new int[mapRows][mapCols];
        for (int r = 0; r < mapRows; r++) {
            String[] tokens = ((String) lines.get(r)).split(",");
            for (int c = 0; c < mapCols; c++) {
                if (c < tokens.length) {
                    int value = Integer.parseInt(tokens[c].trim());
                    if (value == 0) {
                        tileMap[r][c] = 1;
                    } else {
                        tileMap[r][c] = value;
                    }
                } else {
                    tileMap[r][c] = 0;
                }
            }
        }
        System.out.println("Pomyślnie wczytano mapę CSV o wielkości: " + mapCols + "x" + mapRows);
    }
    public void startGameThread() {
        gameThread = new Thread(this);
        isRunning = true;
        gameThread.start();
    }
    @Override
    public void run() {
        double drawInterval = 1000000000.0 / 60;
        double delta = 0;
        long lastTime = System.nanoTime();
        while (isRunning) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;
            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }
    private void update() {

    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
    }
}