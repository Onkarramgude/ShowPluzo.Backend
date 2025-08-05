package Show.Pluzo.com.repository;

import Show.Pluzo.com.Entity.Theater;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterRepo extends JpaRepository<Theater, Long> {
	
	@Query("SELECT DISTINCT t.city FROM Theater t")
	List<String> findAllCities();
}
