package complements;

import javax.swing.*;
import java.awt.*;


public class SnakePanel extends JPanel {
    private final JTextArea area = new JTextArea();

    public SnakePanel(int cols, int filas, int tamFuente) {
        area.setEditable(false);
        area.setFocusable(true);
        area.setBackground(Color.BLACK);
        area.setForeground(Color.WHITE);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, tamFuente));
        area.setColumns(cols);
        area.setRows(filas);
        area.addKeyListener(new PlayerInput());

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
        //area.setColumns(30);
        //area.setRows(14);

        String gameOver = """
                  _____                         
                 |  __ \\                       
                 | |  \\/ __ _ _ __ ___   ___   
                 | | __ / _` | '_ ` _ \\ / _ \\ 
                 | |_\\ \\ (_| | | | | | |  __/ 
                  \\____/\\__,_|_| |_| |_|\\___|
                  _____ 
                 |  _  |
                 | | | |_   _____ _ __      
                 | | | \\ \\ / / _ \\ '__|  
                 \\ \\_/ /\\ V /  __/ |     
                  \\___/  \\_/ \\___|_|     
                """;;
        imprimir(gameOver);
    }
}