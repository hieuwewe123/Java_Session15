package QuanLyMonHoc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SubjectManager<T extends Subject> {
    private List<T> subjects = new ArrayList<>();

    public void addSubject(T subject) {
        subjects.add(subject);
    }

    public boolean deleteSubject(String code) {
        return subjects.removeIf(s -> s.getCode().equalsIgnoreCase(code));
    }

    public void displayAll() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống.");
            return;
        }
        subjects.forEach(System.out::println);
    }

    public Optional<T> findByName(String name) {
        return subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst(); // findFirst để lấy môn đầu tiên khớp (có thể dùng findAny)
    }

    public List<T> filterByCreditsGreaterThan3() {
        return subjects.stream()
                .filter(s -> s.getCredits() > 3)
                .collect(Collectors.toList());
    }

    public Optional<T> findByCode(String code) {
        return subjects.stream()
                .filter(s -> s.getCode().equalsIgnoreCase(code))
                .findFirst();
    }
}
