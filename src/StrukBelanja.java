import java.util.Scanner;

public class StrukBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama barang 1   : ");
        String nama1 = input.nextLine();
        System.out.print("Harga satuan    : ");
        int harga1 = Integer.parseInt(input.nextLine());
        System.out.print("Jumlah          : ");
        int jumlah1 = Integer.parseInt(input.nextLine());
    }
}