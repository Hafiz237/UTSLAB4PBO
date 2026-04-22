package Jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LotreBoard game = new LotreBoard();
        boolean isRunning = true;

        System.out.println("Welcome to E-Lottery Gosok");
        game.displayBoard();

        while (isRunning) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int baris = input.nextInt();
            int kolom = input.nextInt();

            // Proses tebakan
            boolean aman = game.guess(baris, kolom);

            if (!aman) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                game.displayBoard();
                isRunning = false;
            } else {
                if (game.isWin()) {
                    System.out.println("Selamat! Anda berhasil membuka semua kotak aman!");
                    game.displayBoard();
                    isRunning = false;
                } else {
                    game.displayBoard();
                }
            }
        }

        System.out.println("Terima kasih telah bermain!");
        input.close();
    }
}
