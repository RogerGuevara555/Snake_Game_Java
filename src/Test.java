import logic.*;

// Esta clase es solo para hacer pruebas

public class Test {
    public static void main(String[] args) {

        Snake snake = new Snake();
        Board board = new Board(20,20, snake);
        System.out.println(snake.getCoords());
        snake.walk(true);
        System.out.println(snake.getCoords());

    }
}
