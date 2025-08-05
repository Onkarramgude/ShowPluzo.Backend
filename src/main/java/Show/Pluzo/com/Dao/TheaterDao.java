package Show.Pluzo.com.Dao;

import Show.Pluzo.com.Entity.Theater;
import Show.Pluzo.com.Service.TheaterService;
import Show.Pluzo.com.repository.TheaterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheaterDao implements TheaterService {

    @Autowired
    private TheaterRepo theaterRepo;

    @Override
    public Theater addTheater(Theater theater) {
        return theaterRepo.save(theater);
    }

    @Override
    public List<Theater> getAllTheaters() {
        return theaterRepo.findAll();
    }

    @Override
    public List<Theater> findAllByIds(List<Long> theaterIds) {
        return theaterRepo.findAllById(theaterIds);
    }
	@Override
	public List<String> getAllCities() {
	    return theaterRepo.findAllCities();
	}
}
