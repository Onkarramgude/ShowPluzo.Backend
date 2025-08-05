package Show.Pluzo.com.Dao;
import Show.Pluzo.com.Entity.Movies;
import Show.Pluzo.com.Service.MovieService;
import Show.Pluzo.com.repository.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;

import java.beans.Transient;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MovieDao implements MovieService {

    @Autowired
    private MovieRepo movieRepo;

    @Override
    @Transient
    public Movies saveMovie(Movies movie) {
        return movieRepo.save(movie);
    }

    @Override
    public List<Movies> getAllMovies() {
        return movieRepo.findAll();
    }


    @Transactional
    @Override
    public boolean deleteMovie(Long id) {
        Optional<Movies> optionalMovie = movieRepo.findById(id);
        if (optionalMovie.isPresent()) {
            Movies movie = optionalMovie.get();

            // Clear the associations to break foreign key links
            movie.setTheaters(new ArrayList<>());
            movie.setShowTimes(new ArrayList<>());

            movieRepo.save(movie); // Persist changes first

            movieRepo.deleteById(id); // Now delete
            return true;
        }
        return false;
    }




    @Override
    public void deleteMovieById(Long id) {
        movieRepo.deleteById(id);
    }

    @Override
    public Optional<Movies> getMovieById(Long id) {
        return movieRepo.findById(id);
    }

    @Override
    public void deleteAllMovies() {
        movieRepo.deleteAll();
    }

    @Override
    public Optional<Movies> findById(Long id) {
        return movieRepo.findById(id);
    }

    @Override
    public void save(Movies existingMovie) {
        movieRepo.save(existingMovie);
    }
    
}
