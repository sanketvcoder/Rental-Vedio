package com.crio.reantalVideo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.crio.reantalVideo.Model.Rental;
import com.crio.reantalVideo.Model.User;
import com.crio.reantalVideo.Repository.UserRepository;
import com.crio.reantalVideo.Service.RentalService;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{videoId}")
    public Rental rentVideo(@PathVariable Long videoId, Authentication authentication) {
        String email = authentication.getName();
        return rentalService.rentVideo(videoId, email);
    }

    @PostMapping("/{rentalId}/return")
    public Rental returnVideo(@PathVariable Long rentalId, Authentication authentication) {
        String email = authentication.getName();
        return rentalService.returnVideo(rentalId, email);
    }

    @GetMapping("/")
    public List<Rental> listRentals(Authentication authentication) {
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return rentalService.getAllRentals();
        } else {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
            return rentalService.getRentalsForUser(user);
        }
    }
}
