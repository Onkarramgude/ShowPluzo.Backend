package Show.Pluzo.com.Service;

import Show.Pluzo.com.Entity.Theater;
import java.util.List;

public interface TheaterService {
    Theater addTheater(Theater theater);
    List<Theater> getAllTheaters();
	List<Theater> findAllByIds(List<Long> theaterIds);
	List<String> getAllCities();
}
