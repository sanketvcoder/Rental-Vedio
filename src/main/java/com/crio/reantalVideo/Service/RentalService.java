package com.crio.reantalVideo.Service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crio.reantalVideo.Model.Rental;
import com.crio.reantalVideo.Model.User;
import com.crio.reantalVideo.Model.Video;
import com.crio.reantalVideo.Repository.RentalRepository;
import com.crio.reantalVideo.Repository.UserRepository;
import com.crio.reantalVideo.Repository.VideoRepository;

@Service
public class RentalService {

    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Rental rentVideo(Long videoId, String userEmail) {
        Video video = videoRepository.findById(videoId).orElseThrow(() -> new RuntimeException("Video not found"));
        if (!video.isAvailable()) throw new RuntimeException("Video not available");
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));

        Rental rental = new Rental();
        rental.setVideo(video);
        rental.setUser(user);
        rental.setRentedAt(LocalDateTime.now());
        rental.setDueAt(LocalDateTime.now().plusDays(7));
        rental.setStatus(Rental.Status.RENTED);

        video.setAvailable(false);
        videoRepository.save(video);

        return rentalRepository.save(rental);
    }

    @Transactional
    public Rental returnVideo(Long rentalId, String userEmail) {
        Rental rental = rentalRepository.findById(rentalId).orElseThrow(() -> new RuntimeException("Rental not found"));
        if (!rental.getUser().getEmail().equals(userEmail)) throw new RuntimeException("Not authorized to return this rental");
        rental.setReturnedAt(LocalDateTime.now());
        if (rental.getReturnedAt().isAfter(rental.getDueAt())) rental.setStatus(Rental.Status.LATE);
        else rental.setStatus(Rental.Status.RETURNED);
        Video video = rental.getVideo();
        video.setAvailable(true);
        videoRepository.save(video);
        return rentalRepository.save(rental);
    }

    public List<Rental> getRentalsForUser(User user) { return rentalRepository.findByUser(user); }
    public List<Rental> getAllRentals() { return rentalRepository.findAll(); }
}
