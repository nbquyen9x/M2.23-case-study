import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerService service = CustomerService.getInstance();

        while (true) {
            System.out.println("\n--- QUẢN LÝ KHÁCH HÀNG ---");
            System.out.println("1. Them khach");
            System.out.println("2. Xem danh sach");
            System.out.println("3. Xoa khach");
            System.out.println("4. Thoat");
            System.out.print("Chon: ");

            int chon = sc.nextInt();
            sc.nextLine();

            if (chon == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Ten: ");
                String ten = sc.nextLine();
                Customer c = new Customer(id, ten);
                service.add(c);
            } else if (chon == 2) {
                service.showAll();
            } else if (chon == 3) {
                System.out.print("ID muon xoa: ");
                int idXoa = sc.nextInt();
                service.delete(idXoa);
            } else if (chon == 4) {
                break;
            } else {
                System.out.println("Nhap lai di!");
            }
        }
    }
}