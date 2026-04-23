package com.bookmyshow.service;

import com.bookmyshow.entity.Theatre;
import java.util.List;
import java.util.Optional;

public interface TheatreService {
    List<Theatre> getAllTheatres();
    Optional<Theatre> getTheatreById(Long id);
    Theatre createTheatre(Theatre theatre);
    List<Theatre> createTheatreInBulk(List<Theatre> theatres);
    Theatre updateTheatre(Long id, Theatre theatre);
    void deleteTheatre(Long id);

    List<Theatre> getAllTheatresByLocation(String location);
}

