package theater;

import customer.Customer;
import movie.Movie;

public class MovieTheater {
    private Branch branch;
    private Movie movie;

    public MovieTheater(Branch branch, Movie movie) {
        this.branch = branch;
        this.movie = movie;
    }

    public void watchMovie(Customer customer) {
        System.out.println(customer.getName() + " 님이 "
                + branch.getLocation() + " 지점에서 "
                + movie.getTitle() + " 영화를 관람합니다. "
                + "(상영시간: " + movie.getDuration() + "분)");
    }
}
