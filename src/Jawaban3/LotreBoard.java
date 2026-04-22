package Jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board = new char[4][5];
    private boolean[][] revealed = new boolean[4][5];
    private int[][] data = new int[4][5]; // 0 = aman, 1 = bom
    private int kotakAmanTerbuka = 0;
    private final int TOTAL_AMAN = 18;

    public LotreBoard() {
        // Inisialisasi awal
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0;
            }
        }
        generateBoard();
    }

    // Menghasilkan 2 bom di posisi acak
    public void generateBoard() {
        Random rand = new Random();
        int bomDiletakkan = 0;
        while (bomDiletakkan < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);
            if (data[r][c] == 0) {
                data[r][c] = 1; // Pasang bom
                bomDiletakkan++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        // Validasi input di luar jangkauan
        if (row < 0 || row > 3 || col < 0 || col > 4) {
            System.out.println("Koordinat di luar papan!");
            return true;
        }

        // Cek jika kotak sudah pernah dibuka
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            board[row][col] = 'X'; // Simbol Bom
            return false;
        } else {
            board[row][col] = '0'; // Simbol Aman
            kotakAmanTerbuka++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isWin() {
        return kotakAmanTerbuka == TOTAL_AMAN;
    }
}
