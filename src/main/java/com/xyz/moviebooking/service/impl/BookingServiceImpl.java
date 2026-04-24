
package com.xyz.moviebooking.service.impl;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.*;

import com.xyz.moviebooking.service.BookingService;
import com.xyz.moviebooking.repository.*;
import com.xyz.moviebooking.entity.*;
import com.xyz.moviebooking.dto.*;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final ShowRepository showRepo;
    private final BookingRepository bookingRepo;

    public BookingResponse book(BookingRequest request) {
        Show show = showRepo.findById(request.getShowId()).orElseThrow();

        int count = request.getSeats().size();
        double total = count * show.getPrice();

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setShow(show);
        booking.setTotalAmount(total);

        bookingRepo.save(booking);

        return new BookingResponse(booking.getId(), booking.getTotalAmount());
    }
}
