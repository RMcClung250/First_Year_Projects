import java.util.Scanner;

public class MagicSquare {
    private int[][] square;
    private int n;

    public MagicSquare(int n) {
        this.n = n;
        this.square = new int[n][n];
    }

    public void generateMagicSquare() {
        int x = 0; 
        int y = n / 2; 

        for (int i = 1; i <= n * n; i++) {
            square[x][y] = i; // Insert the number

            // Calculate the next position
            int newX = (x - 1 + n) % n; // Move up (wrap around)
            int newY = (y - 1 + n) % n; // Move left (wrap around)

            // Check if the new position is already filled
            if (square[newX][newY] != 0) {
                // If filled, move down instead
                x = (x + 1) % n; // Move down (wrap around)
            } else {
                // If not filled, move to the new position
                x = newX;
                y = newY;
            }
        }
    }

    public void displayMagicSquare() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%2d ", square[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        while (true){
            System.out.print("Enter an odd integer for the size of the magic square: ");
            n = scanner.nextInt();

            if (n % 2 == 0) {
                System.out.println("Please enter an odd integer.");
            } else {
                break;
            }
        }
        
        MagicSquare magicSquare = new MagicSquare(n);
        magicSquare.generateMagicSquare();
        magicSquare.displayMagicSquare();
    }
}