package btth;

public class StudentManager {
    private Student[] students;
    private int count;

    public StudentManager(int size) {
        students = new Student[size];
        count = 0;
    }

    public boolean themSinhVien(Student sv) {
        if (count >= students.length) {
            System.out.println(" Danh sách đã đầy!");
            return false;
        }
        if (timTheoMa(sv.getMaSV()) != -1) {
            System.out.println(" Mã sinh viên đã tồn tại!");
            return false;
        }
        students[count++] = sv;
        return true;
    }

    public void hienThiDanhSach() {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-10s %-6s %-10s%n",
                "Mã SV", "Họ tên", "Tuổi", "Giới tính", "ĐTB", "Xếp loại");
        for (int i = 0; i < count; i++) {
            students[i].hienThi();
        }
    }

    public int timTheoMa(String ma) {
        for (int i = 0; i < count; i++) {
            if (students[i].getMaSV().equalsIgnoreCase(ma)) {
                return i;
            }
        }
        return -1;
    }

    public void timTheoTen(String ten) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].getHoTen().toLowerCase().contains(ten.toLowerCase())) {
                students[i].hienThi();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sinh viên!");
        }
    }

    public boolean capNhat(String ma, String ten, int tuoi,
                           double toan, double ly, double hoa) {
        int index = timTheoMa(ma);
        if (index == -1) return false;

        students[index].setHoTen(ten);
        students[index].setTuoi(tuoi);
        students[index].setDiemToan(toan);
        students[index].setDiemLy(ly);
        students[index].setDiemHoa(hoa);
        return true;
    }

    public boolean xoa(String ma) {
        int index = timTheoMa(ma);
        if (index == -1) return false;

        for (int i = index; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        students[--count] = null;
        return true;
    }

    public void hienThiDiem(String ma) {
        int index = timTheoMa(ma);
        if (index == -1) {
            System.out.println("Không tìm thấy!");
            return;
        }
        Student sv = students[index];
        System.out.println("Điểm TB: " + sv.getDiemTB());
        System.out.println("Xếp loại: " + sv.getXepLoai());
    }

    public void sapXepTheoDiemGiam() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].getDiemTB() < students[j + 1].getDiemTB()) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    public void sapXepTheoTen() {
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++) {
                if (students[j].getHoTen()
                        .compareToIgnoreCase(students[min].getHoTen()) < 0) {
                    min = j;
                }
            }
            Student temp = students[i];
            students[i] = students[min];
            students[min] = temp;
        }
    }

    public void thongKe() {
        int gioi = 0, kha = 0, tb = 0, yeu = 0;
        Student max = students[0];
        Student min = students[0];
        double tong = 0;

        for (int i = 0; i < count; i++) {
            Student sv = students[i];
            tong += sv.getDiemTB();

            switch (sv.getXepLoai()) {
                case "Giỏi": gioi++; break;
                case "Khá": kha++; break;
                case "Trung bình": tb++; break;
                default: yeu++;
            }

            if (sv.getDiemTB() > max.getDiemTB()) max = sv;
            if (sv.getDiemTB() < min.getDiemTB()) min = sv;
        }

        System.out.println("Giỏi: " + gioi);
        System.out.println("Khá: " + kha);
        System.out.println("Trung bình: " + tb);
        System.out.println("Yếu: " + yeu);
        System.out.println("SV điểm cao nhất: " + max.getHoTen());
        System.out.println("SV điểm thấp nhất: " + min.getHoTen());
        System.out.printf("Điểm TB chung: %.2f%n", tong / count);
    }
}
