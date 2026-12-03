public class Movie {
  private String movieTitle;
  private String director;
  private double rating;

  public Movie() {
    this("Unknown", "Unknown", 0);
  }

  public Movie(String movieTitle, String director, double rating) {
    this.movieTitle = movieTitle;
    this.director = director;
    this.rating = rating;
  }

  public String getMovieTitle() {
    return movieTitle;
  }

  public String getDirector() {
    return director;
  }

  public double getRating() {
    return rating;
  }

  public void updateRating(double newRating) {
    rating = newRating;
  }

  public boolean isRecommended() {
    return rating >= 7.5;
  }
}
