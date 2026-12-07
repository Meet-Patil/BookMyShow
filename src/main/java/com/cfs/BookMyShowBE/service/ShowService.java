
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Show;
import com.cfs.BookMyShowBE.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService {

    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    // 1. Add Show
    public Show addShow(Show show) {
        return showRepository.save(show);
    }

    // 2. Get Show By ID
    public Optional<Show> getShowById(Long id) {
        return showRepository.findById(id);
    }

    // 3. Get All Shows
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    // 4. Get Shows By Movie ID
    public List<Show> getShowsByMovieId(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }

    // 5. Get Shows By Screen ID
    public List<Show> getShowsByScreenId(Long screenId) {
        return showRepository.findByScreenId(screenId);
    }

    // 6. Get Shows By Movie And Screen
    public List<Show> getShowsByMovieAndScreen(Long movieId, Long screenId) {
        return showRepository.findByMovieIdAndScreenId(movieId, screenId);
    }

    // 7. Update Show
    public Show updateShow(Long id, Show updatedShow) {
        Show existingShow = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        existingShow.setMovie(updatedShow.getMovie());
        existingShow.setScreen(updatedShow.getScreen());
        existingShow.setStartTime(updatedShow.getStartTime());
        existingShow.setEndTime(updatedShow.getEndTime());
        existingShow.setTicketPrice(updatedShow.getTicketPrice());

        return showRepository.save(existingShow);
    }

    // 8. Delete Show
    public void deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        showRepository.delete(show);
    }
}
