public class TicTacToe {
    String[] board = new String[9]; // defines the board size
    int x = 1;

    public TicTacToe() {
        board = new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    }

        public void printBoard() {
            System.out.println();
            for (int i = 0; i < 3; i++) {
                System.out.print("\t" + board[i]);
            }
            System.out.println();
            for (int i = 3; i < 6; i++) {
                System.out.print("\t" + board[i]);
            }
            System.out.println();
            for (int i = 6; i < 9; i++) {
                System.out.print("\t" + board[i]);
            }
            System.out.println();
        }

}
