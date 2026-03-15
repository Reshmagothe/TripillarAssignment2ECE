package Module9;

public class NQueen {
        static int N = 4;
        static int board[][] = new int[N][N];

        static boolean isSafe(int r, int c) {
            for (int i = 0; i < r; i++)
                if (board[i][c] == 1) return false;

            for (int i=r-1,j=c-1; i>=0 && j>=0; i--,j--)
                if (board[i][j] == 1) return false;

            for (int i=r-1,j=c+1; i>=0 && j<N; i--,j++)
                if (board[i][j] == 1) return false;

            return true;
        }

        static void place(int r) {
            if (r == N) {
                for (int i=0;i<N;i++){
                    for (int j=0;j<N;j++)
                        System.out.print(board[i][j]+" ");
                    System.out.println();
                }
                System.out.println();
                return;
            }

            for (int c=0;c<N;c++){
                if (isSafe(r,c)){
                    board[r][c]=1;
                    place(r+1);
                    board[r][c]=0;
                }
            }
        }

        public static void main(String[] args) {
            place(0);
        }
}