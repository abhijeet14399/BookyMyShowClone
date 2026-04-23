package com.bookmyshow.service.impl;
import com.bookmyshow.entity.Theatre;
import com.bookmyshow.repository.TheatreRepository;
import com.bookmyshow.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TheatreServiceImpl implements TheatreService {
    @Autowired
    private TheatreRepository theatreRepository;
    @Override
    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }
    @Override
    public Optional<Theatre> getTheatreById(Long id) {
        return theatreRepository.findById(id);
    }
    @Override
    public Theatre createTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    @Override
    public List<Theatre> createTheatreInBulk(List<Theatre> theatres) {
        return theatreRepository.saveAll(theatres);
    }

    @Override
    public Theatre updateTheatre(Long id, Theatre theatre) {
        theatre.setId(id);
        return theatreRepository.save(theatre);
    }
    @Override
    public void deleteTheatre(Long id) {
        theatreRepository.deleteById(id);
    }

    @Override
    public List<Theatre> getAllTheatresByLocation(String location) {
       List<Theatre> theatres=theatreRepository.getAllTheatresByLocation(location);
       return theatres;
    }
}
