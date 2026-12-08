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
        System.out.print("Nama barang 2   : ");
        String nama2 = input.nextLine();
        System.out.print("Harga satuan    : ");
        int harga2 = Integer.parseInt(input.nextLine());
        System.out.print("Jumlah          : ");
        int jumlah2 = Integer.parseInt(input.nextLine());

        System.out.print("Nama barang 3   : ");
        String nama3 = input.nextLine();
        System.out.print("Harga satuan    : ");
        int harga3 = Integer.parseInt(input.nextLine());
        System.out.print("Jumlah          : ");
        int jumlah3 = Integer.parseInt(input.nextLine());

        int subtotal1 = harga1 * jumlah1;
        int subtotal2 = harga2 * jumlah2;
        int subtotal3 = harga3 * jumlah3;
        int totalBelanja = subtotal1 + subtotal2 + subtotal3;

        System.out.print("Uang dibayar    : ");
        int uangDibayar = Integer.parseInt(input.nextLine());
        int kembalian = uangDibayar - totalBelanja;

        System.out.println();
        System.out.println("===== STRUK BELANJA =====");
        System.out.println(nama1 + "   " + jumlah1 + " x " + harga1 + "  = " + subtotal1);
        System.out.println(nama2 + "   " + jumlah2 + " x " + harga2 + "  = " + subtotal2);
        System.out.println(nama3 + "   " + jumlah3 + " x " + harga3 + "  = " + subtotal3);
        System.out.println("-------------------------");
        System.out.println("Total belanja          = " + totalBelanja);
        System.out.println("Uang dibayar           = " + uangDibayar);
        System.out.println("Kembalian              = " + kembalian);
        input.close();
    }
}