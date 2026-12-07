
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Screen;
import com.cfs.BookMyShowBE.repository.ScreenRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;

    public ScreenService(ScreenRepository screenRepository) {
        this.screenRepository = screenRepository;
    }

    // 1. Add Screen
    public Screen addScreen(Screen screen) {
        return screenRepository.save(screen);
    }

    // 2. Get Screen By ID
    public Optional<Screen> getScreenById(Long id) {
        return screenRepository.findById(id);
    }

    // 3. Get All Screens
    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    // 4. Get Screens By Theatre ID
    public List<Screen> getScreensByTheatreId(Long theatreId) {
        return screenRepository.findByTheatreId(theatreId);
    }

    // 5. Update Screen
    public Screen updateScreen(Long id, Screen updatedScreen) {
        Screen existingScreen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        existingScreen.setName(updatedScreen.getName());
        existingScreen.setTotalSeats(updatedScreen.getTotalSeats());
        existingScreen.setTheatre(updatedScreen.getTheatre());

        return screenRepository.save(existingScreen);
    }

    // 6. Delete Screen
    public void deleteScreen(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        screenRepository.delete(screen);
    }
}
