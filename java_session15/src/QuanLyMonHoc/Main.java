package QuanLyMonHoc;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static SubjectManager<Subject> manager = new SubjectManager<>();
    private static Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== QUẢN LÝ MÔN HỌC ===");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học mới");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học có tín chỉ > 3");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = safeReadInt();

            switch (choice) {
                case 1 -> manager.displayAll();
                case 2 -> addSubject();
                case 3 -> deleteSubject();
                case 4 -> searchByName();
                case 5 -> filterByCredits();
                case 6 -> {
                    System.out.println("Tạm biệt!");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addSubject() {
        System.out.print("Nhập mã môn học (code): ");
        String code = sc.nextLine().trim();

        if (manager.findByCode(code).isPresent()) {
            System.out.println("Mã môn học đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên môn học: ");
        String name = sc.nextLine().trim();

        int credits = safeReadCredits();

        LocalDate startDate = safeReadDate();

        Subject subject = new Subject(code, name, credits, startDate);
        manager.addSubject(subject);
        System.out.println("Thêm môn học thành công!");
    }

    private static void deleteSubject() {
        System.out.print("Nhập mã môn học cần xóa: ");
        String code = sc.nextLine().trim();

        if (manager.deleteSubject(code)) {
            System.out.println("Xóa môn học thành công!");
        } else {
            System.out.println("Không tìm thấy môn học với mã: " + code);
        }
    }

    private static void searchByName() {
        System.out.print("Nhập tên môn học cần tìm: ");
        String name = sc.nextLine().trim();

        manager.findByName(name)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Không có môn học phù hợp")
                );
    }

    private static void filterByCredits() {
        var filtered = manager.filterByCreditsGreaterThan3();
        if (filtered.isEmpty()) {
            System.out.println("Không có môn học nào có tín chỉ > 3");
        } else {
            System.out.println("Các môn học có tín chỉ > 3:");
            filtered.forEach(System.out::println);
        }
    }


    private static int safeReadInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên hợp lệ: ");
            }
        }
    }

    private static int safeReadCredits() {
        while (true) {
            System.out.print("Nhập số tín chỉ (1-10): ");
            try {
                int credits = Integer.parseInt(sc.nextLine().trim());
                if (credits < 1 || credits > 10) {
                    throw new InvalidCreditsException("Số tín chỉ phải từ 1 đến 10!");
                }
                return credits;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            } catch (InvalidCreditsException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static LocalDate safeReadDate() {
        while (true) {
            System.out.print("Nhập ngày bắt đầu (yyyy-MM-dd): ");
            String input = sc.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Định dạng ngày không đúng! Vui lòng nhập lại theo định dạng yyyy-MM-dd");
            }
        }
    }
}
