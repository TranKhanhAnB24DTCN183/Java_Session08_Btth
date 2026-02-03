package btth;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager(100);
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Cập nhật");
            System.out.println("5. Xóa");
            System.out.println("6. Tính điểm & xếp loại");
            System.out.println("7. Sắp xếp");
            System.out.println("8. Thống kê");
            System.out.println("9. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Mã SV: ");
                    String ma = sc.nextLine();
                    System.out.print("Họ tên: ");
                    String ten = sc.nextLine();
                    System.out.print("Tuổi: ");
                    int tuoi = Integer.parseInt(sc.nextLine());
                    System.out.print("Giới tính: ");
                    String gt = sc.nextLine();
                    System.out.print("Toán: ");
                    double toan = Double.parseDouble(sc.nextLine());
                    System.out.print("Lý: ");
                    double ly = Double.parseDouble(sc.nextLine());
                    System.out.print("Hóa: ");
                    double hoa = Double.parseDouble(sc.nextLine());

                    Student sv = new Student(ma, ten, tuoi, gt, toan, ly, hoa);
                    System.out.println(manager.themSinhVien(sv)
                            ? "Thêm thành công"
                            : " Thêm thất bại");
                    break;

                case 2:
                    manager.hienThiDanhSach();
                    break;

                case 3:
                    System.out.print("Nhập tên cần tìm: ");
                    manager.timTheoTen(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Nhập mã SV cần cập nhật: ");
                    String m = sc.nextLine();
                    System.out.print("Tên mới: ");
                    String t = sc.nextLine();
                    System.out.print("Tuổi mới: ");
                    int tu = Integer.parseInt(sc.nextLine());
                    System.out.print("Toán: ");
                    double dt = Double.parseDouble(sc.nextLine());
                    System.out.print("Lý: ");
                    double dl = Double.parseDouble(sc.nextLine());
                    System.out.print("Hóa: ");
                    double dh = Double.parseDouble(sc.nextLine());

                    System.out.println(manager.capNhat(m, t, tu, dt, dl, dh)
                            ? " Cập nhật thành công"
                            : " Không tìm thấy SV");
                    break;

                case 5:
                    System.out.print("Nhập mã SV cần xóa: ");
                    System.out.println(manager.xoa(sc.nextLine())
                            ? " Đã xóa"
                            : " Không tìm thấy");
                    break;

                case 6:
                    System.out.print("Nhập mã SV: ");
                    manager.hienThiDiem(sc.nextLine());
                    break;

                case 7:
                    System.out.println("1. Theo điểm giảm");
                    System.out.println("2. Theo tên A-Z");
                    int s = Integer.parseInt(sc.nextLine());
                    if (s == 1) manager.sapXepTheoDiemGiam();
                    else manager.sapXepTheoTen();
                    break;

                case 8:
                    manager.thongKe();
                    break;
            }
        } while (choice != 9);

        System.out.println(" Thoát chương trình!");
    }
}

