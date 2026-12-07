package com.cfs.BookMyShowBE.controller;

import com.cfs.BookMyShowBE.entity.Theatre;
import com.cfs.BookMyShowBE.service.TheatreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theatres")
public class TheatreController {
    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @PostMapping
    public ResponseEntity<Theatre> addTheatre(@RequestBody Theatre theatre){
        return ResponseEntity.ok(theatreService.addTheatre(theatre));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Theatre> getTheatreById(@PathVariable Long id){
        return theatreService.getTheatreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<List<Theatre>> getAllTheatres(){
        return ResponseEntity.ok(theatreService.getAllTheatres());
    }
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Theatre>> getTheatresByCity(@PathVariable String city){
        return ResponseEntity.ok(theatreService.getTheatresByCity(city));
    }
    @GetMapping("/search")
    public ResponseEntity<List<Theatre>> searchTheatresByName(
            @RequestParam String name ){
        return ResponseEntity.ok(theatreService.searchTheatresByName(name));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Theatre> updateTheatre(
            @PathVariable Long id ,
            @RequestBody Theatre theatre){
        return ResponseEntity.ok(theatreService.updateTheatre(id,theatre));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheatre(@PathVariable Long id ){
        theatreService.deleteTheatre(id);
        return ResponseEntity.noContent().build();
    }

}
