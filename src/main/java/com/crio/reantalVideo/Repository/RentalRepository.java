package com.crio.reantalVideo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crio.reantalVideo.Model.Rental;
import com.crio.reantalVideo.Model.User;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByUser(User user);
}
