package com.projects.parking.controller;

import com.projects.parking.dto.BookingRequest;
import com.projects.parking.dto.BookingResponse;
import com.projects.parking.dto.SlotResponse;
import com.projects.parking.service.ParkingSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingSlotService parkingSlotService;

    @GetMapping("/slots/available")
    public ResponseEntity<List<SlotResponse>> getAvailableSlots(
            @RequestParam(required = false) String slotType) {
        return ResponseEntity.ok(parkingSlotService.getAvailableSlots(slotType));
    }

    @PostMapping("/book")
    public ResponseEntity<BookingResponse> bookSlot(@RequestBody BookingRequest request) {
        return ResponseEntity.ok(parkingSlotService.bookSlot(request));
    }

    @PostMapping("/release/{reservationId}")
    public ResponseEntity<BookingResponse> releaseSlot(@PathVariable Long reservationId) {
        return ResponseEntity.ok(parkingSlotService.releaseSlot(reservationId));
    }

    @GetMapping("/reservations")
    public ResponseEntity<List<BookingResponse>> getReservationsByVehicle(
            @RequestParam String vehicleNumber) {
        return ResponseEntity.ok(parkingSlotService.getReservationsByVehicle(vehicleNumber));
    }
}
