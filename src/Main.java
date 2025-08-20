import customer.Customer;
import movie.Movie;
import theater.Branch;
import theater.MovieTheater;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 손님 이름 입력
        System.out.print("손님 이름을 입력하세요: ");
        String customerName = scanner.nextLine();

        // 영화 제목 입력
        System.out.print("영화 제목을 입력하세요: ");
        String movieTitle = scanner.nextLine();

        // 영화 상영시간 입력
        System.out.print("영화 상영시간(분)을 입력하세요: ");
        int duration = scanner.nextInt();
        scanner.nextLine(); // 버퍼 비우기

        // 지점명 입력
        System.out.print("영화관 지점을 입력하세요: ");
        String branchName = scanner.nextLine();

        // 객체 생성
        Customer customer = new Customer(customerName);
        Movie movie = new Movie(movieTitle, duration);
        Branch branch = new Branch(branchName);
        MovieTheater theater = new MovieTheater(branch, movie);

        // 영화 관람 출력
        theater.watchMovie(customer);

        scanner.close();
    }
}
