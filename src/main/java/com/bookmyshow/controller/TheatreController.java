package com.bookmyshow.controller;
import com.bookmyshow.entity.Theatre;
import com.bookmyshow.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/theatres")
public class TheatreController {
    @Autowired
    private TheatreService theatreService;
    @GetMapping
    public ResponseEntity<List<Theatre>> getAllTheatres() {
        List<Theatre> theatres = theatreService.getAllTheatres();
        return ResponseEntity.ok(theatres);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Theatre>> getTheatreById(@PathVariable Long id) {
        Optional<Theatre> theatre = theatreService.getTheatreById(id);
        return ResponseEntity.ok(theatre);
    }
    @PostMapping
    public ResponseEntity<Theatre> createTheatre(@RequestBody Theatre theatre) {
        Theatre createdTheatre = theatreService.createTheatre(theatre);
        return ResponseEntity.ok(createdTheatre);
    }

    @PostMapping("/updateInBulk")
    public ResponseEntity<List<Theatre>> createTheatreInBulk(@RequestBody List<Theatre> theatre) {
        List<Theatre> createdTheatre = theatreService.createTheatreInBulk(theatre);
        return ResponseEntity.ok(createdTheatre);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Theatre> updateTheatre(@PathVariable Long id, @RequestBody Theatre theatre) {
        Theatre updatedTheatre = theatreService.updateTheatre(id, theatre);
        return ResponseEntity.ok(updatedTheatre);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheatre(@PathVariable Long id) {
        theatreService.deleteTheatre(id);
        return ResponseEntity.ok().build();
    }

    //@Cacheable(value="theatresByLocation",key="#locationName")
    @GetMapping("/location/{name}")
    public ResponseEntity<List<Theatre>> getTheatresByLocation(@PathVariable("name") String locationName){

        List<Theatre> list=theatreService.getAllTheatresByLocation(locationName);
        return ResponseEntity.ok(list);

    }
}
