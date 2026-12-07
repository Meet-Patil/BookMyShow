package com.cfs.BookMyShowBE.controller;

import com.cfs.BookMyShowBE.entity.Show;
import com.cfs.BookMyShowBE.service.ShowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    public ResponseEntity<Show> addShow(@RequestBody Show show) {
        return ResponseEntity.ok(showService.addShow(show));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Long id) {
        return showService.getShowById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Show>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowsByMovieId(
            @PathVariable Long movieId) {
        return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<Show>> getShowsByScreenId(
            @PathVariable Long screenId) {
        return ResponseEntity.ok(showService.getShowsByScreenId(screenId));
    }

    @GetMapping("/movie/{movieId}/screen/{screenId}")
    public ResponseEntity<List<Show>> getShowsByMovieAndScreen(
            @PathVariable Long movieId,
            @PathVariable Long screenId) {
        return ResponseEntity.ok(
                showService.getShowsByMovieAndScreen(movieId, screenId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Show> updateShow(
            @PathVariable Long id,
            @RequestBody Show show) {
        return ResponseEntity.ok(showService.updateShow(id, show));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.noContent().build();
    }
}
