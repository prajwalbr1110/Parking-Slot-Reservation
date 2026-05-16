package com.projects.parking.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponse {
    private Long reservationId;
    private String slotNumber;
    private String slotType;
    private String vehicleNumber;
    private String driverName;
    private LocalDateTime bookedAt;
    private LocalDateTime releasedAt;
    private String status;
    private String message;
}
