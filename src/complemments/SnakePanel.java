package complemments.SnakePanel;

import javax.swing.*;
import java.awt.*;


public class SnakePanel extends JPanel {
    private final JTextArea area = new JTextArea();

    public SnakePanel(PlayerInput input, int cols, int filas, int tamFuente) {
        area.setEditable(false);
        area.setFocusable(true);
        area.setBackground(Color.BLACK);
        area.setForeground(Color.WHITE);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, tamFuente));
        area.setColumns(cols);
        area.setRows(filas);
        area.addKeyListener(input);

        setLayout(new BorderLayout());
        add(area, BorderLayout.CENTER);
    }

    public void mostrar(JFrame frame) {
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        area.requestFocusInWindow();
    }

    public void imprimir(String frameTexto) {
        area.setText(frameTexto);
    }

    public void printGameOver () {
        String gameOver = """
                 _____                        _____                
                |  __ \\                      |  _  |               
                | |  \\/ __ _ _ __ ___   ___  | | | |_   _____ _ __ 
                | | __ / _` | '_ ` _ \\ / _ \\ | | | \\ \\ / / _ \\ '__|
                | |_\\ \\ (_| | | | | | |  __/ \\ \\_/ /\\ V /  __/ |   
                 \\____/\\__,_|_| |_| |_|\\___|  \\___/  \\_/ \\___|_|   
                """;;
        imprimir(gameOver);
    }
}