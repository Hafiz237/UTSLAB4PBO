package Jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalVehicle = 0;
        double totalFeesFinal = 0;
        String choice;

        System.out.println("========= Welcome to ParkingChan =========");

        do {
            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
            String type = sc.next();
            Kendaraan k = new Kendaraan(type);

            System.out.print("Enter Duration (Manual/Time)          : ");
            String mode = sc.next();

            if (mode.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour)              : ");
                k.hitungDurasi(sc.nextInt());
            } else {
                System.out.print("Enter entry time                      : ");
                int entry = sc.nextInt();
                System.out.print("Enter exit time                       : ");
                int exit = sc.nextInt();
                k.hitungDurasi(entry, exit);
            }

            double fee = k.hitungTotalBiaya();

            // Parking Summary
            System.out.println("\n---- PARKING SUMMARY ----");
            System.out.println("Vehicle Type   : " + k.getJenis());
            System.out.println("Parking Time   : " + k.getDurasi() + " hour(s)");
            System.out.println("Total Fee      : Rp" + fee);

            // Akumulasi Laporan Akhir
            totalVehicle++;
            totalFeesFinal += fee;

            System.out.print("\nAdd another vehicle? (y/n): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("y"));

        // Final Report
        System.out.println("\n========= FINAL REPORT =========");
        System.out.println("Total Vehicle Final      : " + totalVehicle);
        System.out.println("Total Parking Fees Final : Rp" + totalFeesFinal);
        System.out.println("Thank You.....");

        sc.close();
    }
}
