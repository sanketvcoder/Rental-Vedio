package com.crio.reantalVideo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.reantalVideo.DTO.ResponseMessageDTO;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<ResponseMessageDTO> home() {
        return new ResponseEntity<>(new ResponseMessageDTO("Welcome to Rental Video App!"), HttpStatus.OK);
    }
}
