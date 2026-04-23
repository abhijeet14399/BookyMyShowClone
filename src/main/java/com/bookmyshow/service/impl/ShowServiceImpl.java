package com.bookmyshow.service.impl;
import com.bookmyshow.entity.Show;
import com.bookmyshow.repository.ShowRepository;
import com.bookmyshow.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class ShowServiceImpl implements ShowService {
    @Autowired
    private ShowRepository showRepository;
    @Override
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }
    @Override
    public Optional<Show> getShowById(Long id) {
        return showRepository.findById(id);
    }
    @Override
    public Show createShow(Show show) {
        return showRepository.save(show);
    }
    @Override
    public Show updateShow(Long id, Show show) {
        show.setId(id);
        return showRepository.save(show);
    }
    @Override
    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }
}
