package com.example.booking.service;

import com.example.booking.client.PaymentClient;
import com.example.booking.dto.PaymentRequest;
import com.example.booking.model.Booking;
import com.example.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final PaymentClient paymentClient;

    public BookingService(BookingRepository bookingRepository, PaymentClient paymentClient) {
        this.bookingRepository = bookingRepository;
        this.paymentClient = paymentClient;
    }

    public Booking createBooking(Booking booking) {
        booking.setBookingId(UUID.randomUUID().toString());
        booking.setStatus("pending");
        bookingRepository.save(booking);

        PaymentRequest pr = new PaymentRequest(booking.getBookingId(), booking.getAmount(), "credit_card");
        try {
            paymentClient.processPayment(pr);
            booking.setStatus("confirmed");
        } catch (Exception e) {
            booking.setStatus("payment_failed");
        }
        bookingRepository.save(booking);
        return booking;
    }
}
