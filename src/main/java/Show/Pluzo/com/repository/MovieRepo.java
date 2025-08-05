package Show.Pluzo.com.repository;

import Show.Pluzo.com.Entity.Movies;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepo extends JpaRepository<Movies, Long> {
    Movies findByTitle(String title);
}
