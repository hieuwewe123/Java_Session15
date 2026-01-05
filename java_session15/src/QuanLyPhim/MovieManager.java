package QuanLyPhim;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MovieManager<T extends Movie> {
    private List<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
    }

    public boolean updateMovie(int id, T updatedMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == id) {
                movies.set(i, updatedMovie);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMovie(int id) {
        return movies.removeIf(movie -> movie.getId() == id);
    }

    public void displayAllMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống.");
            return;
        }
        for (T movie : movies) {
            System.out.println(movie);
        }
    }

    public void searchByTitle(String title) {
        List<T> results = movies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("Không tìm thấy phim");
        } else {
            results.forEach(System.out::println);
        }
    }

    public void filterByRating() {
        List<T> highRated = movies.stream()
                .filter(m -> m.getRating() > 8.0)
                .collect(Collectors.toList());

        if (highRated.isEmpty()) {
            System.out.println("Không có phim nào có rating > 8.0");
        } else {
            highRated.forEach(System.out::println);
        }
    }

    public T findById(int id) {
        for (T movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }
}
