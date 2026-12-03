import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Number of movies: ");
    int n = in.nextInt();
    in.nextLine();
    if (n <= 0) {
      System.out.println("The number must be positive.");
      return;
    }
    Movie[] movies = new Movie[n];
    for (int i = 0; i < n; i++) {
      System.out.println("Movie " + i);
      System.out.print("Title: ");
      String title = in.nextLine();
      System.out.print("Director: ");
      String director = in.nextLine();
      System.out.print("Rating (0 to 10): ");
      double rating = in.nextDouble();
      in.nextLine();
      if (rating < 0 || rating > 10) {
        System.out.println("Invalid rating.");
        return;
      }
      movies[i] = new Movie(title, director, rating);
    }
    System.out.print("Movie index (0 to " + (n - 1) + "): ");
    int index = in.nextInt();
    if (index < 0 || index >= n) {
      System.out.println("Invalid index.");
      return;
    }
    System.out.print("New rating (0 to 10): ");
    double rating = in.nextDouble();
    if (rating < 0 || rating > 10) {
      System.out.println("Invalid rating.");
      return;
    }
    movies[index].updateRating(rating);
    for (int i = 0; i < n; i++) {
      System.out.println("Title: " + movies[i].getMovieTitle()
          + ", Director: " + movies[i].getDirector()
          + ", Rating: " + movies[i].getRating()
          + ", Recommended: " + movies[i].isRecommended());
    }
  }
}
