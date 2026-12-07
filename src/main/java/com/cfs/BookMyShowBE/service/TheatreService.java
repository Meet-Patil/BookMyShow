package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Theatre;
import com.cfs.BookMyShowBE.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    //1.Add Theatre
    public Theatre addTheatre(Theatre theatre){
        return theatreRepository.save(theatre);
    }
    //2.Get Theatre by ID
    public Optional<Theatre> getTheatreById(Long id){
        return theatreRepository.findById(id);
    }
    //3.Get All Theatres
    public List<Theatre> getAllTheatres(){
        return theatreRepository.findAll();
    }
    //4.Get Theatres By City
    public  List<Theatre> getTheatresByCity(String city){
        return theatreRepository.findByCityIgnoreCase(city);
    }
    //5.Search Theatre By Name
    public List<Theatre> searchTheatresByName(String name){
        return theatreRepository.findByNameContainingIgnoreCase(name);
    }
    // 6. Update Theatre
    public Theatre updateTheatre(Long id, Theatre updatedTheatre) {
        Theatre existingTheatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        existingTheatre.setName(updatedTheatre.getName());
        existingTheatre.setAddress(updatedTheatre.getAddress());
        existingTheatre.setCity(updatedTheatre.getCity());
        existingTheatre.setState(updatedTheatre.getState());
        existingTheatre.setPincode(updatedTheatre.getPincode());

        return theatreRepository.save(existingTheatre);
    }

    // 7. Delete Theatre
    public void deleteTheatre(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        theatreRepository.delete(theatre);
    }
}
