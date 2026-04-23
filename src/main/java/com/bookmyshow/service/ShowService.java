package com.bookmyshow.service;

import com.bookmyshow.entity.Show;
import java.util.List;
import java.util.Optional;

public interface ShowService {
    List<Show> getAllShows();
    Optional<Show> getShowById(Long id);
    Show createShow(Show show);
    Show updateShow(Long id, Show show);
    void deleteShow(Long id);
}

