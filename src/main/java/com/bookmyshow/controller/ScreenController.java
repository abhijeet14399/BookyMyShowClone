package com.bookmyshow.controller;

import com.bookmyshow.entity.Screen;
import com.bookmyshow.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/screens")
public class ScreenController {

    @Autowired
    private ScreenService screenService;

    @GetMapping
    public ResponseEntity<List<Screen>> getAllScreens() {
        List<Screen> screen=screenService.getAllScreens();
        return ResponseEntity.ok().body(screen);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Screen>> getScreenById(@PathVariable Long id) {

        Optional<Screen> s=screenService.getScreenById(id);

        return ResponseEntity.status(200).body(s);

    }

    @PostMapping
    public ResponseEntity<Screen> createScreen(@Valid @RequestBody Screen screen) {

        screenService.createScreen(screen);
        return ResponseEntity.ok().body(screen);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Screen> updateScreen(@PathVariable Long id, @RequestBody Screen screen) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScreen(@PathVariable Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}

