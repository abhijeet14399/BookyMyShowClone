package com.bookmyshow.service.impl;

import com.bookmyshow.entity.Screen;
import com.bookmyshow.entity.Theatre;
import com.bookmyshow.exception.ScreenNotFoundException;
import com.bookmyshow.exception.TheatreNotFoundException;
import com.bookmyshow.repository.ScreenRepository;
import com.bookmyshow.repository.TheatreRepository;
import com.bookmyshow.service.ScreenService;
import com.bookmyshow.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ScreenServiceImpl implements ScreenService {

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreRepository theatreRepository;
    @Override
    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    @Override
    public Optional<Screen> getScreenById(Long id) {
        Optional<Screen> s = screenRepository.findById(id);
        if (!s.isPresent()) {
            throw new ScreenNotFoundException("Screen does not present with id " + id);
        }
        return s;
    }

    @Override
    public Screen createScreen(Screen screen) {

        Screen screen1=new Screen();

        if(screen.getTheatre()!=null && screen.getTheatre().getId()!=null){
            Optional<Theatre> t = theatreRepository.findById(screen.getTheatre().getId());
            boolean isPresent=t.isPresent()?t.get()!=null:false;
            if(screen.getTheatre().getId()!=null && isPresent){
                screen1.setName(screen.getName());
                // associate managed theatre entity and persist
                screen1.setTheatre(t.get());
                return screenRepository.save(screen1);
            }
            else {
                throw new TheatreNotFoundException("Theatre does not exist with this id  " +screen.getTheatre().getId());
            }

        }
        // if no theatre provided, persist provided screen as-is
        return screenRepository.save(screen);
    }

    @Override
    public Screen updateScreen(Long id, Screen screen) {
        screen.setId(id);
        return screenRepository.save(screen);
    }

    @Override
    public void deleteScreen(Long id) {
        screenRepository.deleteById(id);
    }
}

