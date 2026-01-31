package MovieTheaterTester;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;


class Movie{

    String title;
    String genre;
    int year;
    double avgRating;

    public Movie(String title, String genre, int year, double avgRating){
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.avgRating = avgRating;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s, %.2f", this.title, this.genre, this.year, this.avgRating);
    }

}

class ComparatorByGenreAndTitle implements Comparator<Movie>{
    @Override
    public int compare(Movie m1,Movie m2) {
        if (m1.genre.compareToIgnoreCase(m2.genre) == 0){
            return m1.title.compareToIgnoreCase(m2.title);
        }
        else{
            return m1.genre.compareToIgnoreCase(m2.genre);
        }
    }
}

class ComparatorByYearAndTitle implements Comparator<Movie>{
    @Override
    public int compare(Movie m1, Movie m2) {
       if (Integer.compare(m1.year, m2.year) == 0){
            return m1.title.compareToIgnoreCase(m2.title);
       }
       else{
           return Integer.compare(m1.year, m2.year);
       }
    }
}

class ComparatorByRatingAndTitle implements Comparator<Movie>{

    @Override
    public int compare(Movie m1, Movie m2) {
        if (Double.compare(m1.avgRating, m2.avgRating) == 0){
            return m1.title.compareToIgnoreCase(m2.title);
        }
        else{
            return Double.compare(m2.avgRating, m1.avgRating);
        }
    }
}

class MovieTheater<T>{

    ArrayList<Movie> movies;

    public MovieTheater(){
        movies = new ArrayList<>();
    }

    public void readMovies(InputStream is){
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));

        try {
            int n = 0;
            n = Integer.parseInt(reader.readLine());
            for (int i = 0; i < n; i++) {
                String movie_name = reader.readLine();
                String movie_genre = reader.readLine();
                int movie_year = Integer.parseInt(reader.readLine());
                List<String> ratings = new ArrayList<>();
                ratings = List.of(reader.readLine().split("\\s+"));
                double avg_movie_rating = 0;
                for (int j = 0; j < ratings.size(); j++) {
                    avg_movie_rating += Integer.parseInt(ratings.get(j));
                }
                avg_movie_rating = avg_movie_rating/ratings.size();

                Movie movie = new Movie(movie_name, movie_genre, movie_year, avg_movie_rating);
                movies.add(movie);
            }

        } catch (IOException e) {
            System.out.println("Error reading the movies: " + e.getMessage());
        }

    }

    public void printByGenreAndTitle(){
        movies.sort(new ComparatorByGenreAndTitle());
        for (Movie movie : movies){
            System.out.println(movie);
        }
    }

    public void printByYearAndTitle(){
        movies.sort(new ComparatorByYearAndTitle());
        for (Movie movie : movies){
            System.out.println(movie);
        }
    }

    public void printByRatingAndTitle(){
        movies.sort(new ComparatorByRatingAndTitle());
        for (Movie movie : movies){
            System.out.println(movie);
        }
    }

}

public class MovieTheaterTester {
    public static void main(String[] args) {
        MovieTheater mt = new MovieTheater();
        mt.readMovies(System.in);
        System.out.println("SORTING BY RATING");
        mt.printByRatingAndTitle();
        System.out.println("\nSORTING BY GENRE");
        mt.printByGenreAndTitle();
        System.out.println("\nSORTING BY YEAR");
        mt.printByYearAndTitle();
    }
}