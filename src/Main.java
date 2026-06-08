import java.util.Scanner;

public class Main {
    static BookManager manager = new BookManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== QUẢN LÝ SÁCH =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Cập nhật sách");
            System.out.println("3. Xóa sách");
            System.out.println("4. Tìm theo tác giả");
            System.out.println("5. Hiển thị tất cả");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1 -> themSach();
                case 2 -> capNhatSach();
                case 3 -> xoaSach();
                case 4 -> timTacGia();
                case 5 -> manager.listAllBooks();
                case 0 -> { System.out.println("Thoát."); return; }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    static void themSach() {
        String title = nhapKhongTrong("Tên sách: ");
        String author = nhapKhongTrong("Tác giả: ");
        int year = nhapSo("Năm xuất bản: ");
        double price = nhapDouble("Giá: ");
        manager.addBook(new Book(title, author, year, price));
    }

    static void capNhatSach() {
        int id = nhapSo("ID sách cần sửa: ");
        String title = nhapKhongTrong("Tên sách mới: ");
        String author = nhapKhongTrong("Tác giả mới: ");
        int year = nhapSo("Năm xuất bản mới: ");
        double price = nhapDouble("Giá mới: ");
        Book b = new Book(title, author, year, price);
        manager.updateBook(id, b);
    }

    static void xoaSach() {
        int id = nhapSo("ID sách cần xóa: ");
        manager.deleteBook(id);
    }

    static void timTacGia() {
        String author = nhapKhongTrong("Tên tác giả: ");
        manager.findBooksByAuthor(author);
    }

    static String nhapKhongTrong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Không được để trống!");
        }
    }

    static int nhapSo(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }

    static double nhapDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
            }
        }
    }
}