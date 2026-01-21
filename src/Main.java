import enums.Genre;
import models.Movie;
import service.MovieService;
import service.serviceImpl.MovieServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MovieService movieService = new MovieServiceImpl();

    boolean isTrue = true;

    while (isTrue){

    System.out.println("""
             1. create Movie
             2. get All Movie
             3. get By Id
             4. update Movie
             5. delete Movie
             6. Exit
             """);

    System.out.println("Choose command: ");

    int choice = new Scanner(System.in).nextInt();
    switch (choice){
        case 1: {
            Movie movie = new Movie();
            System.out.println("Write id");
            movie.setId(new Scanner(System.in).nextInt());
            System.out.println("Write name: ");
            movie.setName(new Scanner(System.in).nextLine());
            System.out.println("Write director: ");
            movie.setDirector(new Scanner(System.in).nextLine());
            System.out.println("Write country: ");
            movie.setCounty(new Scanner(System.in).nextLine());
            System.out.println("Write release date: ");
            movie.setReleaseDate(LocalDate.parse(new Scanner(System.in).nextLine()));
            System.out.println("Write Gender: ");
            movie.setGenre(Genre.valueOf(new Scanner(System.in).nextLine()));

            movieService.createMovie(movie);

        }break;
        case 2: {
            System.out.println(Arrays.toString(movieService.getAllMovies()));

        }break;
        case 3: {
            System.out.println("Izdoo kerek");
            System.out.println(movieService.getMovieById(new Scanner(System.in).nextLong()));
        } break;
        case 6: {
       isTrue =false;

    }

    }
}
}
