package com.crio.reantalVideo.Mapper;

import com.crio.reantalVideo.Model.Rental;
import com.crio.reantalVideo.DTO.RentalDTO;

public class RentalMapper {
    public static RentalDTO toDTO(Rental rental) {
        if (rental == null) return null;
        RentalDTO dto = new RentalDTO();
        dto.setId(rental.getId());
        dto.setUserId(rental.getUser() != null ? rental.getUser().getId() : null);
        dto.setVideoId(rental.getVideo() != null ? rental.getVideo().getId() : null);
        dto.setRentedAt(rental.getRentedAt());
        dto.setDueAt(rental.getDueAt());
        dto.setReturnedAt(rental.getReturnedAt());
        dto.setStatus(rental.getStatus() != null ? rental.getStatus().name() : null);
        return dto;
    }
}
