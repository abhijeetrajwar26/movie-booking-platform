
package com.xyz.moviebooking.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.xyz.moviebooking.service.BookingService;
import com.xyz.moviebooking.dto.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public BookingResponse book(@RequestBody BookingRequest request) {
        return service.book(request);
    }
}
