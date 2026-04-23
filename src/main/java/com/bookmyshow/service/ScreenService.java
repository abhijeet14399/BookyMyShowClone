package com.bookmyshow.service;

import com.bookmyshow.entity.Screen;
import java.util.List;
import java.util.Optional;

public interface ScreenService {
    List<Screen> getAllScreens();
    Optional<Screen> getScreenById(Long id);
    Screen createScreen(Screen screen);
    Screen updateScreen(Long id, Screen screen);
    void deleteScreen(Long id);
}

