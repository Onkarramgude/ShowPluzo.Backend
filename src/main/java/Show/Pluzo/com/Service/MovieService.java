package Show.Pluzo.com.Service;

import java.util.List;
import java.util.Optional;

import Show.Pluzo.com.Entity.Movies;

public interface MovieService {
    Movies saveMovie(Movies movie);
    List<Movies> getAllMovies();
    boolean deleteMovie(Long id);
	void deleteMovieById(Long id);
	Optional<Movies> getMovieById(Long id);
	void deleteAllMovies();
	Optional<Movies> findById(Long id);
	void save(Movies existingMovie);
	  
}

